package com.givingforce.automation.pages.cd;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.givingforce.automation.pages.BasePage;

import ru.yandex.qatools.allure.annotations.Step;

public class CdActiveList extends BasePage {
    Logger LOGGER = Logger.getLogger(CdActiveList.class);

    public CdActiveList(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @Step("Click On Application Link")
    public void clickOnApplicationLink(String charityName) {
        LOGGER.info("Charity Name" + charityName);
        WebElement applicationLink = driver.findElement(By.xpath("*//a[contains(text(),'" + charityName + "')]"));
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(applicationLink));
        applicationLink.click();
    }

    @Step("Click On Create Copy Link")
    public void clickOnCreateCopyLink(String charityName) {
        LOGGER.info("Charity Name" + charityName);
        WebElement createCopyLink = driver
                .findElement(By.xpath("//tr[1]//a[contains(text(),'" + charityName + "')]/following-sibling::a"));
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(createCopyLink));
        createCopyLink.click();
    }
}
