package com.epam.ta.test;

import com.epam.ta.page.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UC1 extends  CommonConditions{

    // verificamos la presencia de los objetos de la uc1
    @Test
    public void VerifyLayout(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openPage();

        Assert.assertTrue(loginPage.usernamedisplayed(),"el username no se encunetra");
        Assert.assertTrue(loginPage.passwordisdisplaayed(),"la passsword no se encunetra");
        Assert.assertTrue(loginPage.loginbuttonisdisplayed(),"el boton de login no se encunetra");
        Assert.assertEquals(loginPage.getTextlogo(),"Swag Labs");


    }
}
