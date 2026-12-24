package com.example.mapper;

import com.example.entity.Employee;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EmployeeMapper {
    @Insert("insert into employee(name,gender,job)values (#{name},#{gender},#{job})")
    int insert(Employee employee);

    @Delete("delete from employee where id=#{id}")
    int deleteById(Integer id);

    @Update("update employee set name=#{name},gender=#{gender},job=#{job} where id=#{id}")
    int update(Employee employee);

    @Select("select * from employee")
    Employee selectById(Integer id);


    List<Employee> selectByCondition(Employee employee);
}
