package com.givingforce.automation.pages.pg;

import java.text.ParseException;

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

public class PgSchedule extends BasePage {
    Logger LOGGER = Logger.getLogger(PgSchedule.class);

    public PgSchedule(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[contains(@href,'/adminpg/schedule/list')]")
    WebElement clickOnSceheduleLink;

    public void clickOnScheduleLink() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnSceheduleLink));
        clickOnSceheduleLink.click();
    }

    @FindBy(id = "btnAddSchedule")
    WebElement addscheduleBtn;

    public void clickOnAddScehedule() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.elementToBeClickable(addscheduleBtn));
        addscheduleBtn.click();
    }

    @FindBy(id = "btnAdd")
    WebElement clickOnaddbtn;

    public void clickOnAddButton() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnaddbtn));
        clickOnaddbtn.click();
    }

    @FindBy(id = "lstActions")
    WebElement listAction;

    public void selectActionforScedule(String action) {
        LOGGER.info("Action message" + action);
        Select select = new Select(listAction);
        select.selectByVisibleText(action);
    }

    @Step("Click On Department Link")
    public void clickOnDepartmentLink(String dept) {
        LOGGER.info("Department Name" + dept);
        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement deptLink = driver.findElement(By.xpath("//tr[1]//*[contains(text(),'" + dept + "')]"));
        wait.until(ExpectedConditions.elementToBeClickable(deptLink));
        deptLink.click();
    }

    @Step("Select End date")
    public void selectscheduleEndDate(String date) throws ParseException, InterruptedException {
        try {
            WebElement cal = driver.findElement(By.cssSelector("#txtEndDts"));
            WebDriverWait wait = new WebDriverWait(driver, 5);
            LOGGER.info("Date in calendar is " + date);
            wait.until(ExpectedConditions.elementToBeClickable(cal));
            cal.click();
            wait.until(ExpectedConditions.elementToBeClickable(
                    driver.findElement(By.xpath("//div[@class='datepicker-days']//tfoot/tr[2]/th"))));
            cal.click();
            selectCalDate(date);
        } catch (Exception e) {
            takeScreenshot("selectsceheduleEndDate");
            LOGGER.error("selectsceheduleEndDate :" + e);
        }
    }
}
