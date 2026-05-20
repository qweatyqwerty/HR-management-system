package com.fukuryo.kikan.service.masterMaintenance.impl;

import com.fukuryo.kikan.common.Constant;
import com.fukuryo.kikan.common.csv.CsvAnnotationUtil;
import com.fukuryo.kikan.common.exception.BaseException;
import com.fukuryo.kikan.config.LocaleMessageConverter;
import com.fukuryo.kikan.dao.purchase.EmployeeMapper;
import com.fukuryo.kikan.domain.vo.master.EmployeeTableVo;
import com.fukuryo.kikan.model.master.Employee;
import com.fukuryo.kikan.service.masterMaintenance.EmployeeMasterService;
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
public class EmployeeMasterServiceImpl implements EmployeeMasterService {
    Logger log = LoggerFactory.getLogger(EmployeeMasterService.class);
    @Autowired
    private LocaleMessageConverter localeMessageConverter;
    @Autowired
    private EmployeeMapper employeeMapper;
    public static final int CURSOR_PAGE_SIZE = 1000;

    private void checkData(Employee data) {
        if (StringUtils.isBlank(data.getEmpId())) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0001", "员工编号"));
        }
        if (data.getEmpId().length() > 10) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0004", "员工编号", "10"));
        }
        if (StringUtils.isBlank(data.getEmpName())) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0001", "姓名"));
        }
        if (data.getEmpName().length() > 30) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0004", "姓名", "30"));
        }
        if (StringUtils.isNotBlank(data.getDepartment()) && data.getDepartment().length() > 20) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0004", "部门", "20"));
        }
        if (StringUtils.isNotBlank(data.getPosition()) && data.getPosition().length() > 20) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0004", "职位", "20"));
        }
        if (StringUtils.isNotBlank(data.getPhone()) && data.getPhone().length() > 15) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0004", "手机号", "15"));
        }
        if (StringUtils.isNotBlank(data.getEmail()) && data.getEmail().length() > 50) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0004", "邮箱", "50"));
        }
        if (StringUtils.isNotBlank(data.getAddress()) && data.getAddress().length() > 100) {
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("CDE0004", "地址", "100"));
        }
    }

    private void checkDuplicate(Employee data) {
        List<Employee> list = employeeMapper.findByEmpId(data.getEmpId());
        if (list != null && !list.isEmpty()) {
            throw new BaseException(Constant.ERROR_CODE,
                    this.localeMessageConverter.convert("CDE0003", "员工编号"));
        }
    }

    @Override
    public List<Employee> searchEmployee(Map<String, String> params) {
        return employeeMapper.findByCondition(params);
    }

    @Override
    public List<Employee> searchOneEmployee(String empId) {
        return employeeMapper.findByEmpId(empId);
    }

    @Override
    @Transactional
    public void addEmployee(Employee employee) {
        try {
            checkData(employee);
            checkDuplicate(employee);
            employeeMapper.addEmployee(employee);
        } catch (BaseException e) {
            throw e;
        } catch (Exception e) {
            log.error("登记错误", e);
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("insert.exception"));
        }
    }

    @Override
    @Transactional
    public void updateEmployee(Employee employee) {
        try {
            checkData(employee);
            employeeMapper.updateEmployee(employee);
        } catch (Exception e) {
            log.error("变更错误", e);
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("update.exception"));
        }
    }

    @Override
    @Transactional
    public void deleteEmployee(List<String> empIds) {
        try {
            employeeMapper.deleteByIds(empIds);
        } catch (Exception e) {
            log.error("删除错误", e);
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("delete.exception"));
        }
    }

    public static Employee convertToEmployee(EmployeeTableVo vo) {
        Employee emp = new Employee();
        emp.setEmpId(vo.getEmpId());
        emp.setEmpName(vo.getEmpName());
        emp.setGender(vo.getGender());
        emp.setAge(vo.getAge());
        emp.setDepartment(vo.getDepartment());
        emp.setPosition(vo.getPosition());
        emp.setPhone(vo.getPhone());
        emp.setEmail(vo.getEmail());
        emp.setAddress(vo.getAddress());
        emp.setHireDate(vo.getHireDate());
        emp.setStatus(vo.getStatus());
        return emp;
    }

    @Override
    @Transactional
    public void importCsv(InputStream is) {
        List<String> errors = new ArrayList<>();
        try (CsvAnnotationUtil.CsvCursor<EmployeeTableVo> cursor =
                     CsvAnnotationUtil.parseLazy(EmployeeTableVo.class, is, true)) {
            int lineNo = 1;
            while (cursor.hasNext()) {
                try {
                    lineNo++;
                    EmployeeTableVo vo = cursor.next();
                    Employee emp = convertToEmployee(vo);
                    checkData(emp);
                    checkDuplicate(emp);
                    employeeMapper.addEmployee(emp);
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
    public void exportCsv(OutputStream os, EmployeeTableVo queryVo) {
        CsvAnnotationUtil.CsvMeta meta = CsvAnnotationUtil.resolve(EmployeeTableVo.class);
        try (
                OutputStreamWriter osw = new OutputStreamWriter(os, StandardCharsets.UTF_8);
                CSVPrinter printer = new CSVPrinter(osw, CSVFormat.DEFAULT.withHeader(meta.headers))
        ) {
            int pageSize = CURSOR_PAGE_SIZE;
            String lastEmpId = "";
            Method[] getters = meta.getters;
            while (true) {
                List<EmployeeTableVo> list = this.employeeMapper.selectEmployeeListAfterCursor(
                        queryVo.getEmpId(),
                        lastEmpId,
                        pageSize
                );
                if (list.isEmpty()) break;
                for (EmployeeTableVo item : list) {
                    Object[] cells = new Object[getters.length];
                    for (int i = 0; i < getters.length; i++) {
                        cells[i] = CsvAnnotationUtil.formatValue(getters[i].invoke(item), meta.formats[i]);
                    }
                    printer.printRecord(cells);
                }
                printer.flush();
                EmployeeTableVo last = list.get(list.size() - 1);
                lastEmpId = StringUtils.defaultString(last.getEmpId());
            }
        } catch (Exception e) {
            log.error("CSV导出错误", e);
            throw new BaseException(Constant.ERROR_CODE, this.localeMessageConverter.convert("csv.exception"));
        }
    }
}
