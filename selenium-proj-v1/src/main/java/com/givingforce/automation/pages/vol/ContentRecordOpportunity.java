package com.givingforce.automation.pages.vol;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.text.ParseException;
import java.util.NoSuchElementException;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.FormFieldSettings;
import com.givingforce.automation.util.GlobalSettings;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

/**
 * Project Name : com.givingforce
 * Author : Rajesh Patil
 * Version : V1.0
 * Date of Creation : 12-Feb-18
 * Modification History :
 * Date of change : 12-Feb-18
 * Version : V1.1
 * Usage : This class is used for Recordbased Opportunity (Record Opportunity) in volunteering module
 * changed function : def func1
 * change description :
 * Modified By :
 */

/**
 * @author rajeshpatil
 *
 */
public class ContentRecordOpportunity extends BasePage {

    public ContentRecordOpportunity(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    Logger LOGGER = Logger.getLogger(ContentRecordOpportunity.class);

    @Step("Entering Skill Hours Data")
    private void setSkillHours(String skillHours, String skillMin) {
        setSkilledHourTextField(skillHours);
        setSkilledMinutesTextField(skillMin);
        setNonSkilledHourTextFiled(skillHours);
        setNonSkilledMinutesTextField(skillMin);
    }

    @FindBy(xpath = "//a[@href='/uservol/application/overview']")
    WebElement clickOnVol;

    @Step("Clicking on Voluntering link")
    public void clickOnVol() throws InterruptedException {
        Thread.sleep(1000);
        clickOnVol.sendKeys("");
        clickOnVol.click();
        LOGGER.info("clicking on  volunteering link");
    }

    @Step("Entering setWorkHour Data")
    private void setWorkHours(String workHours, String workMin) {
        this.setWorkHourTextField(workHours);
        this.setWorkMinutesTextField(workMin);
    }

    @FindBy(id = "skill-min-personal-1")
    WebElement personalmin;

    @Step("Entering personalmin Data")
    private void setPersonalSkilledMinutesTextField(String perskillmin) {
        LOGGER.info("Personam Skilled Min" + perskillmin);
        personalmin.clear();
        personalmin.sendKeys(perskillmin);
    }

    @FindBy(id = "skill-personal-1")
    WebElement personalhour;

    @Step("Entering Personal Hours Data")
    private void setPersonalSkilledHourTextField(String perskillhr) {
        LOGGER.info(perskillhr);
        personalhour.clear();
        personalhour.sendKeys(perskillhr);
    }

    @FindBy(id = "skill-min-non-skilled-1")
    WebElement nonskillmin;

    @Step("Entering nonskillmin Hours Data")
    private void setNonSkilledMinutesTextField(String nonskilmin) {
        nonskillmin.sendKeys(nonskilmin);
        LOGGER.info(nonskilmin);
    }

    @FindBy(id = "skill-non-skilled-1")
    WebElement nonskillhr;

    @Step("Entering nonskillhr Hours Data")
    private void setNonSkilledHourTextFiled(String nonskilhr) {
        nonskillhr.clear();
        nonskillhr.sendKeys(nonskilhr);// Set non skilled hour in feedback
    }

    @FindBy(id = "skill-min-skilled-1")
    WebElement skillminute;

    @Step("Entering skillminute Data")
    private void setSkilledMinutesTextField(String skillmin) {
        LOGGER.info("Skilled Min" + skillmin);
        skillminute.clear();
        skillminute.sendKeys(skillmin);// Set skilled minute in feedback
    }

    @FindBy(id = "skill-skilled-1")
    WebElement skillhr;

    @Step("Entering skillhr Data")
    private void setSkilledHourTextField(String skilhr) {
        skillhr.sendKeys(skilhr);
    }

    @FindBy(id = "skill-min-actual-1")
    private WebElement workminute;

    @Step("Entering workminute Data")
    private void setWorkMinutesTextField(String workmin) {
        try {
            SoftAssert soft_assert = new SoftAssert();
            soft_assert.assertTrue(workhour.isDisplayed());
            LOGGER.info(workmin);
            workminute.clear();
            workminute.sendKeys(workmin); // Method for set work minute in
            // feedback

            soft_assert.assertAll();
        } catch (Exception e) {
            LOGGER.error("Exception", e);
            this.takeScreenshot("setWorkMinutesTextField");
        }
    }

    @FindBy(id = "skill-actual-1")
    private WebElement workhour;

    private void setWorkHourTextField(String workhrs) {
        LOGGER.info("Work Hours" + workhrs);
        workhour.clear();
        workhour.sendKeys(workhrs); // Method for set work hours in feedback
        LOGGER.info(workhrs);
    }

    /*
     * This Method is for Employee Experience in Feedback page.
     */
    public void feelFeedbackExperience() throws NoSuchElementException {
        this.isElementExists(By.xpath("//*[@id='experienceExpandLink' and contains(., 'Your experience')]"));
        if (true) {
            try {
                if (this.isElementPresent(
                        By.xpath("//*[@id='experienceExpandLink' and contains(@class, 'faux-link expand-open')]"))) {
                    LOGGER.info(
                            "In setSkillHours creation method:Record type of ContentRecordOpportunity, check if experience expand link is expanded");
                } else if (this.isElementPresent(
                        By.xpath("//*[@id='experienceExpandLink' and contains(@class, 'faux-link expand')]"))) {
                    driver.findElement(
                            By.xpath("//*[@id='experienceExpandLink' and contains(@class, 'faux-link expand')]"))
                            .click();
                    LOGGER.info(
                            "In setSkillHours creation method:Record type of ContentRecordOpportunity, clicked on link is expanded");
                }
            } catch (Exception e) {
                LOGGER.error(
                        "In setSkillHours creation method:Record type of ContentRecordOpportunity, clicked on link is expanded",
                        e);
                this.takeScreenshot("feelFeedbackExperience");
            }
            try {
                if (this.isElementPresent(
                        By.cssSelector(".checkbox > ul:nth-child(1) > li:nth-child(1) > label:nth-child(1)"))) {
                    this.checkCheckBox(
                            By.cssSelector(".checkbox > ul:nth-child(1) > li:nth-child(1) > label:nth-child(1)"));
                    LOGGER.info("In setSkillHours creation method:Record type ofContentRecordOpportunity, check radio");
                    LOGGER.info(
                            "In setSkillHours creation method:Record type of ContentRecordOpportunity, check radio");
                    driver.findElement(By.cssSelector("div.star-rating:nth-child(5) > a:nth-child(1)")).click();
                    LOGGER.info(
                            "In setSkillHours creation method:Record type of ContentRecordOpportunity, Give Rating 4");
                    this.checkCheckBox(By.cssSelector("label.radio-inline:nth-child(1)"));
                }
            } catch (Exception e) {
                LOGGER.error("In setSkillHours creation method:Record type of ContentRecordOpportunity, check radio");
                this.takeScreenshot("feelFeedbackExperience");
            }
        }
    }

    /*
     * This method is for volunterring module Entered cost & Contribution Form
     * Field.
     */
    @FindBy(id = "currencies")
    private WebElement selectCurrency1;

    @FindBy(id = "fundraising_amount_local")
    private WebElement funrasingAmount;

    @FindBy(id = "donation_amount")
    private WebElement costsDonationsFromCostCentre;

    @FindBy(id = "inkind_type1")
    private WebElement inkindContributionsIfApplicable1;

    @FindBy(id = "inkind_note1")
    private WebElement inkindContributionsIfApplicable2;

    @FindBy(id = "inkind_amount1")
    private WebElement inkindContributionsIfApplicable3;

    public void selectVolUserConstAndContributions(String FundrasingAmount, String DonationAmount, String Description,
            String ContributionAmount) {
        try {
            funrasingAmount.sendKeys(FundrasingAmount);
            LOGGER.info("User Vol Record Opp Cost & Contribution, Entered Fundrasing Amount");
            costsDonationsFromCostCentre.sendKeys(DonationAmount);
            LOGGER.info("User Vol Record Opp Cost & Contribution, Entered Costs / donations from cost centre");
            inkindContributionsIfApplicable1.click();
            driver.findElement(By.xpath("//*[@id='inkind_type1']/option[2]")).click();
            LOGGER.info("User Vol Record Opp Cost & Contribution, Select Equipment Type");
            inkindContributionsIfApplicable2.sendKeys(Description);
            LOGGER.info("User Vol Record Opp Cost & Contribution, Entered Description");
            inkindContributionsIfApplicable3.sendKeys(ContributionAmount);
            LOGGER.info("User Vol Record Opp Cost & Contribution, Entered Amount");
        } catch (Exception e) {
            LOGGER.error("User Vol Record Opp Cost & Contribution,Exception: ", e);
            this.takeScreenshot("selectVolUserConstAndContributions");
        }

    }

    public void setUserVolRecordDescription(String description) {
        try {
            String stat = FormFieldSettings.getInstance().getSetting("description", "USER_VOL_RECORD");
            String stat1 = FormFieldSettings.getInstance().getSetting("describe_opportunity", "USER_VOL_RECORD");
            if (stat.equalsIgnoreCase("A") || stat1.equalsIgnoreCase("A")) {
                this.describeOpportunity(description);
            } else if (stat.equals("I") || stat == null) {
                LOGGER.info("Form Filed Setting for Description is not active");
            }
        } catch (Exception e) {
            LOGGER.error("Exception in method setVolDescription", e);
            this.takeScreenshot("setUserVolRecordDescription");
        }
    }

    @FindBy(id = "story_desc")
    WebElement yourStoryTxtArea;

    public void enterYourStory(String story) {
        SoftAssert soft_assert = new SoftAssert();
        try {
            String stat = FormFieldSettings.getInstance().getSetting("story_desc", "USER_VOL_RECORD");
            LOGGER.info("Story Desc field is " + stat);
            if (stat.equals("A")) {
                yourStoryTxtArea.clear();
                yourStoryTxtArea.sendKeys(story);
                soft_assert.assertEquals(true, yourStoryTxtArea.isDisplayed());
                LOGGER.info("Your Story is enterd");
            }
        } catch (Exception e) {
            LOGGER.error("Your story has exception ", e);
            this.takeScreenshot("enterYourStory");
        }
    }

    /**
     * This method is used for user side record opportunity. To get charity name
     * from fomfield
     */
    public void enterUserVolRecordCharity(String string) {
        try {
            String stat = FormFieldSettings.getInstance().getSetting("charity_name", "USER_VOL_RECORD");
            if (stat.equalsIgnoreCase("A")) {
                enterCharityName(string);
                LOGGER.info("Entered Charity name formfield is Enabled for record opportunity");
            } else if (stat != "A" || stat == null) {
                LOGGER.info("Charity name formfield is disabled for record opportunity");
            }
        } catch (Exception e) {
            LOGGER.error("Charity name formfield for record opporuntity is not entered ", e);
            this.takeScreenshot("UserVolRecordCharity");
        }
    }

    public void enterUserVolRecordoppTitle(String string) {
        try {
            String stat = FormFieldSettings.getInstance().getSetting("title", "USER_VOL_RECORD");
            if (stat.equalsIgnoreCase("A")) {
                oppTitle(string);
                LOGGER.info("Entered Opportunity Title for Record opp, formfield is Enabled for record opportunity");
            } else if (stat != "A" || stat == null) {
                LOGGER.info("Charity title formfield is disabled for record opportunity");
            }
        } catch (Exception e) {
            LOGGER.error("Charity title formfield for record opporuntity is not entered ", e);
            this.takeScreenshot("enterUserVolRecordoppTitle");
        }
    }

    /*
     * Method is check if User Vol record page training detail list shows & user
     * select it.
     */
    public void selectUserVolRecordSkillsTraining() {
        try {

            String stat = FormFieldSettings.getInstance().getSetting("skills-and-training", "USER_VOL_RECORD");
            String stat1 = FormFieldSettings.getInstance().getSetting("skills", "USER_VOL_RECORD");
            if (stat.equalsIgnoreCase("A") && stat1.equalsIgnoreCase("A")) {
                selectSkillsTraining();
            } else if (stat != "A" || stat == null) {
                LOGGER.info("Form Filed Setting for VolRecordSkillsTraining is not active");
            }
        } catch (Exception e) {
            LOGGER.error(
                    "User Record Vol setUserVolRecordSkillsTraining formfield for record opporuntity is not entered ",
                    e);
            this.takeScreenshot("setUserVolRecordSkillsTraining");
        }
    }

    public void enterUserVolRecordContactDetails(String name, String phone, String mail) {
        new WebDriverWait(driver, 30);
        String stat = FormFieldSettings.getInstance().getSetting("charity_contact", "USER_VOL_RECORD");
        String cname = FormFieldSettings.getInstance().getSetting("contact_name", "USER_VOL_RECORD");
        String cphone = FormFieldSettings.getInstance().getSetting("contact_tel", "USER_VOL_RECORD");
        String cmail = FormFieldSettings.getInstance().getSetting("contact_email", "USER_VOL_RECORD");
        if (stat.equalsIgnoreCase("A")) {
            if (cname.equalsIgnoreCase("A")) {
                enterContactName(name);
            } else {
                LOGGER.info("Contact Name on Record Team opp is not enabled");
            }
            if (cphone.equalsIgnoreCase("A")) {
                enterContactPhone(phone);
            } else {
                LOGGER.info("Contact Phone on Record Team opp is not enabled");
            }
            if (cmail.equalsIgnoreCase("A")) {
                enterContactEmail(mail);
            } else {
                LOGGER.info("Contact Email on Record Team opp is not enabled");
            }
        }
    }

    @Step("Set FeedBack")
    public void setFeedback(String workHours, String workMin, String skilledHours, String skilledMin) {
        try {
            String s = GlobalSettings.getInstance().getSetting("volunteering_type");
            String empfeedback = FormFieldSettings.getInstance().getSetting("emp_feedback", "USER_VOL_RECORD");
            LOGGER.info(empfeedback);
            LOGGER.info("In Set Feedback Method");
            if (empfeedback.equalsIgnoreCase("A")) {
                if (s.equalsIgnoreCase("1")) {
                    LOGGER.info("In Set Feedback Method with volunteering_type 1");
                    setWorkHours(workHours, workMin);
                    setPersonalSkilledHourTextField(skilledHours);
                    setPersonalSkilledMinutesTextField(skilledMin);
                } else if (s.equalsIgnoreCase("2")) {
                    LOGGER.info("In Set Feedback Method with volunteering_type 2");
                    setSkillHours(workHours, workMin);
                    setPersonalSkilledHourTextField(skilledHours);
                    setPersonalSkilledMinutesTextField(skilledMin);
                } else if (s.equalsIgnoreCase("3")) {
                    LOGGER.info("In Set Feedback Method with volunteering_type 3");
                    setWorkHours(workHours, workMin);
                    setPersonalSkilledHourTextField(skilledHours);
                    setPersonalSkilledMinutesTextField(skilledMin);
                }
                String costAndContribution = FormFieldSettings.getInstance().getSetting("cost_and_contribution_section",
                        "USER_VOL_RECORD");
                LOGGER.info(costAndContribution);
                if (costAndContribution.equalsIgnoreCase("A")) {
                    LOGGER.info("In Cost and Cotribution section");
                    selectVolUserConstAndContributions("5", "10", "Desc", "2");
                }
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("setFeedback");
        }
    }

    @FindBy(id = "btnAddTeamMember")
    WebElement addTeamButton;

    @FindBy(css = "input#memberType")
    WebElement addTeamPopup;

    @FindBy(id = "memberType")
    WebElement colleague;

    @FindBy(id = "colleagueName")
    WebElement colleageTxt;

    @FindBy(xpath = "//body/ul/li")
    WebElement list;

    @FindBy(id = "inviteButton")
    WebElement inviteButton;

    @FindBy(xpath = ".//button[contains(text(), 'Add Colleague to the Team')]")
    WebElement addColleagueToTeam;

    @FindBy(css = "button.btn.btn-default")
    WebElement closeTeamMemberPopup;

    @Step("Add Team Member teamMember")

    public void clickRecordAddTeamMember(String string) throws Exception {
        try {
            SoftAssert soft_assert = new SoftAssert();
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            String stat = GlobalSettings.getInstance().getSetting("vol_guests_allowed");
            wait.until(ExpectedConditions.elementToBeClickable(addTeamButton));
            soft_assert.assertTrue(addTeamButton.isDisplayed());
            wait.until(ExpectedConditions.elementToBeClickable(addTeamButton));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                addTeamButton.sendKeys("");
                addTeamButton.click();
            } else {
                addTeamButton.click();
            }
            LOGGER.info("Clicked on Team Member Button");
            wait.until(ExpectedConditions.visibilityOf(colleageTxt));
            if (stat.equals("A")) {
                soft_assert.assertTrue(colleague.isDisplayed());
                colleague.click(); // click on colleage radio button
            }
            colleageTxt.sendKeys(string);
            Thread.sleep(1000);
            driver.findElement(By.xpath("//a[contains(.,'" + string + "')]")).click();
            LOGGER.info("Added Team Member " + string);
            Thread.sleep(1000);
            driver.findElements(By.cssSelector(".btn.btn-success.colleagueItem")).size();
            if (true) {
                addColleagueToTeam.sendKeys("");
                addColleagueToTeam.click();
                LOGGER.info("Clicked on add colleague button");
                wait.until(ExpectedConditions.elementToBeClickable(closeTeamMemberPopup));
                closeTeamMemberPopup.sendKeys("");
                closeTeamMemberPopup.click();
                Thread.sleep(1000);
                if (this.isElementPresent(By.xpath("//input[(@type='hidden') and (@value ='" + string + "')]"))) {
                    LOGGER.info("User " + string + " Successfully added as Team Member");
                } else {
                    LOGGER.info("Not able to add user" + string);
                }
            }
        } catch (InterruptedException e) {
            LOGGER.error("Not able to add Team Member " + string, e);
            this.takeScreenshot("clickRecordAddTeamMember");
        }
    }

    @FindBy(id = "dialog-normal-hour-logging-everyone")
    WebElement logHourPopUp;

    @FindBy(css = "#normal-logging-everyone-link")
    WebElement logHoursbtn;

    @FindBy(id = "input-all-actual")
    WebElement workHourInput;

    @FindBy(id = "input-all-min-actual")
    WebElement workMinInput;

    @FindBy(id = "input-all-personal")
    WebElement personalHourInput;

    @FindBy(id = "input-all-min-personal")
    WebElement personalMinInput;

    @FindBy(id = "input-all-skilled")
    WebElement skillHourInput;

    @FindBy(id = "input-all-min-skilled")
    WebElement skillMinInput;

    @FindBy(id = "input-all-non-skilled")
    WebElement nonSkillHourInput;

    @FindBy(id = "input-all-min-non-skilled")

    WebElement nonSkillMinInput;

    @FindBy(id = "input-all-skill-1")

    WebElement accountFinanceHourInput;

    @FindBy(id = "input-all-min-skill-1")

    WebElement accountFinanceMinInput;

    @FindBy(xpath = "//*[@name='submitted']//following-sibling::input[@id='btnSetLoggedHours']")

    WebElement addHourTally;

    @Step("Set FeedBack For Record Team Members")
    public void setTeamFeedback() {
        try {
            String s = GlobalSettings.getInstance().getSetting("volunteering_type");
            SoftAssert soft_assert = new SoftAssert();
            WebDriverWait wait = new WebDriverWait(driver, 5);
            Thread.sleep(1000);
            logHoursbtn.sendKeys("");
            logHoursbtn.click();
            wait.until(ExpectedConditions.visibilityOf(logHourPopUp));
            if (s.equalsIgnoreCase("1")) {
                LOGGER.info("volunteering_type setting for Record Team is 1");
                teamWorkHours(soft_assert);
                teamPersonalHours(soft_assert);
            } else if (s.equalsIgnoreCase("2")) {
                LOGGER.info("volunteering_type setting for Record Team is 2");
                teamSkillHours(soft_assert);
                teamNonSkillHours(soft_assert);
                teamPersonalHours(soft_assert);
            } else if (s.equalsIgnoreCase("3")) {
                LOGGER.info("volunteering_type setting for Record Team is 3");
                accountFinanceHour(soft_assert);
                teamNonSkillHours(soft_assert);
                teamPersonalHours(soft_assert);
            } else {
                LOGGER.info("Volunteering_type global setting is invalid " + s);
            }
            Thread.sleep(1000);
            addHourTally.sendKeys("");
            addHourTally.click();
            wait.until(ExpectedConditions.invisibilityOf(logHourPopUp));
        } catch (Exception e) {
            LOGGER.error("Error On Feedback page while set Feedback for Team ", e);
            this.takeScreenshot("setTeamFeedback");
        }
    }

    private void accountFinanceHour(SoftAssert soft_assert) {
        try {
            accountFinanceHourInput.clear();
            accountFinanceHourInput.sendKeys("1");
            LOGGER.info("On Feedback page set Account and Finance Hours");
            soft_assert.assertEquals(accountFinanceHourInput.isDisplayed(), true);
            accountFinanceMinInput.clear();
            accountFinanceMinInput.sendKeys("10");
            LOGGER.info("On Feedback page set Account and Finance Min");
            soft_assert.assertEquals(accountFinanceMinInput.isDisplayed(), true);
        } catch (Exception e) {
            LOGGER.error("Error On Feedback page set Account and Finance Hours/Min ", e);
        }
    }

    private void teamNonSkillHours(SoftAssert soft_assert) {
        try {
            nonSkillHourInput.clear();
            nonSkillHourInput.sendKeys("2");
            LOGGER.info("On Feedback page set Non-Skill Hours");
            soft_assert.assertEquals(nonSkillHourInput.isDisplayed(), true);
            nonSkillMinInput.clear();
            nonSkillMinInput.sendKeys("15");
            LOGGER.info("On Feedback page set Non-Skill Min");
            soft_assert.assertEquals(nonSkillMinInput.isDisplayed(), true);
        } catch (Exception e) {
            LOGGER.error("Error On Feedback page set Non-Skill Hours/Min ", e);
        }
    }

    private void teamSkillHours(SoftAssert soft_assert) {
        try {
            skillHourInput.clear();
            skillHourInput.sendKeys("1");
            LOGGER.info("On Feedback page set Skill Hours");
            soft_assert.assertEquals(skillHourInput.isDisplayed(), true);
            skillMinInput.clear();
            skillMinInput.sendKeys("15");
            LOGGER.info("On Feedback page set Skill Min");
            soft_assert.assertEquals(skillMinInput.isDisplayed(), true);
        } catch (Exception e) {
            this.takeScreenshot("teamSkillHours");
            LOGGER.error("Error On Feedback page set Skill Hours/Min ", e);
        }
    }

    private void teamPersonalHours(SoftAssert soft_assert) {
        try {
            personalHourInput.clear();
            personalHourInput.sendKeys("2");
            LOGGER.info("On Feedback page set Personal Hours");
            soft_assert.assertEquals(personalHourInput.isDisplayed(), true);
            personalMinInput.clear();
            personalMinInput.sendKeys("10");
            LOGGER.info("On Feedback page set Personal Min");
            soft_assert.assertEquals(personalMinInput.isDisplayed(), true);
        } catch (Exception e) {
            this.takeScreenshot("teamPersonalHours");
            LOGGER.error("Error On Feedback page set Personal Hours/Min ", e);
        }
    }

    private void teamWorkHours(SoftAssert soft_assert) {
        try {
            workHourInput.clear();
            workHourInput.sendKeys("1");
            LOGGER.info("On Feedback page set Work Hours");
            soft_assert.assertEquals(workHourInput.isDisplayed(), true);
            workMinInput.clear();
            workMinInput.sendKeys("10");
            LOGGER.info("On Feedback page set Work Min");
            soft_assert.assertEquals(workMinInput.isDisplayed(), true);
        } catch (Exception e) {
            this.takeScreenshot("teamWorkHours");
            LOGGER.error("Error On Feedback page set Work Hours/Min error ", e);
        }
    }

    @FindBy(xpath = "//input[contains(@class, 'btn_submit')]")
    WebElement continuebtn3rdpage;

    public void clickRecordContinue3Page() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(continuebtn3rdpage));
        continuebtn3rdpage.sendKeys("");
        continuebtn3rdpage.click();
        LOGGER.info("Clicking Continue Button");
        Thread.sleep(1000);
        this.clickOnEstimatedHrsPopUp();
    }

    @FindBy(xpath = "input#btnConfirm")
    WebElement confirmButtn;

    @Override
    @Step("clicking on confirmation button")
    public void clickOnConfirm() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, 5);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='btnConfirm']")));
        Thread.sleep(1000);
        confirmButtn.sendKeys("");
        confirmButtn.click();
        LOGGER.info("clicking on confirmation button");
        this.checkForClashPopUp();
    }

    @Override
    @Step("Select actual start date")
    public void selectActualStartDate(String date) throws ParseException, InterruptedException //
    {
        LOGGER.info("Inside Select Actual start date method");
        LOGGER.info(date);
        try {
            WebElement cal = driver.findElement(By.cssSelector("#actual_start_dts"));
            WebDriverWait wait = new WebDriverWait(driver, 5);
            wait.until(ExpectedConditions.elementToBeClickable(cal));
            cal.click();
            selectCalDate(date);
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("selectActualStartDate");
        }
    }

    @Step("Select Actual end date")
    public void selectActualEndDates(String date) {
        try {
            WebElement cal = driver.findElement(By.cssSelector("#actual_end_dts"));
            WebDriverWait wait = new WebDriverWait(driver, 5);
            LOGGER.info("Date in calendar is " + date);
            wait.until(ExpectedConditions.elementToBeClickable(cal));
            cal.click();
            wait.until(ExpectedConditions.elementToBeClickable(
                    driver.findElement(By.xpath("//div[contains(@class,'datepicker-days')]//tfoot/tr[2]/th"))));
            driver.findElement(By.xpath("//div[contains(@class,'datepicker-days')]//tfoot/tr[2]/th")).click();
            cal.click();
            selectCalDate(date);
        } catch (Exception e) {

        }
    }

    @Step("Clicking on opportunity")
    public boolean openRecord(String opportunityName) throws InterruptedException {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 5);
        LOGGER.info(opportunityName);
        if (driver.findElements(By.linkText(opportunityName)).size() > 0) {
            LOGGER.info("Opening record");
            WebElement record = driver.findElement(By.linkText(opportunityName));
            wait.until(ExpectedConditions.elementToBeClickable(record));
            soft_assert.assertTrue(record.isDisplayed());
            Thread.sleep(1000);
            record.sendKeys("");
            record.click();
            LOGGER.info("Clicked on vol-app-id");
            soft_assert.assertAll();
            return true;
        } else {
            LOGGER.info("Opening record 2");
            WebElement record = driver.findElement(By.partialLinkText(opportunityName));
            wait.until(ExpectedConditions.elementToBeClickable(record));
            soft_assert.assertTrue(record.isDisplayed());
            Thread.sleep(1000);
            record.sendKeys("");

            record.click();
            LOGGER.info("Clicked on vol-app-id");
            soft_assert.assertAll();
            return true;
        }
    }

    @FindBy(xpath = "//div[1]/*/*/a[@title='Next']")
    WebElement nextbutton;

    @Override
    @Step("Searching opportunity with pagination support")
    public void openSeachOppWithPagination(String opportunityName) {
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info(opportunityName);
        boolean flag = textExistsOnPage(opportunityName);
        LOGGER.info(flag);
        if (flag == false && isElementVisible(By.xpath("//div[1]/*/*/a[@title='Next']"))) {
            do {
                soft_assert.assertTrue(nextbutton.isDisplayed());
                nextbutton.click();
                flag = textExistsOnPage(opportunityName);
            } while (flag == false);
            openSeachOppWithPagination(opportunityName);
        } else {
            LOGGER.info("Opportunity on same page");
            openSeachOppWithPagination(opportunityName);
            LOGGER.info("Found");
        }
    }

    /**
     * This Method is for validating formfield of Chariy Name on RecordPage
     *
     * @author Rajesh Patil
     * @param string
     * @return
     */
    @Step("Validate Charity Name Field")
    public void validateRecordPageCharityName(String string) {
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("charity_name", "USER_VOL_RECORD")) {
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='charity_name']"));
            soft_assert.assertEquals(error.equalsIgnoreCase(string), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Actual start date Field")
    public void validateRecordPageActualDate(String string) {
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("actual_start_dts", "USER_VOL_RECORD")) {
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='actual_start_dts']"));
            soft_assert.assertEquals(error.equalsIgnoreCase(string), true);
            soft_assert.assertAll();
        }

    }

    @Step("Validate Opportunity Title Field")
    public void validateRecordPageOppTitle(String string) {
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("title", "USER_VOL_RECORD")) {
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='title']"));
            soft_assert.assertEquals(error.equalsIgnoreCase(string), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Coding Theme Field")
    public void validateRecordPageCodingTheme(String string) throws IOException {
        String s = GlobalSettings.getInstance().getSetting("coding_fields_vol");
        SoftAssert soft_assert = new SoftAssert();
        if (s.contains("CODING_1")) {
            if (isFieldMandatory("actual_start_dts", "USER_VOL_RECORD")) {
                String error = this.getFieldErrorMessage(By.xpath("//*[@id='coding_1_chzn']"));
                soft_assert.assertEquals(error.equalsIgnoreCase(string), true);
                soft_assert.assertAll();
            }
        }
    }

    @Step("Validate Coding Programm Field")
    public void validateRecordPageCodingProgramme(String string) throws IOException {
        String s = GlobalSettings.getInstance().getSetting("coding_fields_vol");
        SoftAssert soft_assert = new SoftAssert();
        if (s.contains("CODING_2")) {
            if (isFieldMandatory("actual_start_dts", "USER_VOL_RECORD")) {
                String error = this.getFieldErrorMessage(By.xpath("//*[@id='coding_2_chzn']"));
                soft_assert.assertEquals(error.equalsIgnoreCase(string), true);
                soft_assert.assertAll();
            }
        }
    }

    @Step("Validate Opportunity Location")
    public void validateRecordPageOppLocation(String string) {
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("actual_start_dts", "USER_VOL_RECORD")) {
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='physical_or_virtual']"));
            soft_assert.assertEquals(error.equalsIgnoreCase(string), true);
            soft_assert.assertAll();
        }
    }

    @FindBy(xpath = "//*[@name='file']")
    WebElement uploadDoc;

    @FindBy(xpath = "//*[@id=starts-with(text(),'noty_']/div/span")
    WebElement message;

    @Step("Upload Document")
    public void uploadDoc(String path_of_doc) {
        SoftAssert soft_assert = new SoftAssert();
        try {
            Boolean flag = false;
            LOGGER.info("Document to upload is " + path_of_doc);
            uploadDoc.sendKeys(path_of_doc);
            Thread.sleep(1000);
            flag = path_of_doc.toLowerCase()
                    .contains(driver.findElement(By.xpath("//*[starts-with(@id, 'documetLabel')]")).getText());
            LOGGER.info("Document uploaded is" + flag);
            soft_assert.assertTrue(flag, "File Uploaded Succesfully");
            soft_assert.assertAll();
        } catch (

        Exception e) {
            this.takeScreenshot("uploadDoc");
            LOGGER.error("Document uploaded is fail due to :" + e);
        }
    }

    @FindBy(xpath = "//textarea[@id='application_objectives']")
    WebElement applicationObjective;

    @Step("Enter Application objective")
    public void enterApplicationObjective(String objective) {
        LOGGER.info("Enter objective" + objective);
        if (isFieldMandatory("application_objectives", "USER_VOL_RECORD")) {
            applicationObjective.sendKeys(objective);
        } else {
            LOGGER.info("Application objective formfield is inactive");
        }
    }

    @FindBy(css = "div.form-submit >input[value='Continue >'][type='button']")
    WebElement recordCnt;

    @Step("Click On Record Continue Button")
    public void recordContinuebtn() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(recordCnt));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                recordCnt.click();
            } else {
                recordCnt.click();
            }
            Thread.sleep(1000);
            this.clickOnEstimatedHrsPopUp();
            this.checkForClashPopUp();
        } catch (Exception e) {
            this.takeScreenshot("recordContinuebtn");
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @FindBy(xpath = "//*[@id='story_title']")
    WebElement storyTitle;

    @FindBy(xpath = "//*[@id='story_summary']")
    WebElement storySummery;

    @FindBy(xpath = "//*[@id='story_desc']")
    WebElement storyDesc;

    @FindBy(xpath = "//*[contains(@class,'dz-message')]")
    WebElement photowall;

    @Step("Enter Story Title")
    private void enterStoryTitle(String stTitle) {
        if (isElementExists(By.xpath("//*[@id='story_title']"))) {
            storyTitle.clear();
            storyTitle.sendKeys(stTitle);
        }
    }

    @Step("Enter Story Description")
    private void enterStoryDesc(String stDesc) {
        LOGGER.info("Story Description " + storyDesc);
        if (isElementExists(By.xpath("//*[@id='story_desc']"))) {
            storyDesc.clear();
            storyDesc.sendKeys(stDesc);
        }
    }

    @Step("Enter Story Summary")
    private void enterStorySummery(String stSummery) {
        LOGGER.info(stSummery);
        if (isElementExists(By.xpath("//*[@id='story_summary']"))) {
            storySummery.clear();
            storySummery.sendKeys(stSummery);
        }
    }

    @Step("Enter Story Title for feedback")
    private void enterStoryTitleForFeedBack(String stTitle) {
        LOGGER.info("Story Title " + stTitle);
        enterStoryTitle(stTitle);
    }

    @Step("Enter Story Summery for feedback")
    private void enterStorySummeryForFeedBack(String stSummery) {
        enterStorySummery(stSummery);
    }

    @Step("Enter Story Description for feedback")
    private void enterStoryDescForFeedBack(String stDesc) {
        LOGGER.info("Story Description " + stDesc);
        enterStoryDesc(stDesc);
    }

    @Step("Enter Story Title On Record Page")
    private void enterStoryTitleOnRecordPage(String stTitle) {
        LOGGER.info("Story Title " + stTitle);
        String title = FormFieldSettings.getInstance().getSetting("story_title", "USER_VOL_RECORD");
        LOGGER.info("Story Title setting is " + title);
        if (title.equalsIgnoreCase("A")) {
            enterStoryTitle(stTitle);
        } else {
            LOGGER.info("FormField For the Story title is inactive");
        }
    }

    @Step("Enter Story Summery On Record Page")
    private void enterStorySummeryOnRecordPage(String stSummery) {
        String Summery = FormFieldSettings.getInstance().getSetting("story_summary", "USER_VOL_RECORD");
        LOGGER.info("Story Summery Setting is " + Summery);
        LOGGER.info(stSummery);
        if (Summery.equalsIgnoreCase("A")) {
            enterStorySummery(stSummery);
        } else {
            LOGGER.info("FormField For the Story Summery is inactive");
        }
    }

    @Step("Enter Story Description On Record Page")
    private void enterStoryDescOnRecordPage(String stDesc) {
        LOGGER.info("Story Description " + stDesc);
        String desc = FormFieldSettings.getInstance().getSetting("story_desc", "USER_VOL_RECORD");
        LOGGER.info("Story Description setting is " + desc);
        if (desc.equalsIgnoreCase("A")) {
            enterStoryDesc(stDesc);
        } else {
            LOGGER.info("FormField For the Story Description is inactive");
        }

    }

    /*
     * This Function is used to add story wall functionality in user side record
     * feedback page
     */
    @Step("Story Wall functionality For Application Feedback Page")
    public void storyWallOnRecordFeedBackPage(String stTitle, String stSummery, String stDesc) {
        LOGGER.info("Story Title " + stTitle);
        this.enterStoryTitleForFeedBack(stTitle);
        LOGGER.info(stSummery);
        this.enterStorySummeryForFeedBack(stSummery);
        LOGGER.info("Story Description " + stDesc);
        this.enterStoryDescForFeedBack(stDesc);
    }

    /*
     * This Function is used to add story wall functionality in user side record
     * page
     */
    @Step("Story Wall functionality For Record Page")
    public void storyWallOnRecordPage(String stTitle, String stSummery, String stDesc) {
        LOGGER.info("Story Title " + stTitle);
        this.enterStoryTitleOnRecordPage(stTitle);
        LOGGER.info(stSummery);
        this.enterStorySummeryOnRecordPage(stSummery);
        LOGGER.info("Story Description " + stDesc);
        this.enterStoryDescOnRecordPage(stDesc);
    }

    @FindBy(xpath = "*//*[contains(@class,'dz-message')]")
    WebElement photoUploadBtn;

    private void uploadPhoto(String filePath) throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.visibilityOf(photoUploadBtn));
        Assert.assertTrue(photoUploadBtn.isDisplayed());
        String winHandleBefore = driver.getWindowHandle();
        wait.until(ExpectedConditions.elementToBeClickable(photoUploadBtn));
        photoUploadBtn.click();
        // Switch to new window opened
        for (String winHandle : driver.getWindowHandles()) {
            driver.switchTo().window(winHandle);
        }
        StringSelection ss = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
        // imitate mouse events like ENTER, CTRL+C, CTRL+V
        Robot robot = new Robot();
        robot.delay(250);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.delay(50);
        robot.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(2000);
        // Switch back to original browser (first window)
        driver.switchTo().window(winHandleBefore);
    }

    public void photoWallForRecordPage(String filePath) {
        String setting = FormFieldSettings.getInstance().getSetting("upload_vol_img", "USER_VOL_RECORD");
        LOGGER.info(setting);
        if (setting.equalsIgnoreCase("A")) {
            try {
                this.uploadPhoto(filePath);
            } catch (Exception e) {
                LOGGER.error("Exception is" + e.getMessage());
                this.takeScreenshot("photoWallForRecordPage()");
            }
        }
    }

    public void photoWallForfeedBackPage(String filePath) {
        String setting = FormFieldSettings.getInstance().getSetting("upload_vol_img", "USER_VOL_APP_FEEDBACK");
        LOGGER.info(setting);
        if (setting.equalsIgnoreCase("A")) {
            try {
                this.uploadPhoto(filePath);
            } catch (Exception e) {
                LOGGER.error("Exception is" + e.getMessage());
                this.takeScreenshot("photoWallForfeedBackPage()");
            }
        }
    }

    @Step("Enter Line Manager Email Address")
    public void enterLineManagerDetails(String email) {
        String setting = FormFieldSettings.getInstance().getSetting("line_manager_email", "USER_VOL_RECORD");
        LOGGER.info("setting" + setting);
        LOGGER.info("Email Id" + email);
        if (setting.equalsIgnoreCase("A")) {
            this.updateLineManagerEmail(email);
        }
    }

    @FindBy(xpath = "//*[@for='line_manager_email']/following-sibling::div[3]")
    WebElement errortext;

    @Step("Validate Line Manager Email  Field")
    public void validateRecordPageLineManagerEmail(String email, String errorMessage) {
        LOGGER.info("line manager Email" + email);
        LOGGER.info("Error Message on Page" + errorMessage);
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("line_manager_email", "USER_VOL_RECORD")) {
            this.updateLineManagerEmail(email);
            String error = errortext.getText();
            soft_assert.assertEquals(error.equalsIgnoreCase(errorMessage), true);
            soft_assert.assertAll();
        }
    }

    @FindBy(css = ".btn.btn-primary")
    WebElement recLogContinueBtn;

    public void clickRecLogHoursContinue() {
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", recLogContinueBtn);
        try {
            this.checkForClashPopUp();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickRecLogHoursContinue");
            e.printStackTrace();
        }
    }

    @FindBy(css = "div.form-submit>input[value='Continue >'][type='button']")
    WebElement recContinueBtn;

    @Step("Click on Continue Button")
    public void clickRecContinue() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(recContinueBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            System.out.println("Inside IE method");
            recContinueBtn.sendKeys("");
            recContinueBtn.click();
        } else {
            recContinueBtn.click();
        }
        try {
            this.checkForClashPopUp();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickRecContinue");
        }
    }

}
