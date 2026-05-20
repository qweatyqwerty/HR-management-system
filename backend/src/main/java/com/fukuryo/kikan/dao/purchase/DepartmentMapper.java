package com.fukuryo.kikan.dao.purchase;

import com.fukuryo.kikan.domain.vo.master.DepartmentTableVo;
import com.fukuryo.kikan.model.master.Department;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface DepartmentMapper {
    List<Department> findByCondition(@Param("params") Map<String, String> params);
    List<Department> findByDeptId(@Param("deptId") String deptId);
    int addDepartment(@Param("dept") Department dept);
    int updateDepartment(@Param("dept") Department dept);
    int deleteByIds(@Param("ids") List<String> ids);
    List<DepartmentTableVo> selectDepartmentListAfterCursor(
            @Param("deptId") String deptId,
            @Param("lastDeptId") String lastDeptId,
            @Param("pageSize") int pageSize
    );
}
