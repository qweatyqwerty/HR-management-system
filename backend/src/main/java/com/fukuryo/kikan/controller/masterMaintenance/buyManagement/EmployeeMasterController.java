package com.fukuryo.kikan.controller.masterMaintenance.buyManagement;

import com.fukuryo.kikan.common.Constant;
import com.fukuryo.kikan.common.DateUtil;
import com.fukuryo.kikan.common.ViewModel;
import com.fukuryo.kikan.common.ViewResult;
import com.fukuryo.kikan.domain.vo.master.EmployeeTableVo;
import com.fukuryo.kikan.model.master.Employee;
import com.fukuryo.kikan.service.masterMaintenance.EmployeeMasterService;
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
@RequestMapping(path = "/employeeMasterList")
public class EmployeeMasterController {

    private final EmployeeMasterService employeeMasterService;

    public EmployeeMasterController(EmployeeMasterService employeeMasterService) {
        this.employeeMasterService = employeeMasterService;
    }

    @PostMapping("/searchEmployee")
    public ViewModel searchEmployee(@RequestBody Map<String, String> params) {
        List<Employee> result = employeeMasterService.searchEmployee(params);
        ViewModel viewModel = new ViewModel();
        viewModel.setRows(result);
        viewModel.setTotal(Long.valueOf(result.size()));
        return viewModel;
    }

    @PostMapping("/searchOneEmployee")
    public ViewModel searchOneEmployee(@RequestBody Map<String, Object> body) {
        Map<String, Object> params;
        if (body.containsKey("params") && body.get("params") instanceof Map) {
            params = (Map<String, Object>) body.get("params");
        } else {
            params = body;
        }
        String empId = (String) params.get("empId");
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
        List<Employee> result = employeeMasterService.searchOneEmployee(empId);
        int total = result.size();
        int start = (page - 1) * pageSize;
        int end = Math.min(start + pageSize, total);
        List<Employee> pageData = new ArrayList<>();
        if (start < total && start >= 0) {
            pageData = result.subList(start, end);
        }
        ViewModel viewModel = new ViewModel();
        viewModel.setRows(pageData);
        viewModel.setTotal((long) total);
        return viewModel;
    }

    @PostMapping("/addEmployee")
    public ResponseEntity<ViewResult<String>> addEmployee(@RequestBody Map<String, String> params) {
        Employee emp = new Employee();
        emp.setEmpId(params.get("empId"));
        emp.setEmpName(params.get("empName"));
        emp.setGender(params.get("gender"));
        String age = params.get("age");
        if (age != null && !age.isEmpty()) {
            emp.setAge(Integer.parseInt(age));
        }
        emp.setDepartment(params.get("department"));
        emp.setPosition(params.get("position"));
        emp.setPhone(params.get("phone"));
        emp.setEmail(params.get("email"));
        emp.setAddress(params.get("address"));
        String hireDate = params.get("hireDate");
        if (hireDate != null && !hireDate.isEmpty()) {
            emp.setHireDate(java.sql.Date.valueOf(hireDate));
        }
        emp.setStatus(params.get("status"));
        employeeMasterService.addEmployee(emp);
        ViewResult<String> result = new ViewResult<>();
        result.setCode(Constant.SUCCESS_CODE);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/updateEmployee")
    public ResponseEntity<ViewResult<String>> updateEmployee(@RequestBody Map<String, String> params) {
        Employee emp = new Employee();
        emp.setEmpId(params.get("empId"));
        emp.setEmpName(params.get("empName"));
        emp.setGender(params.get("gender"));
        String age = params.get("age");
        if (age != null && !age.isEmpty()) {
            emp.setAge(Integer.parseInt(age));
        }
        emp.setDepartment(params.get("department"));
        emp.setPosition(params.get("position"));
        emp.setPhone(params.get("phone"));
        emp.setEmail(params.get("email"));
        emp.setAddress(params.get("address"));
        String hireDate = params.get("hireDate");
        if (hireDate != null && !hireDate.isEmpty()) {
            emp.setHireDate(java.sql.Date.valueOf(hireDate));
        }
        emp.setStatus(params.get("status"));
        employeeMasterService.updateEmployee(emp);
        ViewResult<String> result = new ViewResult<>();
        result.setCode(Constant.SUCCESS_CODE);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/deleteEmployee")
    public ResponseEntity<ViewResult<String>> deleteEmployee(@RequestBody List<String> empIds) {
        employeeMasterService.deleteEmployee(empIds);
        ViewResult<String> result = new ViewResult<>();
        result.setCode(Constant.SUCCESS_CODE);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/upload")
    public ResponseEntity<ViewResult<String>> handleCsvUpload(@RequestParam("file") MultipartFile file) throws IOException {
        employeeMasterService.importCsv(file.getInputStream());
        ViewResult<String> result = new ViewResult<>();
        result.setCode(Constant.SUCCESS_CODE);
        return ResponseEntity.ok(result);
    }

    @PostMapping(path = "/download")
    public void exportEmployeeMaster(@RequestBody EmployeeTableVo queryVo, HttpServletResponse response) throws IOException {
        String fileName = "员工信息表" + DateUtil.formatDate(new java.util.Date(), Constant.DATETIME_FMT_COMPACT) + ".csv";
        response.setContentType("text/csv;charset=utf-8");
        ContentDisposition disposition = ContentDisposition.attachment()
                .filename(fileName, StandardCharsets.UTF_8)
                .build();
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, disposition.toString());
        this.employeeMasterService.exportCsv(response.getOutputStream(), queryVo);
    }
}
