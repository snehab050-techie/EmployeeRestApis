package com.employee.EmployeeRestApis;

import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
public class EmployeeServiceTest {

    @BeforeAll
    static void setUpAll(){
        System.out.println("Running once before all test methods");
    }

    @AfterAll
    static void cleanUpAll(){
        System.out.println("Running once after all test methods");
    }

    @BeforeEach
    void setUp(){
        System.out.println("Running before each test method");
    }

    @AfterEach
    void cleanUp(){
        System.out.println("Running after each test method");
    }
    // simple test case to check checkCalculateBonus() function
    @Test
    void checkCalculateBonus(){
        System.out.println("test 1");
        double salary = 50000;
        double bonus = salary * 0.10;
        Assertions.assertEquals(5000.0, bonus);
    }

    @Test
    void checkStatus(){
        System.out.println("test 2");
    }

}
