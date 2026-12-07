package com.epam.ta.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();


    public static WebDriver getdriver( String browser ){
        if (driver.get()==null){
            if (browser == null){browser = "chrome";}
        }
        switch (browser.toLowerCase()){
            case "chrome": driver.set( new ChromeDriver());
                break;

            case "firefox": driver.set(new FirefoxDriver());
                break;


            default: throw new IllegalArgumentException("el navegador: "+ browser+" no es soportado");
        }
        return driver.get() ;

    }

    public static void closedriver(){

        if (driver.get() != null){
            driver.get().quit();
            driver.remove();
        }

    }

}


