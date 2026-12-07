package com.epam.ta.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ItemPage extends Abstractpage {


    @FindBy(xpath = "//div[@class='app_logo']")
    private WebElement LogoSwag;

    @FindBy(xpath = "//a[@class='shopping_cart_link']")
    private WebElement CartIcon;

    @FindBy(xpath = "//button[@id='react-burger-menu-btn']")
    private WebElement MenuBotton;

    @FindBy(xpath = "//img[contains(@class,'inventory_details_img')]")
    private WebElement productImage;

    @FindBy(xpath = "//div[contains(@class,'inventory_details_name')]")
    private WebElement productName;

    @FindBy(xpath = "//div[contains(@class,'inventory_details_desc')]")
    private WebElement productDescription;

    @FindBy(xpath = "//div[contains(@class,'inventory_details_price')]")
    private WebElement productPrice;

    @FindBy(xpath = "//button[@data-test='add-to-cart']")
    private WebElement addToCartButton;

    @FindBy(xpath = "//button[@id='back-to-products']")
    private WebElement backToProductsButton;

    @FindBy(xpath = "//a[@data-test='social-x']")
    private WebElement Xlink;

    @FindBy(xpath = "//a[contains(@href,'facebook.com')]")
    private WebElement facebookLink;

    @FindBy(xpath = "//a[contains(@href,'linkedin.com')]")
    private WebElement linkedinLink;



    public ItemPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public Abstractpage openPage() {
        throw new UnsupportedOperationException(
                "abre la pagina del producto"
        );
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // Header validations

    public boolean isLogoDisplayed() {
        return LogoSwag.isDisplayed();
    }

    public String getLogoText() {
        return LogoSwag.getText();
    }

    public boolean isLogoAtTop() {
        return LogoSwag.getLocation().getY()
                < productName.getLocation().getY();
    }

    public boolean isCartIconDisplayed() {
        return CartIcon.isDisplayed();
    }

    public boolean isMenuButtonDisplayed() {
        return MenuBotton.isDisplayed();
    }

    // Product validations

    public boolean isProductImageDisplayed() {
        return productImage.isDisplayed();
    }

    public boolean isProductNameDisplayed() {
        return productName.isDisplayed();
    }

    public boolean isProductDescriptionDisplayed() {
        return productDescription.isDisplayed();
    }

    public boolean isProductPriceDisplayed() {
        return productPrice.isDisplayed();
    }

    public boolean isAddToCartButtonDisplayed() {
        return addToCartButton.isDisplayed();
    }

    public boolean isBackToProductsButtonDisplayed() {
        return backToProductsButton.isDisplayed();
    }

    // Social network validations

    public boolean isTwitterLinkDisplayed() {
        return Xlink.isDisplayed();
    }

    public boolean isFacebookLinkDisplayed() {
        return facebookLink.isDisplayed();
    }

    public boolean isLinkedinLinkDisplayed() {
        return linkedinLink.isDisplayed();
    }
}