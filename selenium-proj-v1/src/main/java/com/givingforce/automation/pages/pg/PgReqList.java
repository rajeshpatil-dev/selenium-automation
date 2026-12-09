/**
 *
 */
package com.givingforce.automation.pages.pg;

/**
 * @author rajeshpatil
 *
 */
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.givingforce.automation.pages.BasePage;

import ru.yandex.qatools.allure.annotations.Step;

public class PgReqList extends BasePage {
    Logger LOGGER = Logger.getLogger(PgReqList.class);

    public PgReqList(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "select#actions")
    WebElement actionDropdown;

    @FindBy(css = "#actionGo")
    WebElement gotoBtn;

    @Step("Click On Go To Button")
    private void clickOnGoToBtn() {
        LOGGER.info("Inside Click On Go To Button");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(gotoBtn));
        gotoBtn.click();
    }

    @Step("Click On Instruction Reference Checkbox")
    private void clickOnCheckBox(String refNo) {
        LOGGER.info("Inside Click On Instruction Reference Checkbox");
        WebElement element = driver
                .findElement(By.xpath("//a[contains(text(),'(" + refNo + ")')]//ancestor::tr//td[1]//input"));
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        wait.until(ExpectedConditions.visibilityOf(element));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    @Step("Select Values From Action DropDown")
    public void actionDropDown(String action, String refNo) {
        LOGGER.info("Reference no" + refNo);
        this.clickOnCheckBox(refNo);
        WebDriverWait wait = new WebDriverWait(driver, 200);
        wait.until(ExpectedConditions.visibilityOf(actionDropdown));
        Select select = new Select(actionDropdown);
        LOGGER.info("Action " + action);
        select.selectByVisibleText(action);
        this.clickOnGoToBtn();
    }

    @FindBy(css = "input#search")
    WebElement searchTxt;

    @Step("Enter Search Text")
    public void enterSearchText(String txt) {
        LOGGER.info("Search text" + txt);
        searchTxt.sendKeys(txt);
    }

    @FindBy(css = "select#include")
    WebElement instructionDropDn;

    @Step("select Instruction From Instruction DropDown")
    public void instructionDropDown(String instructionType) {
        Select select = new Select(instructionDropDn);
        switch (instructionType) {
        case "A":
            LOGGER.info("In Active Instruction Dropdown ");
            select.selectByValue(instructionType);
            break;
        case "N":
            LOGGER.info("In New  Instruction Dropdown ");
            select.selectByValue(instructionType);
            break;
        case "M":
            LOGGER.info("In Modify Instruction Dropdown ");
            select.selectByValue(instructionType);
            break;
        case "C":
            LOGGER.info("In Cancel Instruction Dropdown ");
            select.selectByValue(instructionType);
            break;
        }
    }
}