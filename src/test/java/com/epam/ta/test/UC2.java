package com.epam.ta.test;

import com.epam.ta.model.User;
import com.epam.ta.page.InventoryPage;
import com.epam.ta.page.LoginPage;
import com.epam.ta.service.UserCreator;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class UC2 extends CommonConditions{

    @Test
    public void VerifyLayout(){

        User user = UserCreator.withCredentialsFromProperty();

        InventoryPage inventoryPage = new LoginPage(driver)
                .openPage()
                .enterUsername(user.getUsername())
                .enterPassword(user.getPassword())
                .clickLogin();


        Assert.assertEquals(inventoryPage.
                getCurrentUrl(),"https://www.saucedemo.com/inventory.html","la paguina es erronea");

        //  verifica el logo de swag labs
        Assert.assertTrue(
                inventoryPage.isLogoDisplayed(),
                "el logo no se encunetra en la pantalla"
        );

        Assert.assertEquals(
                inventoryPage.getLogoText(),
                "Swag Labs",
                "Texto incorrecto"
        );

        //  veifica logo de carrito
        Assert.assertTrue(
                inventoryPage.isCartIconDisplayed(),"el logo no se encunetra en la pantalla"

        );

        // verifica todos los link de redes sociales
        Assert.assertTrue(
                inventoryPage.isTwitterLinkDisplayed(),
                "el link de x no se encuentra en la pantalla"
        );

        Assert.assertTrue(
                inventoryPage.isFacebookLinkDisplayed(),
                "el link de facebook no se encuentra en la pantalla"
        );

        Assert.assertTrue(
                inventoryPage.isLinkedinLinkDisplayed(),
                "el link de linkedin no se encuentra en la pantalla"
        );

        // verifica la lista de filtro
        Assert.assertTrue(
                inventoryPage.isSortingDropdownDisplayed(),
                "la lista de filtro no se encuentra en la pantalla"
        );
        // creamos la lista de los filtros que deben estar
        List<String> expectedOptions = List.of(
                "Name (A to Z)",
                "Name (Z to A)",
                "Price (low to high)",
                "Price (high to low)"
        );

        // verificamos si son iguales a los que se presentan
        Assert.assertEquals(
                inventoryPage.getSortingOptions(),
                expectedOptions,
                "las opciones son incorrectas"
        );

        Assert.assertTrue(
                inventoryPage.isMenuButtonDisplayed(),
                "el menu del boton no se encuentra en la pantalla"
        );

        // abrimos el menu
        inventoryPage.openMenu();

        // se verifican que todaas las opciones sean correctas
        Assert.assertTrue(
                inventoryPage.isAllItemsLinkDisplayed(),
                "todos los item no se encuentran en pantalla"
        );

        Assert.assertTrue(
                inventoryPage.isAboutLinkDisplayed(),
                "el about no se encuentra en pantalla"
        );

        Assert.assertTrue(
                inventoryPage.isLogoutLinkDisplayed(),
                "el logout no se encuentra en pantalla"
        );

        Assert.assertTrue(
                inventoryPage.isResetAppStateLinkDisplayed(),
                "el reset app no se encuentra en pantalla"
        );

        // verificaciones de posciciones

        Assert.assertTrue(
                inventoryPage.isMenuAtTopLeft(),
                "el icono del menu no esta en su lugar"
        );

        Assert.assertTrue(
                inventoryPage.isLogoAtTop(),
                "el logo no esta en su lugar"
        );
    }
}
