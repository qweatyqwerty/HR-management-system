package com.fukuryo.kikan.service.masterMaintenance.impl;

import com.fukuryo.kikan.common.Constant;
import com.fukuryo.kikan.common.csv.CsvAnnotationUtil;
import com.fukuryo.kikan.common.exception.BaseException;
import com.fukuryo.kikan.config.LocaleMessageConverter;
import com.fukuryo.kikan.dao.purchase.DepartmentMapper;
import com.fukuryo.kikan.domain.vo.master.DepartmentTableVo;
import com.fukuryo.kikan.model.master.Department;
import com.fukuryo.kikan.service.masterMaintenance.DepartmentMasterService;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.helpers.MessageFormatter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class DepartmentMasterServiceImpl implements DepartmentMasterService {
    Logger log = LoggerFactory.getLogger(DepartmentMasterService.class);
    @Autowired
    private LocaleMessageConverter localeMessageConverter;
    @Autowired
    private DepartmentMapper departmentMapper;
    public static final int CURSOR_PAGE_SIZE = 1000;

    private void checkData(Department data) {
        if (StringUtils.isBlank(data.getDeptId())) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0001", "部门编号"));
        }
        if (data.getDeptId().length() > 10) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0004", "部门编号", "10"));
        }
        if (StringUtils.isBlank(data.getDeptName())) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0001", "部门名称"));
        }
        if (data.getDeptName().length() > 30) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0004", "部门名称", "30"));
        }
    }

    private void checkDuplicate(Department data) {
        List<Department> list = departmentMapper.findByDeptId(data.getDeptId());
        if (list != null && !list.isEmpty()) {
            throw new BaseException(Constant.ERROR_CODE,
                    this.localeMessageConverter.convert("CDE0003", "部门编号"));
        }
    }

    @Override
    public List<Department> searchDepartment(Map<String, String> params) {
        return departmentMapper.findByCondition(params);
    }

    @Override
    public List<Department> searchOneDepartment(String deptId) {
        return departmentMapper.findByDeptId(deptId);
    }

    @Override
    @Transactional
    public void addDepartment(Department dept) {
        try {
            checkData(dept);
            checkDuplicate(dept);
            departmentMapper.addDepartment(dept);
        } catch (BaseException e) {
            throw e;
        } catch (Exception e) {
            log.error("登记错误", e);
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("insert.exception"));
        }
    }

    @Override
    @Transactional
    public void updateDepartment(Department dept) {
        try {
            checkData(dept);
            departmentMapper.updateDepartment(dept);
        } catch (Exception e) {
            log.error("变更错误", e);
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("update.exception"));
        }
    }

    @Override
    @Transactional
    public void deleteDepartment(List<String> deptIds) {
        try {
            departmentMapper.deleteByIds(deptIds);
        } catch (Exception e) {
            log.error("删除错误", e);
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("delete.exception"));
        }
    }

    public static Department convertToDepartment(DepartmentTableVo vo) {
        Department dept = new Department();
        dept.setDeptId(vo.getDeptId());
        dept.setDeptName(vo.getDeptName());
        dept.setManager(vo.getManager());
        dept.setEmployeeCount(vo.getEmployeeCount());
        dept.setDescription(vo.getDescription());
        return dept;
    }

    @Override
    @Transactional
    public void importCsv(InputStream is) {
        List<String> errors = new ArrayList<>();
        try (CsvAnnotationUtil.CsvCursor<DepartmentTableVo> cursor =
                     CsvAnnotationUtil.parseLazy(DepartmentTableVo.class, is, true)) {
            int lineNo = 1;
            while (cursor.hasNext()) {
                try {
                    lineNo++;
                    DepartmentTableVo vo = cursor.next();
                    Department dept = convertToDepartment(vo);
                    checkData(dept);
                    checkDuplicate(dept);
                    departmentMapper.addDepartment(dept);
                } catch (Exception e) {
                    String message = MessageFormatter.format(
                            this.localeMessageConverter.convert("import.exception in line ", lineNo),
                            lineNo, e.getMessage()).getMessage();
                    log.error(message);
                    errors.add(message);
                }
            }
        }
        if (!errors.isEmpty()) {
            throw new BaseException(Constant.IMPORT_ERROR_CODE, String.join("<br/>", errors));
        }
    }

    @Override
    public void exportCsv(OutputStream os, DepartmentTableVo queryVo) {
        CsvAnnotationUtil.CsvMeta meta = CsvAnnotationUtil.resolve(DepartmentTableVo.class);
        try (
                OutputStreamWriter osw = new OutputStreamWriter(os, StandardCharsets.UTF_8);
                CSVPrinter printer = new CSVPrinter(osw, CSVFormat.DEFAULT.withHeader(meta.headers))
        ) {
            int pageSize = CURSOR_PAGE_SIZE;
            String lastDeptId = "";
            Method[] getters = meta.getters;
            while (true) {
                List<DepartmentTableVo> list = this.departmentMapper.selectDepartmentListAfterCursor(
                        queryVo.getDeptId(),
                        lastDeptId,
                        pageSize
                );
                if (list.isEmpty()) break;
                for (DepartmentTableVo item : list) {
                    Object[] cells = new Object[getters.length];
                    for (int i = 0; i < getters.length; i++) {
                        cells[i] = CsvAnnotationUtil.formatValue(getters[i].invoke(item), meta.formats[i]);
                    }
                    printer.printRecord(cells);
                }
                printer.flush();
                DepartmentTableVo last = list.get(list.size() - 1);
                lastDeptId = StringUtils.defaultString(last.getDeptId());
            }
        } catch (Exception e) {
            log.error("CSV导出错误", e);
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("csv.exception"));
        }
    }
}
