package com.cts.selenium.t14_testngexecutionorder;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class testCheck {
    @BeforeMethod
    public void m(){
        System.out.println("step1_open_browser");
        System.out.println("step2_maximise");
        System.out.println("step3_implement");
    }
    @Test
    public void test1(){
        System.out.println("Actual Test1");
    }
    @Test
    public void test2(){
        System.out.println("Actual Test2");
    }
    @AfterMethod
    public void closure(){
        System.out.println("close Browser");
    }
}
// lexicalgraphicalOrder()