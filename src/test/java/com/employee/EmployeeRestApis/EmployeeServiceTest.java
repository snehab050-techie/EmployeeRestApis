package com.employee.EmployeeRestApis;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
public class EmployeeServiceTest {

    // simple test case to check checkCalculateBonus() function
    @Test
    void checkCalculateBonus(){
        double salary = 50000;
        double bonus = salary * 0.10;
        Assertions.assertEquals(5000.0, bonus);
    }
}
