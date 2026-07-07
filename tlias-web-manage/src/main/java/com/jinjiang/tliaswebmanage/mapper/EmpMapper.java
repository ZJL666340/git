package com.jinjiang.tliaswebmanage.mapper;


import com.jinjiang.tliaswebmanage.pojo.Emp;
import com.jinjiang.tliaswebmanage.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/*
 * 员工信息
 */
@Mapper
public interface EmpMapper {

    // ---------------------------------- 原始分页查询实现 -------------------
    /*
     * 查询总记录数
     */
    //@Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
    //public Long count();

    /*
     * 分页查询
     */
    //@Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id " +
    //        "order by e.update_time desc limit #{start},#{pageSize}")
    //public List<Emp> list(Integer start, Integer pageSize);


    //@Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time desc")
    //public List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);

    /*
     * 条件查询员工信息
     */
    public List<Emp> list(EmpQueryParam empQueryParam);
}
