package com.fukuryo.kikan.controller.masterMaintenance.buyManagement;

import com.fukuryo.kikan.common.Constant;
import com.fukuryo.kikan.common.DateUtil;
import com.fukuryo.kikan.common.ViewModel;
import com.fukuryo.kikan.common.ViewResult;
import com.fukuryo.kikan.domain.vo.master.DepartmentTableVo;
import com.fukuryo.kikan.model.master.Department;
import com.fukuryo.kikan.service.masterMaintenance.DepartmentMasterService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/departmentMasterList")
public class DepartmentMasterController {

    private final DepartmentMasterService departmentMasterService;

    public DepartmentMasterController(DepartmentMasterService departmentMasterService) {
        this.departmentMasterService = departmentMasterService;
    }

    @PostMapping("/searchDepartment")
    public ViewModel searchDepartment(@RequestBody Map<String, String> params) {
        List<Department> result = departmentMasterService.searchDepartment(params);
        ViewModel viewModel = new ViewModel();
        viewModel.setRows(result);
        viewModel.setTotal(Long.valueOf(result.size()));
        return viewModel;
    }

    @PostMapping("/searchOneDepartment")
    public ViewModel searchOneDepartment(@RequestBody Map<String, Object> body) {
        Map<String, Object> params;
        if (body.containsKey("params") && body.get("params") instanceof Map) {
            params = (Map<String, Object>) body.get("params");
        } else {
            params = body;
        }
        String deptId = (String) params.get("deptId");
        int page = 1;
        int pageSize = 50;
        try {
            if (params.get("page") != null) {
                page = Integer.parseInt(params.get("page").toString());
            }
            if (params.get("pageSize") != null) {
                pageSize = Integer.parseInt(params.get("pageSize").toString());
            }
        } catch (NumberFormatException e) {
            page = 1;
            pageSize = 50;
        }
        List<Department> result = departmentMasterService.searchOneDepartment(deptId);
        int total = result.size();
        int start = (page - 1) * pageSize;
        int end = Math.min(start + pageSize, total);
        List<Department> pageData = new ArrayList<>();
        if (start < total && start >= 0) {
            pageData = result.subList(start, end);
        }
        ViewModel viewModel = new ViewModel();
        viewModel.setRows(pageData);
        viewModel.setTotal((long) total);
        return viewModel;
    }

    @PostMapping("/addDepartment")
    public ResponseEntity<ViewResult<String>> addDepartment(@RequestBody Map<String, String> params) {
        Department dept = new Department();
        dept.setDeptId(params.get("deptId"));
        dept.setDeptName(params.get("deptName"));
        dept.setManager(params.get("manager"));
        String count = params.get("employeeCount");
        if (count != null && !count.isEmpty()) {
            dept.setEmployeeCount(Integer.parseInt(count));
        }
        dept.setDescription(params.get("description"));
        departmentMasterService.addDepartment(dept);
        ViewResult<String> result = new ViewResult<>();
        result.setCode(Constant.SUCCESS_CODE);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/updateDepartment")
    public ResponseEntity<ViewResult<String>> updateDepartment(@RequestBody Map<String, String> params) {
        Department dept = new Department();
        dept.setDeptId(params.get("deptId"));
        dept.setDeptName(params.get("deptName"));
        dept.setManager(params.get("manager"));
        String count = params.get("employeeCount");
        if (count != null && !count.isEmpty()) {
            dept.setEmployeeCount(Integer.parseInt(count));
        }
        dept.setDescription(params.get("description"));
        departmentMasterService.updateDepartment(dept);
        ViewResult<String> result = new ViewResult<>();
        result.setCode(Constant.SUCCESS_CODE);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/deleteDepartment")
    public ResponseEntity<ViewResult<String>> deleteDepartment(@RequestBody List<String> deptIds) {
        departmentMasterService.deleteDepartment(deptIds);
        ViewResult<String> result = new ViewResult<>();
        result.setCode(Constant.SUCCESS_CODE);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/upload")
    public ResponseEntity<ViewResult<String>> handleCsvUpload(@RequestParam("file") MultipartFile file) throws IOException {
        departmentMasterService.importCsv(file.getInputStream());
        ViewResult<String> result = new ViewResult<>();
        result.setCode(Constant.SUCCESS_CODE);
        return ResponseEntity.ok(result);
    }

    @PostMapping(path = "/download")
    public void exportDepartmentMaster(@RequestBody DepartmentTableVo queryVo, HttpServletResponse response) throws IOException {
        String fileName = "部门信息表" + DateUtil.formatDate(new java.util.Date(), Constant.DATETIME_FMT_COMPACT) + ".csv";
        response.setContentType("text/csv;charset=utf-8");
        ContentDisposition disposition = ContentDisposition.attachment()
                .filename(fileName, StandardCharsets.UTF_8)
                .build();
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, disposition.toString());
        this.departmentMasterService.exportCsv(response.getOutputStream(), queryVo);
    }
}
