package com.givingforce.automation.pages.cd;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

public class AdminCdCreateNew extends BasePage {
    Logger LOGGER = Logger.getLogger(AdminCdCreateNew.class);

    public AdminCdCreateNew(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[@id='search']")
    WebElement search_text;

    private void searchEmp(String empName) {
        search_text.clear();
        search_text.sendKeys(empName);
    }

    @FindBy(xpath = "//*[@id='search_by']")
    WebElement searchBox;

    private void selectEmployeeUsingFilter(String filter) {
        Select searchFilter = new Select(searchBox);
        searchFilter.selectByVisibleText(filter);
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

    @Step("Searching on Employee filter")
    public void SearchEmpOnPagination(String name, String filter) throws InterruptedException {
        searchEmp(name);
        selectEmployeeUsingFilter(filter);
        clickOnGoToBtn();
    }

    @FindBy(xpath = "//a[contains(@href,'/admincd/app/add')]")
    WebElement applyOnBehalfLink;

    @Step("Click On Apply On Behalf Link")
    public void clickOnApplyOnBehalfLink() {
        LOGGER.info("Inside Click On Apply On Behalf Link");
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(applyOnBehalfLink));
        applyOnBehalfLink.click();
    }
}
