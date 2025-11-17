package com.kevin.serverest.runner;

import io.qameta.allure.testng.AllureTestNg;
import org.testng.TestListenerAdapter;
import org.testng.TestNG;

import java.util.Collections;

public class TestNgRunner {
    public static void main(String[] args) {
        TestNG testng = new TestNG();
        testng.setDefaultSuiteName("ServeRest UI Suite");
        String suitePath = new java.io.File("testng.xml").getAbsolutePath();
        testng.setTestSuites(Collections.singletonList(suitePath));

        // Add Allure listener
        testng.addListener(new AllureTestNg());
        // Basic listener for console summary
        testng.addListener(new TestListenerAdapter());

        testng.run();
    }
}