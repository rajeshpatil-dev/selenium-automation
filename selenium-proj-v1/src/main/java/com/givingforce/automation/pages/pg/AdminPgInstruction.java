package com.givingforce.automation.pages.pg;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

public class AdminPgInstruction extends BasePage {
    Logger LOGGER = Logger.getLogger(AdminPgInstruction.class);

    public AdminPgInstruction(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[contains(@href,'/adminpg/req/add/')]")
    WebElement clickOnSubmitPayrollInstruction;

    @Step("Click On Payroll Instruction Link")
    public void clickOnSubmitPayrollBtn() {
        LOGGER.info("Inside Click On Submit PayRoll Instruction Link");
        WebDriverWait wait = new WebDriverWait(driver, 20);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnSubmitPayrollInstruction));
        clickOnSubmitPayrollInstruction.click();
    }

    @FindBy(xpath = "//*[@id='search']")
    WebElement search_text;

    @Step("Search Employee With Employee Name")
    private void searchEmp(String empName) {
        search_text.clear();
        search_text.sendKeys(empName);
    }

    @FindBy(xpath = "//*[@id='searchForm']/div[4]/div/input")
    WebElement ClickOnGoToBtn;

    @Step("Click on Go button")
    public void clickOnGoToBtn() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(ClickOnGoToBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            ClickOnGoToBtn.sendKeys("");
            ClickOnGoToBtn.click();
        } else {
            ClickOnGoToBtn.click();
        }
    }

    @FindBy(css = "input[name='Go']")
    WebElement goTo;

    @Step("Click on Go button")
    private void goToClick() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 300);
        wait.until(ExpectedConditions.elementToBeClickable(goTo));
        goTo.click();
    }

    @Step("Searching on Employee filter")
    public void SearchEmpOnPagination(String name) throws InterruptedException {
        LOGGER.info("Employee Name" + name);
        this.searchEmp(name);
        this.goToClick();
    }

    @Step("Click On Employee Link")
    public void clickOnEmployeeLink(String empName) {
        LOGGER.info("Employee Name" + empName);
        WebElement element = driver.findElement(By.xpath("//a[contains(text(),'" + empName + "')]"));
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    @FindBy(xpath = "//*[contains(@href,'/adminpg/req/add-pfh')]")
    WebElement submitPFHLink;

    @Step("Clicking On  PFH Instruction Request")
    public void clickOnPFHInstructions() {
        try {
            LOGGER.info("Clicked On Sumit Payroll Giving Request");
            WebDriverWait wait = new WebDriverWait(driver, 100);
            wait.until(ExpectedConditions.elementToBeClickable(submitPFHLink));
            submitPFHLink.click();
        } catch (Exception e) {
            LOGGER.error("Exception" + e.getMessage());
            this.takeScreenshot("clickOnPFHInstructions()");
        }
    }
}
