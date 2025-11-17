package com.kevin.serverest.runner;

import com.kevin.serverest.tests.AuthNegativeTest;
import com.kevin.serverest.tests.CadastroTest;
import com.kevin.serverest.tests.LoginTest;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.TestListenerAdapter;
import org.testng.TestNG;

public class ProgrammaticRunner {
    public static void main(String[] args) {
        TestNG testng = new TestNG();
        testng.setTestClasses(new Class[]{CadastroTest.class, LoginTest.class, AuthNegativeTest.class});
        testng.addListener(new AllureTestNg());
        testng.addListener(new TestListenerAdapter());
        testng.run();
    }
}