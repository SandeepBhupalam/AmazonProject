package com.cucumber.hooks;

import com.cucumber.base.BaseTest;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {

    @Before
    public void setUp() {
        BaseTest.initialiseBrowser();
    }

    @After
    public void tearDown() {
        BaseTest.quitDriver();
    }
}