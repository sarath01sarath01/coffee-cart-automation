package com.coffeecart.suites;

import java.util.ArrayList;
import java.util.List;

import org.testng.TestNG;

import com.coffeecart.utils.LoggerUtil;

public class TestNgRunner {

    
    public static void main(String[] args) {
        LoggerUtil.info(TestNgRunner.class, "Starting TestNG programmatic execution");
        TestNG testng = new TestNG();
        
        List<String> suites = new ArrayList<>();
        suites.add("src/test/resources/testng.xml");
        
        testng.setTestSuites(suites);
        LoggerUtil.info(TestNgRunner.class, "Running test suites: " + suites);
        testng.run();
        LoggerUtil.info(TestNgRunner.class, "TestNG execution completed");
    }
}
