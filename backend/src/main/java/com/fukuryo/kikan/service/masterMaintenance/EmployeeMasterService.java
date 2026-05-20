package com.fukuryo.kikan.service.masterMaintenance;

import com.fukuryo.kikan.domain.vo.master.EmployeeTableVo;
import com.fukuryo.kikan.model.master.Employee;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;

public interface EmployeeMasterService {
    List<Employee> searchEmployee(Map<String, String> params);
    List<Employee> searchOneEmployee(String empId);
    void addEmployee(Employee employee);
    void updateEmployee(Employee employee);
    void deleteEmployee(List<String> empIds);
    void importCsv(InputStream is);
    void exportCsv(OutputStream os, EmployeeTableVo queryVo);
}
