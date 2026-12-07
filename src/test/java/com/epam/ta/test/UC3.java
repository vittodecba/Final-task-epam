package com.epam.ta.test;

import com.epam.ta.model.User;
import com.epam.ta.page.LoginPage;
import com.epam.ta.page.InventoryPage;
import com.epam.ta.page.ItemPage;
import com.epam.ta.service.UserCreator;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UC3 extends CommonConditions {

    @Test
    public void VerifyLayout() {



        User user = UserCreator.withCredentialsFromProperty();

        InventoryPage inventoryPage = new LoginPage(driver)
                .openPage()
                .enterUsername(user.getUsername())
                .enterPassword(user.getPassword())
                .clickLogin();

        // Verifica la redireccion

        Assert.assertEquals(
                inventoryPage.getCurrentUrl(),
                "https://www.saucedemo.com/inventory.html",
                "pagina incorrecta"
        );



        ItemPage itemPage = inventoryPage.clickProduct();

        // verifica la redireccion

        Assert.assertTrue(
                itemPage.getCurrentUrl().contains("inventory-item.html?id="),
                "pagina incorrecta"
        );

        // Verrifica el logo

        Assert.assertTrue(
                itemPage.isLogoDisplayed(),
                "el logo no se encuentra en pantallla"
        );

        // verifica el texto del logo

        Assert.assertEquals(
                itemPage.getLogoText(),
                "Swag Labs",
                "el texto es incorrecto"
        );

        Assert.assertTrue(
                itemPage.isLogoAtTop(),
                "el logo no se encuentra en su poscicion"
        );

        // verifica los detalles del producto

        Assert.assertTrue(
                itemPage.isProductImageDisplayed(),
                "la imagen del producto no se encuentra en pantalla"
        );

        Assert.assertTrue(
                itemPage.isProductNameDisplayed(),
                "el nombre del producto no se encuentra en pantalla"
        );

        Assert.assertTrue(
                itemPage.isProductDescriptionDisplayed(),
                "la descripcion del producto no se encuentra en pantalla"
        );

        Assert.assertTrue(
                itemPage.isProductPriceDisplayed(),
                "el precio del producto no se encuentra en pantalla"
        );

        // Verifica los botones

        Assert.assertTrue(
                itemPage.isAddToCartButtonDisplayed(),
                "Add to cart no se encuentra en pantalla"
        );

        Assert.assertTrue(
                itemPage.isBackToProductsButtonDisplayed(),
                "Back to products no se encuentra en pantalla"
        );

        Assert.assertTrue(
                itemPage.isCartIconDisplayed(),
                "el logo del carrito no se encuentra en pantalla"
        );

        Assert.assertTrue(
                itemPage.isMenuButtonDisplayed(),
                "el boton del menu no se encuentra en pantalla"
        );

        // verifica link sociales

        Assert.assertTrue(
                itemPage.isTwitterLinkDisplayed(),
                "el link de x no se encuentra en la pantalla\""
        );

        Assert.assertTrue(
                itemPage.isFacebookLinkDisplayed(),
                "el link de facebook no se encuentra en la pantalla\""
        );

        Assert.assertTrue(
                itemPage.isLinkedinLinkDisplayed(),
                "el link de linkedin no se encuentra en la pantalla\""
        );
    }
}