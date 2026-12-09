package com.givingforce.automation.pages.cx;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.GlobalSettings;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

public class DataEntry extends BasePage {
    Logger LOGGER = Logger.getLogger(DataEntry.class);

    public DataEntry(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    SoftAssert soft_assert = new SoftAssert();

    @FindBy(id = "business_area")
    private WebElement whichPartOfBusinessDoesThis;

    /**
     * Set default value to Which Part Of Business Does This Relate To Drop Down
     * List field.
     *
     * @return the AdminDataEntry class instance.
     */
    public DataEntry setBusinessArea(String BuinessArea) {
        try {
            LOGGER.info("In setBusinessArea()");
            LOGGER.info("Displayed Buiness Area List");
            new Select(whichPartOfBusinessDoesThis).selectByVisibleText(BuinessArea);
        } catch (Exception e) {
            LOGGER.error("Exception Found in Method as " + e);
            this.takeScreenshot("setBusinessArea");
        }
        return this;
    }

    @FindBy(name = "completing_for")
    private List<WebElement> someoneElse1;

    /**
     * Set default value to Someone Else Radio Button field.
     *
     * @return the DataEntry class instance.
     * @throws Exception
     */
    public DataEntry setSomeoneElseRadioButtonField(String someoneElse1Value) throws Exception {
        LOGGER.info("In setSomeoneElse1RadioButtonField()");
        if (isElementPresent(By.name("completing_for"))) {
            try {
                for (WebElement el : someoneElse1) {
                    LOGGER.info("In Loop Finding Element " + el.getText());
                    if (el.getAttribute("value").equals(someoneElse1Value)) {
                        LOGGER.info("In if, found " + el.getAttribute("value") + "matched");
                        if (!el.isSelected()) {
                            el.click();
                            LOGGER.info("Clicked on Element " + el.getText());
                        }
                        break;
                    }
                }
            } catch (Exception e) {
                LOGGER.error("Exception Found in Method as " + e);
                this.takeScreenshot("setSomeoneElseRadioButtonField");
            }
        }
        return this;
    }

    @FindBy(xpath = "//*[@id='details_myself']/div/div/div[1]/div/span[1]")
    private WebElement employeeReference;

    @Step("Select MySelf on DataEntry Page")
    public void selectMyself() {
        try {
            LOGGER.info("In selectMyself()");
            setSomeoneElseRadioButtonField("myself");
            soft_assert.assertTrue(employeeReference.getText().contains(this.getLoggedInUserName()),
                    "Clicked on My self for user" + employeeReference.getText());
        } catch (Exception e) {
            LOGGER.error("Exception in method " + e);
            this.takeScreenshot("selectMyself");
        }
    }

    @FindBy(id = "colleagueName")
    private WebElement pleaseSearchForTheirNameBelow;

    @Step("Select Someone else on DataEntry Page")
    public void selectSomeoneelse(String string) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            LOGGER.info("In selectSomeoneelse()");
            setSomeoneElseRadioButtonField("someone_else");
            if (isElementPresent(By.id("colleagueName"))) {
                wait.until(ExpectedConditions.elementToBeClickable(pleaseSearchForTheirNameBelow));
                setPleaseSearchForTheirNameBelowTextField(string);
                soft_assert.assertTrue(employeeReference.getText().contains(string),
                        "Clicked on Some One Else for user" + employeeReference.getText());
            }

        } catch (Exception e) {
            LOGGER.error("Exception in method " + e);
            this.takeScreenshot("selectSomeoneelse");
        }
    }

    /**
     * Set default value to Please Search For Their Name Below Text field.
     *
     * @return the AdminDataEntry class instance.
     */
    private DataEntry setPleaseSearchForTheirNameBelowTextField(String emp) {
        try {
            LOGGER.info("In setPleaseSearchForTheirNameBelowTextField()");
            WebDriverWait wait = new WebDriverWait(driver, 5);
            if (isElementPresent(By.id("colleagueName"))) {
                pleaseSearchForTheirNameBelow.sendKeys(emp);
                LOGGER.info("Entered User " + emp + " in Search  for their name below text box");
                wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id='ui-id-4']"))));
                driver.findElement(By.partialLinkText(emp)).click();
                LOGGER.info("Select User " + emp + " from list");
            }
        } catch (Exception e) {
            LOGGER.error("Exception in method " + e);
            this.takeScreenshot("setPleaseSearchForTheirNameBelowTextField");
        }
        return this;
    }

    @FindBy(xpath = "//*[@id='programme_id_chzn']/a")
    private WebElement chooseProgrammes;

    @FindBy(xpath = "//div[contains(@class, 'chzn-drop')/ul")
    private WebElement cUL;

    /**
     * Set default value to Choose Programmes Drop Down List field.
     *
     * @return the AdminDataEntry class instance.
     */
    @Step("Select Programme Rule from Drop Down List")
    public DataEntry setChooseProgrammesDropDownListField(String rule) {
        try {
            new WebDriverWait(driver, 5);
            chooseProgrammes.click();
            driver.findElement(By.xpath("//li[contains(@class, 'active-result') and contains(text(), '" + rule + "')]"))
                    .click();
        } catch (Exception e) {
            LOGGER.error("Exception in method " + e);
            this.takeScreenshot("setChooseProgrammesDropDownListField");
        }
        return this;
    }

    @FindBy(id = "activity_start_date")
    private WebElement startDate;

    /**
     * Set default value to Start Date Text field.
     *
     * @return the AdminDataEntry class instance.
     */
    @Step("Select Start Date")
    public DataEntry setStartDateTextField(String startDateValue) {
        try {
            startDate.sendKeys(startDateValue);
            WebDriverWait wait = new WebDriverWait(driver, 5);
            LOGGER.info("Date in calendar is " + startDateValue);
            wait.until(ExpectedConditions.elementToBeClickable(startDate));
            startDate.click();
            wait.until(ExpectedConditions
                    .elementToBeClickable(driver.findElement(By.xpath("//div[contains(@class, 'datepicker')"))));
            // cal.click();
            selectCalDate(startDateValue);

        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("selectStartDate");
        }
        return this;
    }

    @FindBy(id = "activity_end_date")
    private WebElement endDate;

    /**
     * Set default value to Start Date Text field.
     *
     * @return the AdminDataEntry class instance.
     */
    @Step("Select Start Date")
    public DataEntry setEndDateTextField(String endDateValue) {
        try {
            endDate.sendKeys(endDateValue);
            WebDriverWait wait = new WebDriverWait(driver, 5);
            LOGGER.info("Date in calendar is " + endDateValue);
            wait.until(ExpectedConditions.elementToBeClickable(startDate));
            endDate.click();
            wait.until(ExpectedConditions
                    .elementToBeClickable(driver.findElement(By.xpath("//div[contains(@class, 'datepicker')"))));
            selectCalDate(endDateValue);

        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("setEndDateTextField");
        }
        return this;
    }

    @FindBy(css = "input#activity_name")
    private WebElement nameTheActivity;

    /**
     * Set default value to Name The Activity Text field.
     *
     * @return the AdminDataEntry class instance.
     */
    @Step("Enter Name The Activit yText Field")
    public void setNameTheActivityTextField(String string) {
        LOGGER.info("Activity Name is" + string);
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            nameTheActivity.clear();
            LOGGER.info("Activity text" + string);
            nameTheActivity.sendKeys(string);
        } else {
            nameTheActivity.clear();
            LOGGER.info("Activity text" + string);
            Actions actions = new Actions(driver);
            actions.moveToElement(nameTheActivity);
            actions.click();
            actions.sendKeys(string);
            actions.build().perform();
        }
    }

    @FindBy(xpath = "//*[@id='coding_2_chzn']//input")
    private WebElement coding;

    /**
     * Set default value to Subject Focus Please Select One Drop Down List
     * field.
     *
     * @return the AdminDataEntry class instance.
     */
    public DataEntry setFocusDropDownListField(String string) {
        new WebDriverWait(driver, 5);
        try {
            coding.click();
            Thread.sleep(1000);
            driver.findElement(By.xpath("//li[contains(text(), '" + string + "')] ")).click();
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return this;
    }

    @Step("Select Activity Start date")
    public void selectActivityStartDate(String date) throws ParseException, InterruptedException {
        try {
            WebElement cal = driver.findElement(By.cssSelector("#activity_start_date+*"));
            LOGGER.info("Date in parameter is" + date);
            WebDriverWait wait = new WebDriverWait(driver, 100);
            LOGGER.info("Date in calendar is " + date);
            cal.click();
            wait.until(ExpectedConditions.elementToBeClickable(
                    driver.findElement(By.xpath("//div[@class='datepicker-days']//tfoot/tr[2]/th"))));
            driver.findElement(By.xpath("//div[@class='datepicker-days']//tfoot/tr[2]/th")).click();
            cal.click();
            selectCalDate(date);
        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("selectStartDate");
        }
    }

    @Step("Select Activity End date")
    public void selectActivityEndDate(String date) throws ParseException, InterruptedException {
        try {
            WebElement cal = driver.findElement(By.cssSelector("#activity_end_date+*"));
            LOGGER.info("Date in parameter is" + date);
            WebDriverWait wait = new WebDriverWait(driver, 5);
            LOGGER.info("Date in calendar is " + date);
            wait.until(ExpectedConditions.elementToBeClickable(cal));
            cal.click();
            wait.until(ExpectedConditions.elementToBeClickable(
                    driver.findElement(By.xpath("//div[@class='datepicker-days']//tfoot/tr[2]/th"))));
            driver.findElement(By.xpath("//div[@class='datepicker-days']//tfoot/tr[2]/th")).click();
            cal.click();
            selectCalDate(date);
        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("selectStartDate");
        }
    }

    @FindBy(css = "input#q_id-1204")
    WebElement projectNo;

    @FindBy(css = "input[name='q_id-1205'][value='Yes']")
    WebElement activityRadio;

    @FindBy(css = "input#q_id-1207")
    WebElement workHrs;

    @Step("Select Currency")
    private void currencyDropDown(String currency, WebElement element) {
        Select select = new Select(element);
        select.selectByVisibleText(currency);
    }

    @Step("Volunteering Questionair form")
    public void volQuestionair(String projNo, String workHour, String currency) {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Project No" + projNo);
        LOGGER.info("Work hours" + workHour);
        LOGGER.info("Currency" + currency);
        if (isElementExists(By.cssSelector("input#q_id-1204"))) {
            projectNo.clear();
            projectNo.sendKeys(projNo);
        }
        if (activityRadio.isDisplayed()) {
            wait.until(ExpectedConditions.elementToBeClickable(activityRadio));
            activityRadio.click();
        }
        if (isElementExists(By.cssSelector("select[name='q_id-1216']"))) {
            WebElement element = driver.findElement(By.cssSelector("select[name='q_id-1216']"));
            this.currencyDropDown(currency, element);
        }
        workHrs.clear();
        workHrs.sendKeys(workHour);
    }

    @FindBy(xpath = "//input[@id='q_id-1103']")
    WebElement raisedAmt;
    @FindBy(xpath = "//input[@id='q_id-1104']")
    WebElement matchedAmt;
    @FindBy(xpath = "//select[@name='q_id-1102']")
    WebElement currencydropdn;

    @Step("match fundraising Questionair form")
    public void mfQuestionair(String projNo, String raisedAmount, String matchedAmount, String currency) {
        LOGGER.info("Project No" + projNo);
        LOGGER.info(raisedAmount);
        LOGGER.info(matchedAmount);
        LOGGER.info("Currency" + currency);
        WebElement projectNo = driver.findElement(By.xpath("//input[@id='q_id-1101']"));
        projectNo.sendKeys(projNo);
        this.currencyDropDown(currency, currencydropdn);
        raisedAmt.sendKeys(raisedAmount);
        matchedAmt.sendKeys(matchedAmount);
    }

    @Step("payroll giving Questionair form")
    public void pgQuestionair(String donationAmount, String currency) {
        LOGGER.info(donationAmount);
        LOGGER.info("Currency" + currency);
        WebElement element = driver.findElement(By.xpath("//select[@name='q_id-1305']"));
        this.currencyDropDown(currency, element);
        driver.findElement(By.xpath("//input[@name='q_id-1303']")).sendKeys(donationAmount);
    }

    @FindBy(xpath = "//a[contains(text(),'Your records')]")
    WebElement yourRecordLink;

    @Step("Clicking on Your Record method")
    public void clickOnYourRecordLink() {
        LOGGER.info("Inside Your Record method");
        yourRecordLink.click();
    }

    @Step("Clicking on Edit Record Link  method")
    public void clickOnEditRecordLink() {
        LOGGER.info("Inside Edit Record  Link method");
        driver.findElement(By.partialLinkText("edit")).click();
    }

    @FindBy(xpath = "//*[@id='coding_1_chzn']")
    WebElement themelist;

    @FindBy(xpath = "//*[@id='coding_1_chzn']//ul[@class='chzn-results']/li[1]")
    WebElement theme11;

    @Override
    @Step("Select Theme")
    public void themeselect() {
        WebDriverWait wait = new WebDriverWait(driver, 30);
        if (isElementExists(By.xpath("//*[@id='coding_1_chzn'] "))) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='coding_1_chzn'] ")));
            themelist.click();
        }
        if (isElementExists(By.xpath("//*[@id='coding_1_chzn']//ul[@class='chzn-results']/li[1]"))) {
            wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//*[@id='coding_1_chzn']//ul[@class='chzn-results']/li[1]")));
            theme11.click();
        }
    }

    @FindBy(xpath = "//*[@id='coding_2_chzn']//ul[@class='chzn-results']/li[1]")
    WebElement programme2;

    @FindBy(css = "#coding_2_chzn")
    WebElement proginput;

    @Override
    @Step("Clicking on coding2 tag")
    public void checkProgramme2() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 30);
        if (isElementExists(By.cssSelector("#coding_2_chzn"))) {
            proginput.click();
        }
        if (isElementExists(By.xpath("//*[@id='coding_2_chzn']//ul[@class='chzn-results']/li[1]"))) {
            wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.xpath("//*[@id='coding_2_chzn']//ul[@class='chzn-results']/li[1]")));
            programme2.click();
        }
    }

    @FindBy(xpath = "//*[@id='coding_2_chzn']//ul[@class='chzn-results']/li[1]")
    WebElement programme3;
    @FindBy(css = "#coding_3_chzn")
    WebElement proginput3;

    @Override
    @Step("Clicking on coding3 tag")
    public void checkProgramme3() throws InterruptedException {
        if (isElementExists(By.cssSelector("#coding_3_chzn"))) {
            proginput3.click();
        }
        Thread.sleep(1000);
        if (isElementExists(By.xpath("//*[@id='coding_2_chzn']//ul[@class='chzn-results']/li[1]"))) {
            programme3.click();
        }
    }

    @FindBy(css = "#coding_4_chzn > ul > li > input")
    WebElement proginput4;

    @FindBy(css = ".chzn-results > li[id=coding_4_chzn_o_0]")
    WebElement programme4;

    @Override
    @Step("Clicking on coding4 tag")
    public void checkProgramme4() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 30);
        if (isElementExists(By.cssSelector("#coding_4_chzn > ul > li > input"))) {
            proginput4.click();
        }
        Thread.sleep(1000);
        if (isElementExists(By.cssSelector(".chzn-results > li[id=coding_4_chzn_o_0]"))) {
            wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.cssSelector(".chzn-results > li[id=coding_4_chzn_o_0]")));
            programme4.click();
        }
    }

    @Step("Selectiong coding tags")
    public void cxCodingTags() {
        try {
            String codingField = GlobalSettings.getInstance().getSetting("coding_fields_cx");
            LOGGER.info("Global settting: " + codingField);
            String[] codingtags = codingField.split(",");
            for (String i : codingtags) {
                if (i.equals("CODING_1")) {
                    LOGGER.info("calling method for coding tag 1");
                    themeselect();
                }
                if (i.equals("CODING_2")) {
                    LOGGER.info("calling method for coding tag 2");
                    checkProgramme2();
                }
                if (i.equals("CODING_3")) {
                    LOGGER.info("calling method for coding tag 3");
                    checkProgramme3();
                }
                if (i.equals("CODING_4")) {
                    LOGGER.info("calling method for coding tag 4");
                    checkProgramme4();
                }
            }
        } catch (Exception e) {
            LOGGER.error("Error calling method for coding tags" + e.getMessage());
            this.takeScreenshot("Volcodingtags");
        }
    }

    @Step("Validate Activity Name")
    public void validateActivityName(String errormsg) {
        LOGGER.info(errormsg);
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//input[@id='activity_name']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(errormsg), true);
        soft_assert.assertAll();
    }

    @Step("Validate Charity Name")
    public void validateCharityName(String errormsg) {
        LOGGER.info(errormsg);
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//input[@id='charity_name']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(errormsg), true);
        soft_assert.assertAll();
    }

    @Step("Validate Activity Start Date")
    public void validateActivityStartDate(String errormsg) {
        LOGGER.info(errormsg);
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//input[@id='activity_start_date']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(errormsg), true);
        soft_assert.assertAll();
    }

    @Step("Validate Activity End Date")
    public void validateActivityEndDate(String errormsg) {
        LOGGER.info(errormsg);
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//input[@id='activity_end_date']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(errormsg), true);
        soft_assert.assertAll();
    }

    public void validateProgramRule(String errormsg) {
        LOGGER.info(errormsg);
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("// span[contains(text(),'Select program rule')]/../../"));
        soft_assert.assertEquals(error.equalsIgnoreCase(errormsg), true);
        soft_assert.assertAll();
    }

    @Step("Validate Coding Theme Field")
    public void validateRecordPageCodingTheme(String string) throws IOException {
        String s = GlobalSettings.getInstance().getSetting("coding_fields_cx");
        LOGGER.info(s);
        SoftAssert soft_assert = new SoftAssert();
        if (s.contains("CODING_1")) {
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='coding_1_chzn']"));
            LOGGER.info(error);
            soft_assert.assertEquals(error.equalsIgnoreCase(string), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Coding Programm Field")
    public void validateRecordPageCodingProgramme(String string) throws IOException {
        String s = GlobalSettings.getInstance().getSetting("coding_fields_cx");
        LOGGER.info(s);
        SoftAssert soft_assert = new SoftAssert();
        if (s.contains("CODING_2")) {
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='coding_2_chzn']"));
            LOGGER.info(error);
            soft_assert.assertEquals(error.equalsIgnoreCase(string), true);
            soft_assert.assertAll();
        }
    }

    @Step("Clicking on Submit Button")
    public void clickOnSubmit() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement element = driver.findElement(By.xpath("//input[@id='btnSubmit']"));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
        this.checkForClashPopUp();
    }

    @Step("Verify Application Updated or not")
    public void verifyAppUpdate(String expectedtxt) {
        String updatetxt = driver.findElement(By.xpath("//span[@class='f-label']")).getText();
        LOGGER.info("Application Updated text" + updatetxt);
        LOGGER.info("Expected text" + expectedtxt);
        Assert.assertEquals(expectedtxt.equalsIgnoreCase(updatetxt), true);
    }

    @FindBy(css = "input[value='Continue  > >']")
    WebElement continueButton;
    @FindBy(id = "continue-button")
    WebElement contiuneOnClashPopup;

    private void clickOnclashOfPopUp() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        try {
            if (isElementPresent(By.xpath("//*[contains(text(),'Warning')]"))) {
                wait.until(ExpectedConditions.elementToBeClickable(contiuneOnClashPopup));
                contiuneOnClashPopup.click();
            }
        } catch (Exception e) {
            this.takeScreenshot("clickOnclashOfPopUp()");
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @Step("Clicking on continue button")
    public void clickOnContinueButton() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        continueButton.click();
        Thread.sleep(5000);
        this.clickOnclashOfPopUp();
    }

    @FindBy(css = "input[name='confirm']")
    WebElement confirmBtn;

    @Step("Click On Confirm Button")
    public void clickOnConfirmBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(confirmBtn));
        confirmBtn.click();
    }

    @FindBy(css = "select#contribution1_type1")
    WebElement contribution1Dropdown;

    @FindBy(css = "select#contribution2_type1")
    WebElement contribution2Dropdown;

    @FindBy(css = "select#contribution3_type1")
    WebElement contribution3Dropdown;

    @FindBy(css = "input#contribution1_amount1")
    WebElement contribution1Amt;

    @FindBy(css = "input#contribution2_amount1")
    WebElement contribution2Amt;

    @FindBy(css = "input#contribution3_amount1")
    WebElement contribution3Amt;

    @Step("Select Cost And Contribution Questionaire")
    public void selectCostAndContribution(String cashCode, String amt, String inkindContri, String fundraising) {
        this.selectContribution1(amt, cashCode);
        this.selectInKindContribution(inkindContri, amt);
        this.selectFundraising(fundraising, amt);
    }

    private void selectContribution1(String amt, String cashCode) {
        try {
            if (isElementPresent(By.cssSelector("select#contribution1_type1"))) {
                LOGGER.info("Cost code" + cashCode);
                Select se = new Select(contribution1Dropdown);
                se.selectByVisibleText(cashCode);
            }
            if (isElementPresent(By.cssSelector("input#contribution1_amount1"))) {
                LOGGER.info("Amount " + amt);
                contribution1Amt.sendKeys(amt);
            }
        } catch (Exception e) {
            LOGGER.error("Exception" + e.getMessage());
        }
    }

    private void selectInKindContribution(String inkindContri, String amt) {
        try {
            if (isElementPresent(By.cssSelector("select#contribution2_type1"))) {
                Select se = new Select(contribution2Dropdown);
                LOGGER.info("In Kind Contribution" + inkindContri);
                se.selectByVisibleText(inkindContri);
            }
            if (isElementPresent(By.cssSelector("input#contribution2_amount1"))) {
                LOGGER.info("Amount " + amt);
                contribution2Amt.sendKeys(amt);
            }
        } catch (Exception e) {
            LOGGER.error("Exception" + e.getMessage());
        }
    }

    private void selectFundraising(String fundraising, String amt) {
        try {
            if (isElementPresent(By.cssSelector("select#contribution3_type1"))) {
                Select se = new Select(contribution3Dropdown);
                LOGGER.info("In Kind Contribution" + fundraising);
                se.selectByVisibleText(fundraising);
            }
            if (isElementPresent(By.cssSelector("input#contribution3_amount1"))) {
                LOGGER.info("Amount " + amt);
                contribution3Amt.sendKeys(amt);
            }
        } catch (Exception e) {
            LOGGER.error("Exception" + e.getMessage());
        }
    }

    @FindBy(css = "input.btn.btn-primary")
    WebElement clickOnContinueBtn;

    @Step("Click On Continue Button")
    public void clickOnContinueBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnContinueBtn));
        clickOnContinueBtn.click();
        this.checkForClashPopUp();
    }

    @FindBy(xpath = "//div[@class='noty_message']/span[@class='noty_text']")
    WebElement favoriteNotyMsg;

    /*
     * This function is for setting or unsetting as favorite to application
     */
    @Step("Set or Unset an application as favorite")
    public void adminSetUnsetFavorite(String oppTitle, String favoriteAction) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        SoftAssert soft_assert = new SoftAssert();
        WebElement favorite = driver.findElement(By
                .xpath("//td[contains(text(), '" + oppTitle + "')]/../td[1]/div/img[contains(@id, 'img_favourite_')]"));
        wait.until(ExpectedConditions.visibilityOf((favorite)));
        wait.until(ExpectedConditions.elementToBeClickable(favorite));
        switch (favoriteAction) {
        case "unset":
            wait.until(ExpectedConditions.visibilityOf((favorite)));
            LOGGER.info(favorite.getAttribute("src"));
            if (favorite.getAttribute("src").endsWith("favourite.png")) {
                favorite.click();
                wait.until(ExpectedConditions.visibilityOf((favoriteNotyMsg)));
                String notyText = favoriteNotyMsg.getText();
                LOGGER.info("Message on noty: " + notyText);
                soft_assert.assertEquals(notyText, "Application un-starred");
            } else {
                LOGGER.info("Already not favorite");
            }
            break;
        default:
            wait.until(ExpectedConditions.visibilityOf((favorite)));
            LOGGER.info(favorite.getAttribute("src"));
            if (favorite.getAttribute("src").endsWith("favourite.png")) {
                LOGGER.info("Already favorite");
            } else {
                favorite.click();
                wait.until(ExpectedConditions.visibilityOf((favoriteNotyMsg)));
                String notyText = favoriteNotyMsg.getText();
                LOGGER.info("Message on noty: " + notyText);
                soft_assert.assertEquals(notyText, "Application starred");
            }
            break;
        }
        soft_assert.assertAll();
    }

}
