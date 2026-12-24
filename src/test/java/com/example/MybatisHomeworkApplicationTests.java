package com.example;
import com.example.entity.Employee;
import com.example.mapper.EmployeeMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class  MybatisHomeworkApplicationTests {
    @Autowired
    private EmployeeMapper employeeMapper;

    @Test
    void contextLoads() {
    }

    @Test
    void insert(){
        Employee employee1=new Employee();
        employee1.setName("祝子雯");
        employee1.setGender(1);
        employee1.setJob(1);
        Employee employee2=new Employee();
        employee2.setName("张启恒");
        employee2.setGender(0);
        employee2.setJob(2);
        employeeMapper.insert(employee1);
        employeeMapper.insert(employee2);
    }
    @Test
    void update(){
        Employee employee=new Employee();
        employee.setId(1);
        employee.setName("王震阳校长");
        int i=employeeMapper.update(employee);
        System.out.println(i);
    }

}
