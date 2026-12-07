package com.epam.ta.page;

import com.epam.ta.service.TestDataReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends Abstractpage {
    private static final String Url = TestDataReader.getTestData("testdata.base.url");


    @FindBy(xpath = "//input[@id='user-name']")
    private WebElement usernamefield;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordfield;

    @FindBy(xpath = "//input[@id='login-button']")
    private WebElement logginbutton;

    @FindBy(xpath = "//div[@class='login_logo']")
    private WebElement swaglabs;



    public LoginPage(WebDriver driver){
        super(driver);
    }
    @Override
    public LoginPage openPage() {
        driver.get(Url);
        return this;
    }

    //validaciones de display en pantalla

    public boolean usernamedisplayed(){
        return usernamefield.isDisplayed();
    }

    public boolean passwordisdisplaayed(){
        return passwordfield.isDisplayed();

    }

    public boolean loginbuttonisdisplayed(){
        return logginbutton.isDisplayed();

    }

    public boolean swablabsisdisplayed (){
        return swaglabs.isDisplayed();
    }

    // lo usamos para verificar que el texto sea el que se pide mas alla si esta presente

    public String getTextlogo(){
        return swaglabs.getText();
    }

    // ingresamos valores de los usuarios

    public LoginPage enterUsername(String username){
        usernamefield.clear();
        usernamefield.sendKeys(username);
        return this;
    }

    public LoginPage enterPassword(String password){
        passwordfield.clear();
        passwordfield.sendKeys(password);
        return this;
    }

    // accion de logear

    public InventoryPage clickLogin(){
        logginbutton.click();
        return new InventoryPage(driver);
    }

}
