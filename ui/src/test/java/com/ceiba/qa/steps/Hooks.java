package com.ceiba.qa.steps;

import com.ceiba.qa.utils.DriverManager;
import io.cucumber.java.After;

public class Hooks {
    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
