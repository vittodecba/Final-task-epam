package com.epam.ta.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public abstract class Abstractpage {
    protected WebDriver driver;



    protected Abstractpage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }
    public abstract Abstractpage openPage();
}
