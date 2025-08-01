package com.cts.selenium.t15_testngparameters;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class parameters {
        @BeforeMethod
        public void start(){
            System.out.println("Open Chrome Browser");
            System.out.println("Maximize");
            System.out.println("Wait");
            System.out.println("Open Url of App url");
        }
        @Test
        public void test1(){
            System.out.println("test1");
        }
        @Test
        public void test2(){
            System.out.println("test2");
        }
}
