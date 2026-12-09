package com.givingforce.automation.pages.vol;

import java.io.IOException;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.FormFieldSettings;
import com.givingforce.automation.util.GlobalSettings;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

public class AddOwnOpportunity extends BasePage {

    Logger LOGGER = Logger.getLogger(AddOwnOpportunity.class);

    public AddOwnOpportunity(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    SoftAssert soft_assert = new SoftAssert();

    @FindBy(xpath = "//input[@id='charity_name']")
    WebElement title;

    @FindBy(id = "description")
    WebElement description;

    @FindBy(css = "input.default")
    WebElement theme;

    @FindBy(id = "btnAddTeamMember")
    WebElement addTeamButton;

    @FindBy(css = "input#memberType")
    WebElement addTeamPopup;

    @FindBy(id = "memberType")
    WebElement colleague;

    @FindBy(css = "input#colleagueName")
    WebElement colleageTxt;

    @FindBy(xpath = "//body/ul/li")
    WebElement list;

    @FindBy(id = "inviteButton")
    WebElement inviteButton;

    @FindBy(css = ".btn.btn-success.colleagueItem")
    WebElement addColleagueToTeam;

    @FindBy(css = "button.btn.btn-default")
    WebElement closeTeamMemberPopup;

    @Step("Add Team Member teamMember")
    public void clickOnAddTeamMember(String teamMember) throws Exception {
        try {
            SoftAssert soft_assert = new SoftAssert();
            WebDriverWait wait = new WebDriverWait(driver, 2000);
            wait.until(ExpectedConditions.elementToBeClickable(addTeamButton));
            soft_assert.assertTrue(addTeamButton.isDisplayed());
            wait.until(ExpectedConditions.elementToBeClickable(addTeamButton));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                addTeamButton.sendKeys("");
                addTeamButton.click();
            } else {
                addTeamButton.click();
            }
            wait.until(ExpectedConditions.elementToBeClickable(colleageTxt));
            colleageTxt.click();
            colleageTxt.sendKeys(teamMember);
            Thread.sleep(1000);
            driver.findElement(By.xpath("//a[contains(.,'" + teamMember + "')]")).click();
            Thread.sleep(1000);
            if (true) {
                if (isElementExists(By.cssSelector("button#inviteButton"))) {
                    wait.until(ExpectedConditions.elementToBeClickable(inviteButton));
                    if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                        inviteButton.sendKeys("");
                        inviteButton.click();
                    } else {
                        inviteButton.click();
                    }
                } else {
                    wait.until(ExpectedConditions.elementToBeClickable(addColleagueToTeam));
                    if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                        addColleagueToTeam.sendKeys("");
                        addColleagueToTeam.click();
                    } else {
                        addColleagueToTeam.click();
                    }
                }
                LOGGER.info("Clicked on add colleague button");
                wait.until(ExpectedConditions.elementToBeClickable(closeTeamMemberPopup));
                if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                    closeTeamMemberPopup.sendKeys("");
                    closeTeamMemberPopup.click();
                } else {
                    closeTeamMemberPopup.click();
                }
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            LOGGER.error("Not able to add Team Member " + teamMember, e);
            this.takeScreenshot("clickRecordAddTeamMember");
        }
    }

    @Step("Select Additional Terms & Condiations")
    public void selectAdditionalTermsCondition() {
        LOGGER.info("Inside selectAdditionalTermsCondition");
        try {
            String chk1 = FormFieldSettings.getInstance().getSetting("preferences", "USER_VOL_OPP_ADD_OWN");
            LOGGER.info(" Inside selectAdditionalTermsCondition :" + chk1);
            List<WebElement> prefrence_List = driver
                    .findElements(By.xpath("//input[@name='preferences[]' and @type='checkbox']"));
            if (chk1.equalsIgnoreCase("A")) {
                for (WebElement webElement : prefrence_List) {
                    if (!webElement.isSelected()) {
                        webElement.click();
                    }
                }
                if (isElementExists(By.xpath("//label[@class='radio-inline']/input[@type='radio']"))) {
                    driver.findElement(By.xpath("//label[@class='radio-inline']/input[@type='radio']")).click();
                }

            }
        } catch (Exception e) {
            this.takeScreenshot("selectAdditionalTermsCondition");
            LOGGER.error("selectAdditionalTermsCondition Exception" + e);

        }
    }

    @Step("Entering Description")
    public void selectVolSharedDescription(String Description) {
        LOGGER.info("Inside selectVolSharedDescription");
        try {
            String description_stat = FormFieldSettings.getInstance().getSetting("description", "USER_VOL_OPP_ADD_OWN");
            LOGGER.info("selectVolSharedDescription  :" + description_stat);
            if (description_stat.equalsIgnoreCase("A")) {
                LOGGER.info("description_stat  :" + description_stat);
                this.describeOpportunity(Description);
            } else {
                LOGGER.info("Inside else part of Description");
            }
        } catch (Exception e) {
            this.takeScreenshot("selectVolSharedDescription");
            LOGGER.error("selectVolSharedDescription Exception  :" + e.getMessage());
        }
    }

    @FindBy(css = "input#searchOpp")
    WebElement searchTxt;
    @FindBy(css = "input[name='Go']")
    WebElement clickOnGotoBtn;

    public boolean openRecord(String opportunityName) {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        if (isElementExists(By.cssSelector("input#searchOpp"))) {
            searchTxt.sendKeys(opportunityName);
        }
        if (isElementExists(By.cssSelector("input[name='Go']"))) {
            wait.until(ExpectedConditions.elementToBeClickable(clickOnGotoBtn));
            clickOnGotoBtn.click();
        }
        if (driver.findElements(By.linkText(opportunityName)).size() > 0) {
            LOGGER.info("Opening record 1");
            WebElement record = driver.findElement(By.xpath("//*[contains(text(),'" + opportunityName + "')]"));
            wait.until(ExpectedConditions.elementToBeClickable(record));
            soft_assert.assertTrue(record.isDisplayed());
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                record.sendKeys("");
                record.click();
            } else {
                record.click();
            }
            LOGGER.info("Clicked on vol-app-id");
            soft_assert.assertAll();
            return true;
        } else {
            LOGGER.info("Opening record 2");
            WebElement record = driver.findElement(By.xpath("//*[contains(text(),'" + opportunityName + "')]"));
            wait.until(ExpectedConditions.elementToBeClickable(record));
            soft_assert.assertTrue(record.isDisplayed());
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                record.sendKeys("");
                record.click();
            } else {
                record.click();
            }
            LOGGER.info("Clicked on vol-app-id");
            soft_assert.assertAll();
            return true;
        }
    }

    // This function works only on 'search opp' and 'your favourites' pages
    // (where virtual volunteering tab visible)

    public void openYourOppWithPagination(String opportunityName) {
        boolean flag = textExistsOnPage(opportunityName);
        if (flag == false && isElementVisible(By.xpath("//div[1]/*/*/a[@title='Next']"))) {
            do {
                nextbutton.click();
                flag = textExistsOnPage(opportunityName);
            } while (flag == false);
            openRecord(opportunityName);
            LOGGER.info("Found");
        } else {
            openRecord(opportunityName);
            LOGGER.info("Found");
        }
    }

    @Step("Select Terms & Condiations")
    public void selectTermsCondition() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Inside selectTermsCondition");
        try {
            String terms = FormFieldSettings.getInstance().getSetting("terms_conditions", "USER_VOL_OPP_ADD_OWN");
            LOGGER.info("Terms_conditions  :" + terms);

            if (terms.equalsIgnoreCase("A")) {
                LOGGER.info(" if terms :" + terms);
                List<WebElement> chkboxs = driver
                        .findElements(By.xpath("//input[@type='checkbox' and @name='terms_conditions[]']"));
                for (WebElement chk : chkboxs) {
                    if (!chk.isSelected()) {
                        wait.until(ExpectedConditions.elementToBeClickable(chk));
                        chk.click();
                    }
                }
            }
        } catch (Exception e) {
            this.takeScreenshot("selectTermsCondition");
            LOGGER.error(" terms_conditions Exception" + e.getMessage());
        }

    }

    @FindBy(xpath = ".//input[@id='estimated_hours' or @id='estimated_work_hours' or @id='work_hours']")
    WebElement eHours;

    @FindBy(xpath = "//input[@id='estimatedMin' or @id='estimatedWorkMin' or @id='workMin']")
    WebElement eMins;

    @Step("Entering estimatedHours")
    public void estimatedHourr(String estHours, String estMins) throws InterruptedException {
        LOGGER.info("Inside estimatedHourr");
        eHours.clear();
        eHours.sendKeys(estHours);
        eMins.clear();
        eMins.sendKeys(estMins);
    }

    @FindBy(xpath = "//*[@id='virtual']/div[1]/div/div[1]/div[1]//*[@id='virtualActions']")
    WebElement adminClickChooseOption;

    @FindBy(xpath = ".//option[contains(@value, 'cancel')]")
    WebElement adminClickCancelOption;

    @FindBy(xpath = "//*[@id='virtual']/div[1]/div/div[1]//*[@id='virtualActionsGo']")
    WebElement adminActionGoBtn;

    @FindBy(xpath = ".//input[@id='subject']")
    WebElement cancelSubject;

    @FindBy(xpath = ".//textarea[contains(@id, 'body') or contains(@id, 'Body')]")
    WebElement cancelMessage;

    @FindBy(xpath = "//div[1]/*/*/a[@title='Next']")
    WebElement nextbutton;

    @Override
    @Step("This function works only on 'search opp' and 'your favourites' pages")
    public void openSeachOppWithPagination(String opportunityName) {
        LOGGER.info("Title  :" + opportunityName);
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        if (isElementExists(By.cssSelector("input#searchOpp"))) {
            searchTxt.sendKeys(opportunityName);
        }
        if (isElementExists(By.cssSelector("input[name='Go']"))) {
            wait.until(ExpectedConditions.elementToBeClickable(clickOnGotoBtn));
            clickOnGotoBtn.click();
        }
        WebElement record = driver.findElement(By.xpath("//*[contains(text(),'" + opportunityName + "')]"));
        wait.until(ExpectedConditions.elementToBeClickable(record));
        soft_assert.assertTrue(record.isDisplayed());
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            record.sendKeys("");
            record.click();
        } else {
            record.click();
        }
        LOGGER.info("Clicked on vol-app-id");
        soft_assert.assertAll();
    }

    @Step("Add Team Member teamMember")
    public void clickAddTeamMemberResIND(String teamMember, String Emergency_Contact_Name_text,
            String Emergency_Contact_Number_text, String Emergency_Contact_Relationship_text) throws Exception {
        if (isElementPresent(By.id("btnAddTeamMember"))) {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(addTeamButton));
            soft_assert.assertTrue(addTeamButton.isDisplayed());
            Thread.sleep(1000);
            addTeamButton.sendKeys("");
            addTeamButton.click();
            Thread.sleep(1000);
            colleageTxt.click();
            colleageTxt.sendKeys(teamMember);
            Thread.sleep(1000);
            LOGGER.info("about to clicked1");
            WebElement teamMemberBtn = driver.findElement(By.xpath("//a[contains(.,'" + teamMember + "')]"));
            Thread.sleep(1000);
            teamMemberBtn.click();
            Thread.sleep(1000);
            LOGGER.info("about to clicked2");
            try {
                this.enterMarchandise("L", "XL");
                String volEmergencyContactSetting = GlobalSettings.getInstance()
                        .getSetting("vol_emergency_contact_support_enabled");
                if (volEmergencyContactSetting.equalsIgnoreCase("Y")) {
                    this.enterECIDetail(Emergency_Contact_Name_text, Emergency_Contact_Number_text,
                            Emergency_Contact_Relationship_text);
                }
                String Invite_btn = GlobalSettings.getInstance().getSetting("vol_apply_add_team_member_types");
                LOGGER.info("Invite_btn Global setting    :" + Invite_btn);
                if (Invite_btn.contains(",")) {
                    LOGGER.info("It contains 2 values ");
                    String[] invite_split = Invite_btn.split(",");
                    LOGGER.info(invite_split[0] + " " + invite_split[1]);
                    acceptWithdrawBtnDisp(invite_split);
                }
                boolean inviteButtonstatus = inviteButton.isDisplayed();
                LOGGER.info("inviteButtonstatus  :" + inviteButtonstatus);
                if (inviteButtonstatus) {

                    LOGGER.info("Inside  inviteButtonstatus if condition  " + inviteButtonstatus);
                    inviteButton.click();
                    LOGGER.info("clicked invite on invite button");
                }
            } catch (ElementNotVisibleException e) {
                this.takeScreenshot("Add Team Member exception 1");
                LOGGER.error("Add Team Member exception  :" + e.getMessage());
            } catch (Exception e) {
                this.takeScreenshot("Add Team Member exception 2" + e.getMessage());
                LOGGER.error("Add Team Member exception  " + e.getMessage());
            } finally {
                LOGGER.error("Inside finally Block  :");
                wait.until(ExpectedConditions.elementToBeClickable(closeTeamMemberPopup));
                Thread.sleep(1000);
                closeTeamMemberPopup.sendKeys("");
                closeTeamMemberPopup.click();
                Thread.sleep(1000);
                wait.until(ExpectedConditions.invisibilityOf(closeTeamMemberPopup));
                soft_assert.assertAll();
            }
        }
    }

    @Step("accept or withdraw button displayed")
    public void acceptWithdrawBtnDisp(String invite_split[]) {
        LOGGER.info("acceptWithdrawBtnDisp");
        if (invite_split[0].contains("approved") || invite_split[1].contains("invite")) {
            boolean inviteBtnExsist = isElementExists(By.id("inviteButton"));
            LOGGER.info(" inviteBtnExsist :" + inviteBtnExsist);
            if (inviteBtnExsist) {
                LOGGER.info("Invite button is available  " + inviteBtnExsist);
                inviteButton.click();
            } else {
                LOGGER.info("inside else");
                addColleagueToTeam.click();
            }

        }

    }

    @FindBy(xpath = ".//input[@name='deregister' or @class='btn btn-danger']")
    WebElement withdraw_btn;

    @FindBy(xpath = ".//a[@class ='btn btn-primary' ]")
    WebElement accept_btn;

    @FindBy(xpath = "//input[@name='accept_invite' and @class='btn btn-primary']")
    WebElement accept_btn2;

    @FindBy(xpath = "//input[@name='decline_invite' and @class='btn btn-danger']")
    WebElement decline_invite;

    @Step("This method check invitation accept or withdraw")
    public void accept_invitation(String verifyOpp_Title, String Invitation, String Emergency_Contact_Name,
            String Emergency_Contact_Number, String Emergency_Contact_Relationship_text) throws Exception {
        LOGGER.info("Inside accept_invitation");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        try {
            if (Invitation.equalsIgnoreCase("accept") && accept_btn.isDisplayed()) {
                LOGGER.info("inside  accept_btn button displayed :" + Invitation);
                wait.until(ExpectedConditions.elementToBeClickable(accept_btn));
                if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                    accept_btn.sendKeys("");
                    accept_btn.click();
                } else {
                    accept_btn.click();
                }
                this.checkForClashPopUp();
                enterECIDetailForResInd(Emergency_Contact_Name, Emergency_Contact_Number,
                        Emergency_Contact_Relationship_text);
                wait.until(ExpectedConditions.elementToBeClickable(accept_btn2));
                if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                    accept_btn2.sendKeys("");
                    accept_btn2.click();
                } else {
                    accept_btn2.click();
                }
                this.checkForClashPopUp();
            } else if (Invitation.equalsIgnoreCase("withdraw") && withdraw_btn.isDisplayed()) {
                LOGGER.info("Inside withdraw_invitation  :" + Invitation);
                wait.until(ExpectedConditions.elementToBeClickable(withdraw_btn));
                if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                    withdraw_btn.sendKeys("");
                    withdraw_btn.click();
                } else {
                    withdraw_btn.click();
                }
                boolean btn = isElementExists(By.xpath(" .//input[@name='deregister' or @class='btn btn-danger']"));
                if (btn == false) {
                    LOGGER.info("withdraw button is dis-appear :" + btn);
                } else {
                    LOGGER.info("withdraw still visible");
                }
            } else if (Invitation.equalsIgnoreCase("Decline") && withdraw_btn.isDisplayed()) {
                LOGGER.info("Inside Decline");
                wait.until(ExpectedConditions.elementToBeClickable(accept_btn));
                if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                    accept_btn.sendKeys("");
                    accept_btn.click();
                } else {
                    accept_btn.click();
                }
                wait.until(ExpectedConditions.elementToBeClickable(decline_invite));
                if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                    decline_invite.sendKeys("");
                    decline_invite.click();
                } else {
                    decline_invite.click();
                }
                validateOppCreation();
            }
        } catch (Exception e) {
            takeScreenshot("accept_invitation");
            LOGGER.error("accept_invitation  : " + e.getMessage());
        }
    }

    @FindBy(css = "#emergency_contact_name")
    WebElement emergency_contact_name_text;

    @FindBy(css = "#emergency_contact_number")
    WebElement emergency_contact_number_text;

    @FindBy(css = "#emergency_contact_relationship")
    WebElement emergency_contact_relationship_text;

    @Step("Enter ECI Detail of the Team Member. ")
    public void enterECIDetailForResInd(String Emergency_Contact_Name_text, String Emergency_Contact_Number_text,
            String Emergency_Contact_Relationship_text) throws IOException {
        String ECI_Status = GlobalSettings.getInstance().getSetting("vol_emergency_contact_support_enabled");
        LOGGER.info("ECI DEATILS :  " + ECI_Status);
        try {
            if (ECI_Status.equalsIgnoreCase("Y")) {
                LOGGER.info("ECI_Status inside if :" + ECI_Status);
                emergency_contact_name_text.clear();
                emergency_contact_name_text.sendKeys(Emergency_Contact_Name_text);
                LOGGER.info("Entered ECI contact name");
                emergency_contact_number_text.clear();
                emergency_contact_number_text.sendKeys(Emergency_Contact_Number_text);
                LOGGER.info("Entered ECI contact number");
                emergency_contact_relationship_text.clear();
                emergency_contact_relationship_text.sendKeys(Emergency_Contact_Relationship_text);
                LOGGER.info("Entered ECI contact relationship text");
            } else {
                LOGGER.info("Not found ECI Details");
            }
            LOGGER.info("out of ECI Method");

        } catch (Exception e) {
            this.takeScreenshot("ECI Snapshot");
            LOGGER.error("enterECIDetail  : " + e.getMessage());
        }
    }

    @Step("Validate Charity Name")
    public void validateCharityName(String charityName) {
        LOGGER.info(charityName);
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//*[@id='charity_name']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(charityName), true);
        soft_assert.assertAll();
    }

    @Step("Validate Opportunity title")
    public void validateOppTitle(String oppTitle) {
        LOGGER.info(oppTitle);
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//*[@id='title']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(oppTitle), true);
        soft_assert.assertAll();
    }

    @Step("Validate Start Time")
    public void validateStartTime(String startTime) {
        LOGGER.info(startTime);
        if (isFieldMandatory("start_at", "USER_VOL_OPP_ADD_OWN")) {
            SoftAssert soft_assert = new SoftAssert();
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='start_time']"));
            soft_assert.assertEquals(error.equalsIgnoreCase(startTime), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate End Time")
    public void validateEndTime(String endTime) {
        LOGGER.info(endTime);
        if (isFieldMandatory("start_at", "USER_VOL_OPP_ADD_OWN")) {
            SoftAssert soft_assert = new SoftAssert();
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='end_time']"));
            soft_assert.assertEquals(error.equalsIgnoreCase(endTime), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Description")
    public void validateDesc(String desc) {
        LOGGER.info(desc);
        if (isFieldMandatory("description", "USER_VOL_OPP_ADD_OWN")) {
            SoftAssert soft_assert = new SoftAssert();
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='description']"));
            soft_assert.assertEquals(error.equalsIgnoreCase(desc), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Contact Name")
    public void validateContactName(String contactName) {
        LOGGER.info(contactName);
        if (isFieldMandatory("contact_name", "USER_VOL_OPP_ADD_OWN")) {
            SoftAssert soft_assert = new SoftAssert();
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='contact_name']"));
            soft_assert.assertEquals(error.equalsIgnoreCase(contactName), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Contact Telephone")
    public void validateContactTel(String contactTel) {
        LOGGER.info(contactTel);
        if (isFieldMandatory("contact_tel", "USER_VOL_OPP_ADD_OWN")) {
            SoftAssert soft_assert = new SoftAssert();
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='contact_tel']"));
            soft_assert.assertEquals(error.equalsIgnoreCase(contactTel), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Contact mail")
    public void validateContactMail(String contactmail) {
        LOGGER.info(contactmail);
        if (isFieldMandatory("contact_email", "USER_VOL_OPP_ADD_OWN")) {
            SoftAssert soft_assert = new SoftAssert();
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='contact_email']"));
            soft_assert.assertEquals(error.equalsIgnoreCase(contactmail), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Start Date")
    public void validateStartDate(String startDate) {
        LOGGER.info(startDate);
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("start_dts", "USER_VOL_OPP_ADD_OWN")) {
            String error = this.getFieldErrorMessage(By.xpath("//input[@id='start_dts']"));
            LOGGER.info("error message of start date" + error);
            soft_assert.assertEquals(error.equalsIgnoreCase(startDate), true);
            soft_assert.assertAll();
        }
    }

    @Step("entering estimate hours and personal eestimate hours")
    public void estimatedHour(String estHours, String estMins) throws InterruptedException {
        LOGGER.info("Inside estimatedHour");
        try {
            String s = GlobalSettings.getInstance().getSetting("is_estimated_hours_hidden");
            String estimated = FormFieldSettings.getInstance().getSetting("estimated_work_hours",
                    "USER_VOL_OPP_ADD_OWN");
            String estimated_personal_hrs = FormFieldSettings.getInstance().getSetting("estimated_personal_hours",
                    "USER_VOL_OPP_ADD_OWN");
            LOGGER.info("getActiveGlobalSetting :" + s);
            LOGGER.info("is_estimated_hours_hidden  :" + estimated);
            LOGGER.info("estimated_personal_hrs  :" + estimated_personal_hrs);
            if (s.equalsIgnoreCase("N")) {
                if (estimated.equalsIgnoreCase("A")) {
                    estimatedHourr(estHours, estMins);
                }
                if (estimated_personal_hrs.equalsIgnoreCase("A")) {
                    estimatedPersonalHours(estHours, estMins);
                }
            }
        } catch (Exception e) {
            takeScreenshot("estimatedHour");
            LOGGER.error("estimatedHour Exception" + e);
        }
    }

    @FindBy(xpath = ".//*[@id='start_time']")
    WebElement StartTime;

    @Step("Select Start Time & End Time")
    public void enterVolStartEndTime(String stime, String etime) {
        LOGGER.info("Inside enterVolStartEndTime ");
        try {
            String status_start_at = FormFieldSettings.getInstance().getSetting("start_at", "USER_VOL_OPP_ADD_OWN");
            if (status_start_at.equalsIgnoreCase("A")) {
                WebDriverWait wait = new WebDriverWait(driver, 5);
                wait.until(ExpectedConditions.elementToBeClickable(StartTime));
                this.enterStartEndTime(stime, etime);
            } else {
                LOGGER.info("Inside enterVolStartEndTime else part");
            }
        } catch (Exception e) {
            takeScreenshot("enterVolStartEndTime");
            LOGGER.error("enterVolStartEndTime :" + e.getMessage());
        }
    }

    @Step("Entering contact name,contact number and Email_ID")
    public void selectVolSharedContact(String name, String phone, String mail) {
        LOGGER.info("Inside selectVolSharedContact");
        try {
            String cname = FormFieldSettings.getInstance().getSetting("contact_name", "USER_VOL_OPP_ADD_OWN");
            LOGGER.info("cname formfield  :  " + cname);
            if (cname.equalsIgnoreCase("A")) {
                enterContactName(name);
            }
            String Cmail = FormFieldSettings.getInstance().getSetting("contact_email", "USER_VOL_OPP_ADD_OWN");
            LOGGER.info(" cmail formfield : " + Cmail);
            if (Cmail.equalsIgnoreCase("A")) {
                enterContactEmail(mail);
            }
            String cmob = FormFieldSettings.getInstance().getSetting("contact_tel", "USER_VOL_OPP_ADD_OWN");
            LOGGER.info(" cmob formfield  :  " + cmob);
            if (cmob.equalsIgnoreCase("A")) {
                enterContactPhone(phone);
            }
        } catch (Exception e) {
            takeScreenshot("selectVolSharedContact");
            LOGGER.error(" selectVolSharedContact" + e.getMessage());
        }
    }

    @FindBy(xpath = "//*[@name='continue' and @value='Continue >' and @type='button']")
    WebElement cntBtn;

    @FindBy(css = "#continue-button")
    WebElement contiuneOnClashPopup;

    @Override
    @Step("Click On Continue Button")
    public void clickOnContinueBtn() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.elementToBeClickable(cntBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            cntBtn.sendKeys("");
            cntBtn.click();
        } else {
            cntBtn.click();
        }
        Thread.sleep(1000);
        this.clickOnEstimatedHrsPopUp();
        Thread.sleep(1000);
        this.checkForClashPopUp();
    }

    @Step("Enter Line Manager Email Address")
    public void enterLineManagerDetails(String email) {
        String setting = FormFieldSettings.getInstance().getSetting("line_manager_email", "USER_VOL_OPP_ADD_OWN");
        LOGGER.info("setting" + setting);
        LOGGER.info("Email Id" + email);
        if (setting.equalsIgnoreCase("A")) {
            this.updateLineManagerEmail(email);
        }
    }

    @FindBy(xpath = "//*[@for='line_manager_email']/following-sibling::div[3]")
    WebElement errortext;

    @Step("Validate Line Manager Email  Field")
    public void validateReservPageLineManagerEmail(String email, String errorMessage) {
        LOGGER.info("line manager Email" + email);
        LOGGER.info("Error Message on Page" + errorMessage);
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("line_manager_email", "USER_VOL_OPP_ADD_OWN")) {
            this.updateLineManagerEmail(email);
            String error = errortext.getText();
            soft_assert.assertEquals(error.equalsIgnoreCase(errorMessage), true);
            soft_assert.assertAll();
        }
    }

    @FindBy(css = "input#btn_app_continue")
    WebElement continueBtn;

    @Step("Click On Next Button")
    public void clickOnNextBtn() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
        continueBtn.click();
        this.checkForClashPopUp();
    }

    @FindBy(css = "input.btn.btn-success[name='continue']")
    WebElement btn;
    @FindBy(css = "input.btn.btn-primary[name='continue']")
    WebElement btn2;

    @Step("Click On Continue Button")
    public void clickOnContinueButton() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        if (isElementExists(By.cssSelector("input.btn.btn-success[name='continue']"))) {
            wait.until(ExpectedConditions.elementToBeClickable(btn));
            btn.click();
        }
        if (isElementExists(By.cssSelector("input.btn.btn-primary[name='continue']"))
                && isElementVisible(By.cssSelector("input.btn.btn-primary[name='continue']"))) {
            wait.until(ExpectedConditions.elementToBeClickable(btn2));
            btn2.click();
        }
        this.clickOnEstimatedHrsPopUp();
        Thread.sleep(1000);
        this.checkForClashPopUp();
    }

    /**
     * This method is for checking checkbox for AnyoneCanSeeApply Written By:
     * Rajesh Patil Date: 17/June/2019
     */
    @Step("Check checkbox AnyoneCanSeeApply")
    public void checkAnyoneCanSeeApply() {
        try {
            String flag = FormFieldSettings.getInstance().getSetting("is_access_private_opp_by_link",
                    "USER_VOL_OPP_ADD_OWN");
            LOGGER.info("Flag for is_access_private_opp_by_link is " + flag);
            if (flag.equalsIgnoreCase("A")) {
                this.checkCheckBox(By.cssSelector("input#is_access_private_opp_by_link"));
            }
        } catch (InterruptedException e) {
            takeScreenshot("checkAnyoneCanSeeApply");
            LOGGER.error("checkAnyoneCanSeeApply :" + e.getMessage());
        }

    }

    /**
     * This methyod is open vol application from thank you page.
     *
     */
    @FindBy(xpath = "//a[contains(text(), 'application')]")
    WebElement volAppLink;

    @Step("Opend Volunteer Application")
    public void openApplication() {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        wait.until(ExpectedConditions.elementToBeClickable(volAppLink));
        String url = (volAppLink.getAttribute("href"));
        volAppLink.click();
        System.out.print("Title is " + driver.getTitle());
        soft_assert.assertEquals(driver.getCurrentUrl(), url, "Opened Expected Application");

        soft_assert.assertAll();
    }

    /**
     * @param url
     */
    @Step("Navigate to opporunity URL")
    public void navigatetoURL(String url) {
        LOGGER.info("Url" + url);
        SoftAssert soft_assert = new SoftAssert();
        driver.navigate().to(url);
        LOGGER.info("Current Url" + driver.getCurrentUrl());
        soft_assert.assertEquals(driver.getCurrentUrl(), url, "Opened Expected opportunity");
        soft_assert.assertAll();
    }

    /**
     * This method is used to click on Apply Now button When user paste
     * opportunity link & opens opporunity.
     *
     */

    @FindBy(css = "a.btn.btn-primary")
    WebElement applyNowButton;

    @Step("Click on Apply Now Button on opporunity")
    public void clickApplyNowBtn() {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(applyNowButton));
            soft_assert.assertTrue(applyNowButton.isDisplayed(), "Apply Now button is dispalyed for user");
            applyNowButton.click();
            soft_assert.assertTrue(driver.findElement(By.cssSelector("div.join-team")).isDisplayed(),
                    "Join Team Button is displayed");
        } catch (Exception e) {
            takeScreenshot("clickApplyNowBtn");
            LOGGER.error("clickApplyNowBtn :" + e.getMessage());
            soft_assert.fail("Exception Found in clickApplyNowBtn(), while copy & past Reservered opporunity URL", e);
        }
        soft_assert.assertAll();

    }

    /**
     * This method is developed for joining team after user past opporunity link
     * & open opporunity after apply Now button.
     *
     */

    @FindBy(css = "a.btn-success")
    WebElement joinTeamBtn;

    @FindBy(css = "input.btn.btn-primary")
    WebElement acceptAndJoinTeamBtn;

    @Step("Click on Join Team Button")
    public void clickJoinTeamBtn() {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(joinTeamBtn));
            joinTeamBtn.click();
            wait.until(ExpectedConditions.elementToBeClickable(acceptAndJoinTeamBtn));
            soft_assert.assertTrue(acceptAndJoinTeamBtn.isDisplayed(), "Accept And Join Team Button is displayed");
            acceptAndJoinTeamBtn.click();
            this.checkForClashPopUp();
        } catch (Exception e) {
            takeScreenshot("clickJoinTeamBtn");
            LOGGER.error("clickJoinTeamBtn :" + e.getMessage());
            soft_assert.fail("Exception Found in clickJoinTeamBtn(), while copy & past Reservered opporunity URL", e);
        }
        soft_assert.assertAll();
    }

    /**
     *
     */
    public void verifyApplyNowBtnNotDispalyed() {
        SoftAssert soft_assert = new SoftAssert();
        new WebDriverWait(driver, 2000);
        Boolean flag = false;
        try {
            if (driver.findElements(By.cssSelector("a.btn.btn-primary")).size() == 0) {
                LOGGER.info("Apply Now Button is not dispalyed");
                flag = true;
            } else {
                LOGGER.info("Apply Now Button is dispalyed");
            }
            soft_assert.assertTrue(flag, "Apply Now Button is not dispalyed");
        } catch (Exception e) {
            takeScreenshot("verifyApplyNowBtnNotDispalyed");
            LOGGER.error("verifyApplyNowBtnNotDispalyed :" + e.getMessage());
            soft_assert.fail(
                    "Exception Found in verifyApplyNowBtnNotDispalyed(), while copy & past Reservered opporunity URL",
                    e);
        }
        soft_assert.assertAll();
    }

    @FindBy(css = "input[value='Continue >']")
    WebElement continuBtn;

    @Step("Click On Continue Button")
    public void clickOnCntButton() {
        try {
            if (isElementPresent(By.cssSelector("input[value='Continue >']"))) {
                WebDriverWait wait = new WebDriverWait(driver, 1000);
                wait.until(ExpectedConditions.elementToBeClickable(continuBtn));
                continuBtn.click();
            }
        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
        }
    }

    /**
     * This Method return opporuntiy Link Which will share to other user.
     *
     * @param string
     * @return
     */
    public String getOppLink(String string) {
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        WebElement oppLink = driver.findElement(By.linkText(string));
        wait.until(ExpectedConditions.elementToBeClickable(oppLink));
        return oppLink.getAttribute("href");
    }
}
