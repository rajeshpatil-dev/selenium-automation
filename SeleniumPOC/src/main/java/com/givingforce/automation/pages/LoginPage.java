package com.givingforce.automation.pages;

import configuration.GeneralConfig;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Created by rajeshpatil on 09/02/17.
 * Login Page
 */
public class LoginPage {
    private WebDriver driver;
    Logger LOGGER = Logger.getLogger(this.getClass());
    public LoginPage(WebDriver driver) {
        LOGGER.debug("in login constructor");
        this.driver=driver;
        driver.get(GeneralConfig.getParam("application.url"));
//        if(driver.findElements(By.xpath("//div[@class='sign-in-box']")).size()==0){
//            throw new IllegalStateException("not on login page");
//        }
    }

    public HomePage logIn(String userName, String password) {

        addDetails(userName, password); //passing username & password to add details
        WebDriverWait wait = new WebDriverWait(driver,2);
        try{
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign out of the other session"))); //check if Sign out of the other session avialble
            driver.findElement(By.linkText("Sign out of the other session")).click();
            addDetails(userName,password);
//            NXGReports.addStep("Login to Application","UserName: "+userName+"  Password: "+password, LogAs.PASSED,null);

        }catch (Exception e){
            e.printStackTrace();
            LOGGER.error(e);
          //  NXGReports.addStep("Login to Application","UserName: "+userName+"  Password: "+password, LogAs.FAILED,null);

        }

      //  NXGReports.addStep("Login to Application","UserName: "+userName+"  Password: "+password, LogAs.PASSED,null);

        return new HomePage(driver);
    }

    private void addDetails(String userName, String password) {
        driver.findElement(By.xpath("//input[@id='username']")).clear();
        driver.findElement(By.xpath("//input[@id='password']")).clear();
        driver.findElement(By.xpath("//input[@id='username']")).sendKeys(userName);
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
        driver.findElement(By.xpath("//input[@type='submit']")).click();
        LOGGER.info("On Login Page");

        //driver.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);
    }

    public void logOut()
    {
        driver.findElement(By.xpath("//a[contains(text(),'Sign out')]")).click();
    }
}
