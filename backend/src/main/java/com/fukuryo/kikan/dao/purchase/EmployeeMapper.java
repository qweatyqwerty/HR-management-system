package com.fukuryo.kikan.dao.purchase;

import com.fukuryo.kikan.domain.vo.master.EmployeeTableVo;
import com.fukuryo.kikan.model.master.Employee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmployeeMapper {
    List<Employee> findByCondition(@Param("params") Map<String, String> params);
    List<Employee> findByEmpId(@Param("empId") String empId);
    int addEmployee(@Param("employee") Employee employee);
    int updateEmployee(@Param("employee") Employee employee);
    int deleteByIds(@Param("ids") List<String> ids);
    List<EmployeeTableVo> selectEmployeeListAfterCursor(
            @Param("empId") String empId,
            @Param("lastEmpId") String lastEmpId,
            @Param("pageSize") int pageSize
    );
}
