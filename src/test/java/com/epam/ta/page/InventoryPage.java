package com.epam.ta.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage  extends Abstractpage{

    private static final String Url="https://www.saucedemo.com/inventory.html";

    @FindBy(xpath = "//div[@class='app_logo']")
    private WebElement LogoSwag;

    @FindBy(xpath = "//a[@class='shopping_cart_link']")
    private WebElement CartIcon;

    @FindBy(xpath = "//a[@data-test='social-x']")
    private WebElement Xlink;

    @FindBy(xpath = "//a[@data-test='social-facebook']")
        private WebElement FacebookLink;

    @FindBy(xpath = "//a[@data-test='social-linkedin']")
    private WebElement LinkedinLink;

    @FindBy(xpath = "//select[@class='product_sort_container']")
    private WebElement Dropdown;

    @FindBy(xpath = "//button[@id='react-burger-menu-btn']")
    private WebElement MenuBotton;

    @FindBy(xpath = "//a[@id='inventory_sidebar_link']")
    private WebElement allItemsLink;

    @FindBy(xpath = "//a[@id='about_sidebar_link']")
    private WebElement aboutLink;

    @FindBy(xpath = "//a[@id='logout_sidebar_link']")
    private WebElement logoutLink;

    @FindBy(xpath = "//a[@id='reset_sidebar_link']")
    private WebElement resetAppStateLink;

    @FindBy(xpath = "//div[@data-test='inventory-item-name']")
    private List<WebElement> productNames;

    public InventoryPage(WebDriver driver){
        super(driver);
    }


    @Override
    public Abstractpage openPage() {
        driver.get(Url);
        return this;
    }


    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }

    public InventoryPage openMenu() {
        MenuBotton.click();
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(5)
        );

        wait.until(
                ExpectedConditions.visibilityOf(allItemsLink)
        );

        return this;
    }

    public ItemPage clickProduct() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(5)
        );

        wait.until(d -> !productNames.isEmpty());

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        productNames.get(0)
                )
        ).click();

        wait.until(
                ExpectedConditions.urlContains("inventory-item.html?id=")
        );

        return new ItemPage(driver);
    }

    // obtencion de opciones de filtro

    public List<String> getSortingOptions() {

        Select select = new Select(Dropdown);

        List<WebElement> options = select.getOptions();

        List<String> optionTexts = new ArrayList<>();

        for (WebElement option : options) {
            optionTexts.add(option.getText());
        }

        return optionTexts;
    }


    //validaciones de display en pantalla

    public boolean isLogoDisplayed() {
        return LogoSwag.isDisplayed();
    }

    public String getLogoText() {
        return LogoSwag.getText();
    }

    public boolean isCartIconDisplayed() {
        return CartIcon.isDisplayed();
    }

    public boolean isTwitterLinkDisplayed() {
        return Xlink.isDisplayed();
    }

    public boolean isFacebookLinkDisplayed() {
        return FacebookLink.isDisplayed();
    }

    public boolean isLinkedinLinkDisplayed() {
        return LinkedinLink.isDisplayed();
    }

    public boolean isSortingDropdownDisplayed() {
        return Dropdown.isDisplayed();
    }

    public boolean isMenuButtonDisplayed() {
        return MenuBotton.isDisplayed();
    }

    public boolean isAllItemsLinkDisplayed() {
        return allItemsLink.isDisplayed();
    }

    public boolean isAboutLinkDisplayed() {
        return aboutLink.isDisplayed();
    }

    public boolean isLogoutLinkDisplayed() {
        return logoutLink.isDisplayed();
    }

    public boolean isResetAppStateLinkDisplayed() {
        return resetAppStateLink.isDisplayed();
    }

    public boolean isMenuAtTopLeft() {

        return  MenuBotton.getLocation().getX()
                < LogoSwag.getLocation().getX()

                && MenuBotton.getLocation().getY()
                < Dropdown.getLocation().getY();
    }

    public boolean isLogoAtTop() {

        return LogoSwag.getLocation().getY()
                < Dropdown.getLocation().getY();
    }
}
