package com.epam.ta.test;

import com.epam.ta.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Optional;

public abstract class CommonConditions {

    protected WebDriver driver;

    @BeforeMethod
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) {

        driver = DriverManager.getdriver(browser);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        DriverManager.closedriver();
    }
}