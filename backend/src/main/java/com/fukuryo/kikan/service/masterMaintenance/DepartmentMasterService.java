package com.fukuryo.kikan.service.masterMaintenance;

import com.fukuryo.kikan.domain.vo.master.DepartmentTableVo;
import com.fukuryo.kikan.model.master.Department;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;

public interface DepartmentMasterService {
    List<Department> searchDepartment(Map<String, String> params);
    List<Department> searchOneDepartment(String deptId);
    void addDepartment(Department dept);
    void updateDepartment(Department dept);
    void deleteDepartment(List<String> deptIds);
    void importCsv(InputStream is);
    void exportCsv(OutputStream os, DepartmentTableVo queryVo);
}
