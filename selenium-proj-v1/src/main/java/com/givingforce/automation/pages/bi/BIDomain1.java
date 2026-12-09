package com.givingforce.automation.pages.bi;

import java.util.Map;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import ru.yandex.qatools.allure.annotations.Step;

public class BIDomain1 extends BIHome {
	Logger LOGGER = Logger.getLogger(BIDomain1.class);
	private Map<String, String> data;
	private WebDriver driver;
	private int timeout = 15;

	@FindBy(id = "setViewCheckbox-180")

	private WebElement actualTeamCount;

	@FindBy(id = "addOptionalFilterButton")

	private WebElement add;

	@FindBy(id = "condFilterOptions")

	private WebElement addAnOptionalFilter;

	@FindBy(id = "setViewCheckbox-58")

	private WebElement aliases;

	@FindBy(id = "setViewCheckbox-99")

	private WebElement applyBy;

	@FindBy(id = "setViewCheckbox-182")

	private WebElement areGuestsAllowed;

	@FindBy(css = "textarea")

	private WebElement bigcoOrgLevel21;

	@FindBy(id = "bi_definition_name")

	private WebElement bigcoOrgLevel22;

	@FindBy(id = "bi_snapshot_name")

	private WebElement bigcoOrgLevel23;

	@FindBy(id = "setViewCheckbox-353")

	private WebElement bigcoProgramme;

	@FindBy(id = "setViewCheckbox-352")

	private WebElement bigcoTheme;

	@FindBy(id = "setViewCheckbox-173")

	private WebElement canChooseWhen;

	@FindBy(id = "setViewCheckbox-787")

	private WebElement cancelledDate;

	@FindBy(xpath = "//*[contains(text(), 'Charity Address')]/div/.")

	private WebElement charityAddress;

	@FindBy(id = "setViewCheckbox-152")

	private WebElement charityCountry;

	@FindBy(id = "setViewCheckbox-118")

	private WebElement charityCounty;

	@FindBy(xpath = "//*[@id='fieldsSet']/div/div/div[2]/h4/span/label/div")
	private WebElement charityDetails;

	@FindBy(id = "setViewCheckbox-56")

	private WebElement charityId;

	@FindBy(id = "setViewCheckbox-119")

	private WebElement charityPostcode;

	@FindBy(id = "setViewCheckbox-693")

	private WebElement charityRejected;

	@FindBy(id = "setViewCheckbox-116")

	private WebElement charityStreet;

	@FindBy(id = "setViewCheckbox-117")

	private WebElement charityTown;

	@FindBy(id = "setViewCheckbox-120")

	private WebElement charityWeb;

	@FindBy(id = "setViewCheckbox-354")

	private WebElement coding3;

	@FindBy(id = "setViewCheckbox-355")

	private WebElement coding4;

	@FindBy(id = "setViewCheckbox-356")

	private WebElement coding5;

	@FindBy(id = "setViewCheckbox-802")

	private WebElement country;

	@FindBy(id = "setViewCheckbox-170")

	private WebElement county;

	@FindBy(id = "setViewCheckbox-800")

	private WebElement createdBy;

	@FindBy(id = "setViewCheckbox-736")

	private WebElement createdByAdmin;

	@FindBy(id = "setViewCheckbox-187")

	private WebElement createdByEmployeeId;

	@FindBy(id = "setViewCheckbox-188")

	private WebElement createdByFirstName;

	@FindBy(id = "setViewCheckbox-189")

	private WebElement createdByLastName;

	@FindBy(id = "setViewCheckbox-101")

	private WebElement createdDate;

	@FindBy(id = "setViewCheckbox-166")

	private WebElement description;

	@FindBy(id = "setViewCheckbox-95")

	private WebElement email;

	@FindBy(id = "setViewCheckbox-98")

	private WebElement endDate;

	@FindBy(id = "setViewCheckbox-533")

	private WebElement endTime;

	@FindBy(id = "setViewCheckbox-185")

	private WebElement estimatedHours;

	@FindBy(id = "groupByOptions")

	private WebElement homeAddress1;

	@FindBy(id = "groupByDateOptions")

	private WebElement homeAddress2;

	@FindBy(id = "setViewCheckbox-184")

	private WebElement isDbspvgRequired;

	@FindBy(id = "setViewCheckbox-183")

	private WebElement isFamilyFriendly;

	@FindBy(id = "setViewCheckbox-79")

	private WebElement isTeamOpportunity;

	@FindBy(id = "setViewCheckbox-100")

	private WebElement isTrainingProvided;

	@FindBy(id = "setViewCheckbox-96")

	private WebElement isVirtual;

	@FindBy(id = "setViewCheckbox-57")

	private WebElement legalName;

	@FindBy(id = "setViewCheckbox-167")

	private WebElement locationDescription;

	@FindBy(id = "setViewCheckbox-177")

	private WebElement maxTeamCount;

	@FindBy(id = "setViewCheckbox-176")

	private WebElement maxTeamSize;

	@FindBy(id = "setViewCheckbox-181")

	private WebElement minAge;

	@FindBy(id = "setViewCheckbox-175")

	private WebElement minTeamSize;

	@FindBy(id = "definitionModify")

	private WebElement modifyFieldsFilters;

	@FindBy(css = "a[href='/admin/bi/snapshots/status/M']")

	private WebElement mySnapshots;

	@FindBy(css = "a[href='/admin/bi/views/status/M']")

	private WebElement myViews;

	@FindBy(id = "setViewCheckbox-93")

	private WebElement name;

	@FindBy(id = "saveGroupby")

	private WebElement ok;

	@FindBy(id = "setViewCheckbox-790")

	private WebElement opportunityStage;

	@FindBy(id = "setViewCheckbox-807")

	private WebElement opportunityType;

	@FindBy(id = "setViewCheckbox-165")

	private WebElement opportuntityId;

	private final String pageLoadedText = "Fields: Choose fields you would like to include in the view";

	private final String pageUrl = "/admin/bifm/definition/domain_id/1";

	@FindBy(id = "setViewCheckbox-172")

	private WebElement physicalRequirements;

	@FindBy(id = "setViewCheckbox-803")

	private WebElement placesAvailable;

	@FindBy(id = "setViewCheckbox-805")

	private WebElement placesFilledIn;

	@FindBy(id = "setViewCheckbox-804")

	private WebElement placesTaken;

	@FindBy(id = "setViewCheckbox-171")

	private WebElement postcode;

	@FindBy(css = "a[href='/index/view-article/id/20']")

	private WebElement privacyPolicy;

	@FindBy(id = "setViewCheckbox-75")

	private WebElement programmeRuleApplication;

	@FindBy(id = "setViewCheckbox-1086")

	private WebElement programmeRuleOpportunity;

	@FindBy(css = "a[href='/admin/bi/snapshots/status/P']")

	private WebElement publishedSnapshots;

	@FindBy(css = "a[href='/admin/bi/views/status/P']")

	private WebElement publishedViews;

	@FindBy(id = "setViewCheckbox-59")

	private WebElement registrationNumber;

	@FindBy(name = "continue")

	private WebElement runView;

	@FindBy(id = "biDefinitionSaveBtn")

	private WebElement save1;

	@FindBy(id = "biSnapshotSaveBtn")

	private WebElement save2;

	@FindBy(id = "setViewCheckbox-60")

	private WebElement sector1;

	@FindBy(id = "setViewCheckbox-61")

	private WebElement sector2;

	@FindBy(id = "setViewCheckbox-62")

	private WebElement sector3;

	@FindBy(id = "setViewCheckbox-174")

	private WebElement skills;

	@FindBy(id = "setViewCheckbox-191")

	private WebElement skillsDeveloped;

	@FindBy(id = "setViewCheckbox-97")

	private WebElement startDate;

	@FindBy(id = "setViewCheckbox-532")

	private WebElement startTime;

	@FindBy(id = "setViewCheckbox-168")

	private WebElement street;

	@FindBy(id = "setViewCheckbox-192")

	private WebElement tags;

	@FindBy(id = "setViewCheckbox-808")

	private WebElement teamsNeeded;

	@FindBy(id = "setViewCheckbox-94")

	private WebElement tel;

	@FindBy(id = "setViewCheckbox-121")

	private WebElement timeOfDay;

	@FindBy(id = "setViewCheckbox-78")

	private WebElement title;

	@FindBy(id = "setViewCheckbox-169")

	private WebElement town;

	@FindBy(id = "setViewCheckbox-190")

	private WebElement type;

	@FindBy(id = "setViewCheckbox-801")

	private WebElement visibility;

	@FindBy(xpath = "//*[contains(text(), 'Volunteering Contact')]/div/.")
	private WebElement volunteeringContact;

	@FindBy(xpath = "//*[contains(text(), 'Volunteering Opportunity')]/div/.")
	private WebElement volunteeringOpportunity;

	@FindBy(id = "setViewCheckbox-186")

	private WebElement volunteeringStatus;

	public BIDomain1() {
	}

	public BIDomain1(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public BIDomain1(WebDriver driver, Map<String, String> data) {
		this(driver);
		this.data = data;
	}

	public BIDomain1(WebDriver driver, Map<String, String> data, int timeout) {
		this(driver, data);
		this.timeout = timeout;
	}

	/**
	 * Click on Add Button.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Click on Add Button")
	public BIDomain1 clickAddButton() {
		add.click();
		LOGGER.info("Clicked on Add Button");
		return this;
	}

	/**
	 * Click on Modify Fields Filters Button.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Click on modifyFieldsFilters Button")
	public BIDomain1 clickModifyFieldsFiltersButton() {
		modifyFieldsFilters.click();
		LOGGER.info("Clicked on modifyFieldsFilters Button");
		return this;
	}

	/**
	 * Click on My Views Link.
	 *
	 * @return the domain1 class instance.
	 */

	/**
	 * Click on Ok Button.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Click on Ok Button")
	public BIDomain1 clickOkButton() {
		ok.click();
		LOGGER.info("Clicked on Ok Button");
		return this;
	}

	/**
	 * Click on Privacy Policy Link.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Click on privacy Policy Button")
	public BIDomain1 clickPrivacyPolicyLink() {
		privacyPolicy.click();
		LOGGER.info("Clicked on privacy Policy link");
		return this;
	}

	/**
	 * Click on Save Button.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Click on Save Button")
	public BIDomain1 clickSave1Button() {
		save1.click();
		LOGGER.info("Clicked on Save Button");
		return this;
	}

	/**
	 * Click on Save Button.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Click on Save Button")
	public BIDomain1 clickSave2Button() {
		save2.click();
		LOGGER.info("Click on Save Button");
		return this;
	}

	/**
	 * Fill every fields in the page.
	 */
	public void fill() {
		setVolunteeringOpportunityCheckboxField();
		setOpportuntityIdCheckboxField();
		setTitleCheckboxField();
		setDescriptionCheckboxField();
		setIsVirtualCheckboxField();
		setLocationDescriptionCheckboxField();
		setStreetCheckboxField();
		setTownCheckboxField();
		setCountyCheckboxField();
		setPostcodeCheckboxField();
		setPhysicalRequirementsCheckboxField();
		setApplyByCheckboxField();
		setStartDateCheckboxField();
		setEndDateCheckboxField();
		setTimeOfDayCheckboxField();
		setCanChooseWhenCheckboxField();
		setIsTrainingProvidedCheckboxField();
		setSkillsCheckboxField();
		setIsTeamOpportunityCheckboxField();
		setMinTeamSizeCheckboxField();
		setMaxTeamSizeCheckboxField();
		setMaxTeamCountCheckboxField();
		setActualTeamCountCheckboxField();
		setMinAgeCheckboxField();
		setAreGuestsAllowedCheckboxField();
		setIsFamilyFriendlyCheckboxField();
		setIsDbspvgRequiredCheckboxField();
		setEstimatedHoursCheckboxField();
		setTypeCheckboxField();
		setCreatedByAdminCheckboxField();
		setSkillsDevelopedCheckboxField();
		setTagsCheckboxField();
		setCreatedDateCheckboxField();
		setCreatedByEmployeeIdCheckboxField();
		setCreatedByFirstNameCheckboxField();
		setCreatedByLastNameCheckboxField();
		setProgrammeRuleApplicationCheckboxField();
		setBigcoThemeCheckboxField();
		setBigcoProgrammeCheckboxField();
		setCoding3CheckboxField();
		setCoding4CheckboxField();
		setCoding5CheckboxField();
		setCreatedByCheckboxField();
		setVisibilityCheckboxField();
		setCountryCheckboxField();
		setPlacesAvailableCheckboxField();
		setPlacesTakenCheckboxField();
		setPlacesFilledInCheckboxField();
		setOpportunityTypeCheckboxField();
		setTeamsNeededCheckboxField();
		setStartTimeCheckboxField();
		setEndTimeCheckboxField();
		setOpportunityStageCheckboxField();
		setCancelledDateCheckboxField();
		setProgrammeRuleOpportunityCheckboxField();
		setCharityDetailsCheckboxField();
		setLegalNameCheckboxField();
		setAliasesCheckboxField();
		setRegistrationNumberCheckboxField();
		setCharityWebCheckboxField();
		setSector1CheckboxField();
		setSector2CheckboxField();
		setSector3CheckboxField();
		setCharityRejectedCheckboxField();
		setVolunteeringContactCheckboxField();
		setNameCheckboxField();
		setTelCheckboxField();
		setEmailCheckboxField();
		setCharityAddressCheckboxField();
		setCharityStreetCheckboxField();
		setCharityTownCheckboxField();
		setCharityCountyCheckboxField();
		setCharityPostcodeCheckboxField();
		setCharityCountryCheckboxField();
		setAddAnOptionalFilterDropDownListField();
		setHomeAddress1DropDownListField();
		setHomeAddress2DropDownListField();
		setBigcoOrgLevel21TextField();
		setBigcoOrgLevel22TextField();
		setBigcoOrgLevel23TextField();

	}

	/**
	 * Set Actual Team Count Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set Actual Team Count Checkbox field")
	public BIDomain1 setActualTeamCountCheckboxField() {
		if (!actualTeamCount.isSelected()) {
			actualTeamCount.click();
		}
		LOGGER.info("Set Actual Team Count Checkbox field");
		return this;
	}

	/**
	 * Set default value to Add An Optional Filter Drop Down List field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set default value to Add An Optional Filter Drop Down List field ")
	public BIDomain1 setAddAnOptionalFilterDropDownListField() {
		return setAddAnOptionalFilterDropDownListField(data.get("ADD_AN_OPTIONAL_FILTER"));
	}

	/**
	 * Set value to Add An Optional Filter Drop Down List field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set value to Add An Optional Filter Drop Down List field ")
	public BIDomain1 setAddAnOptionalFilterDropDownListField(String addAnOptionalFilterValue) {
		new Select(addAnOptionalFilter).selectByVisibleText(addAnOptionalFilterValue);
		LOGGER.info("Set value to Add An Optional Filter Drop Down List field");
		return this;
	}

	/**
	 * Set Aliases Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set Aliases Checkbox field ")
	public BIDomain1 setAliasesCheckboxField() {
		if (!aliases.isSelected()) {
			aliases.click();
		}
		LOGGER.info("Set Aliases Checkbox field");
		return this;
	}

	/**
	 * Set Apply By Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set Apply By Checkbox field")
	public BIDomain1 setApplyByCheckboxField() {
		if (!applyBy.isSelected()) {
			applyBy.click();
		}
		LOGGER.info("Set Apply By Checkbox field");
		return this;
	}

	/**
	 * Set Are Guests Allowed Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set Are Guests Allowed Checkbox field")
	public BIDomain1 setAreGuestsAllowedCheckboxField() {
		if (!areGuestsAllowed.isSelected()) {
			areGuestsAllowed.click();
		}
		LOGGER.info("Set Are Guests Allowed Checkbox field");
		return this;
	}

	/**
	 * Set default value to Bigco Org Level 2 Text field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set default value to Bigco Org Level 2 Text field")
	public BIDomain1 setBigcoOrgLevel21TextField() {
		return setBigcoOrgLevel21TextField(data.get("BIGCO_ORG_LEVEL_2_1"));
	}

	/**
	 * Set value to Bigco Org Level 2 Text field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set value to Bigco Org Level 2 Text field")
	public BIDomain1 setBigcoOrgLevel21TextField(String bigcoOrgLevel21Value) {
		bigcoOrgLevel21.sendKeys(bigcoOrgLevel21Value);
		LOGGER.info("Set value to Bigco Org Level 2 Text field");
		return this;
	}

	/**
	 * Set default value to Bigco Org Level 2 Text field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set default value to Bigco Org Level 2 Text field")
	public BIDomain1 setBigcoOrgLevel22TextField() {
		return setBigcoOrgLevel22TextField(data.get("BIGCO_ORG_LEVEL_2_2"));
	}

	/**
	 * Set value to Bigco Org Level 2 Text field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set value to Bigco Org Level 2 Text field")
	public BIDomain1 setBigcoOrgLevel22TextField(String bigcoOrgLevel22Value) {
		bigcoOrgLevel22.sendKeys(bigcoOrgLevel22Value);
		LOGGER.info("Set value to Bigco Org Level 2 Text field");
		return this;
	}

	/**
	 * Set default value to Bigco Org Level 2 Text field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set default value to Bigco Org Level 2 Text field")
	public BIDomain1 setBigcoOrgLevel23TextField() {
		return setBigcoOrgLevel23TextField(data.get("BIGCO_ORG_LEVEL_2_3"));
	}

	/**
	 * Set value to Bigco Org Level 2 Text field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set value to Bigco Org Level 2 Text field")
	public BIDomain1 setBigcoOrgLevel23TextField(String bigcoOrgLevel23Value) {
		bigcoOrgLevel23.sendKeys(bigcoOrgLevel23Value);
		LOGGER.info("Set value to Bigco Org Level 2 Text field");
		return this;
	}

	/**
	 * Set Bigco Programme Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set Bigco Programme Checkbox field")
	public BIDomain1 setBigcoProgrammeCheckboxField() {
		if (!bigcoProgramme.isSelected()) {
			bigcoProgramme.click();
		}
		LOGGER.info("Set Bigco Programme Checkbox field");
		return this;
	}

	/**
	 * Set Bigco Theme Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set Bigco Theme Checkbox field")
	public BIDomain1 setBigcoThemeCheckboxField() {
		if (!bigcoTheme.isSelected()) {
			bigcoTheme.click();
		}
		LOGGER.info("Set Bigco Theme Checkbox field");
		return this;
	}

	/**
	 * Set Can Choose When Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set Can Choose When Checkbox field")
	public BIDomain1 setCanChooseWhenCheckboxField() {
		if (!canChooseWhen.isSelected()) {
			canChooseWhen.click();
		}
		LOGGER.info("Set Can Choose When Checkbox field");
		return this;
	}

	/**
	 * Set Cancelled Date Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set Cancelled Date Checkbox field")
	public BIDomain1 setCancelledDateCheckboxField() {
		if (!cancelledDate.isSelected()) {
			cancelledDate.click();
		}
		LOGGER.info("Set Cancelled Date Checkbox field");
		return this;
	}


	/**
	 * Set Charity Country Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCharityCountryCheckboxField() {
		if (!charityCountry.isSelected()) {
			charityCountry.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Charity County Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCharityCountyCheckboxField() {
		if (!charityCounty.isSelected()) {
			charityCounty.click();
		}
		LOGGER.info(" ");
		return this;
	}


	//	/**
	//	 * Set Charity Id Checkbox field.
	//	 *
	//	 * @return the domain1 class instance.
	//	 */
	//	@Step(" ")
	//	public BIDomain1 setCharityIdCheckboxField() {
	//		if (!charityId.isSelected()) {
	//			charityId.click();
	//		}
	//		LOGGER.info(" ");
	//		return this;
	//	}

	/**
	 * Set Charity Postcode Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCharityPostcodeCheckboxField() {
		if (!charityPostcode.isSelected()) {
			charityPostcode.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Charity Rejected Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCharityRejectedCheckboxField() {
		if (!charityRejected.isSelected()) {
			charityRejected.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Charity Street Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCharityStreetCheckboxField() {
		if (!charityStreet.isSelected()) {
			charityStreet.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Charity Town Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCharityTownCheckboxField() {
		if (!charityTown.isSelected()) {
			charityTown.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Charity Web Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCharityWebCheckboxField() {
		if (!charityWeb.isSelected()) {
			charityWeb.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Coding 3 Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCoding3CheckboxField() {
		if (!coding3.isSelected()) {
			coding3.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Coding 4 Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCoding4CheckboxField() {
		if (!coding4.isSelected()) {
			coding4.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Coding 5 Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCoding5CheckboxField() {
		if (!coding5.isSelected()) {
			coding5.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Country Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCountryCheckboxField() {
		if (!country.isSelected()) {
			country.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set County Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCountyCheckboxField() {
		if (!county.isSelected()) {
			county.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Created By Admin Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCreatedByAdminCheckboxField() {
		if (!createdByAdmin.isSelected()) {
			createdByAdmin.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Created By Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCreatedByCheckboxField() {
		if (!createdBy.isSelected()) {
			createdBy.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Created By Employee Id Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCreatedByEmployeeIdCheckboxField() {
		if (!createdByEmployeeId.isSelected()) {
			createdByEmployeeId.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Created By First Name Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCreatedByFirstNameCheckboxField() {
		if (!createdByFirstName.isSelected()) {
			createdByFirstName.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Created By Last Name Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCreatedByLastNameCheckboxField() {
		if (!createdByLastName.isSelected()) {
			createdByLastName.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Created Date Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setCreatedDateCheckboxField() {
		if (!createdDate.isSelected()) {
			createdDate.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Description Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setDescriptionCheckboxField() {
		if (!description.isSelected()) {
			description.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Email Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setEmailCheckboxField() {
		if (!email.isSelected()) {
			email.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set End Date Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setEndDateCheckboxField() {
		if (!endDate.isSelected()) {
			endDate.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set End Time Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setEndTimeCheckboxField() {
		if (!endTime.isSelected()) {
			endTime.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Estimated Hours Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setEstimatedHoursCheckboxField() {
		if (!estimatedHours.isSelected()) {
			estimatedHours.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set default value to Home Address Drop Down List field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setHomeAddress1DropDownListField() {
		return setHomeAddress1DropDownListField(data.get("HOME_ADDRESS_1"));
	}

	/**
	 * Set value to Home Address Drop Down List field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setHomeAddress1DropDownListField(String homeAddress1Value) {
		new Select(homeAddress1).selectByVisibleText(homeAddress1Value);
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set default value to Home Address Drop Down List field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setHomeAddress2DropDownListField() {
		return setHomeAddress2DropDownListField(data.get("HOME_ADDRESS_2"));
	}

	/**
	 * Set value to Home Address Drop Down List field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setHomeAddress2DropDownListField(String homeAddress2Value) {
		new Select(homeAddress2).selectByVisibleText(homeAddress2Value);
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Is Dbspvg Required Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setIsDbspvgRequiredCheckboxField() {
		if (!isDbspvgRequired.isSelected()) {
			isDbspvgRequired.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Is Family Friendly Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setIsFamilyFriendlyCheckboxField() {
		if (!isFamilyFriendly.isSelected()) {
			isFamilyFriendly.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Is Team Opportunity Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setIsTeamOpportunityCheckboxField() {
		if (!isTeamOpportunity.isSelected()) {
			isTeamOpportunity.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Is Training Provided Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setIsTrainingProvidedCheckboxField() {
		if (!isTrainingProvided.isSelected()) {
			isTrainingProvided.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Is Virtual Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setIsVirtualCheckboxField() {
		if (!isVirtual.isSelected()) {
			isVirtual.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Legal Name Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setLegalNameCheckboxField() {
		if (!legalName.isSelected()) {
			legalName.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Location Description Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setLocationDescriptionCheckboxField() {
		if (!locationDescription.isSelected()) {
			locationDescription.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Max Team Count Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setMaxTeamCountCheckboxField() {
		if (!maxTeamCount.isSelected()) {
			maxTeamCount.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Max Team Size Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setMaxTeamSizeCheckboxField() {
		if (!maxTeamSize.isSelected()) {
			maxTeamSize.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Min Age Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setMinAgeCheckboxField() {
		if (!minAge.isSelected()) {
			minAge.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Min Team Size Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setMinTeamSizeCheckboxField() {
		if (!minTeamSize.isSelected()) {
			minTeamSize.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Name Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setNameCheckboxField() {
		if (!name.isSelected()) {
			name.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Opportunity Stage Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setOpportunityStageCheckboxField() {
		if (!opportunityStage.isSelected()) {
			opportunityStage.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Opportunity Type Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setOpportunityTypeCheckboxField() {
		if (!opportunityType.isSelected()) {
			opportunityType.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Opportuntity Id Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setOpportuntityIdCheckboxField() {
		if (!opportuntityId.isSelected()) {
			opportuntityId.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Physical Requirements Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setPhysicalRequirementsCheckboxField() {
		if (!physicalRequirements.isSelected()) {
			physicalRequirements.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Places Available Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setPlacesAvailableCheckboxField() {
		if (!placesAvailable.isSelected()) {
			placesAvailable.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Places Filled In Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setPlacesFilledInCheckboxField() {
		if (!placesFilledIn.isSelected()) {
			placesFilledIn.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Places Taken Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setPlacesTakenCheckboxField() {
		if (!placesTaken.isSelected()) {
			placesTaken.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Postcode Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setPostcodeCheckboxField() {
		if (!postcode.isSelected()) {
			postcode.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Programme Rule Application Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setProgrammeRuleApplicationCheckboxField() {
		if (!programmeRuleApplication.isSelected()) {
			programmeRuleApplication.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Programme Rule Opportunity Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setProgrammeRuleOpportunityCheckboxField() {
		if (!programmeRuleOpportunity.isSelected()) {
			programmeRuleOpportunity.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Registration Number Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setRegistrationNumberCheckboxField() {
		if (!registrationNumber.isSelected()) {
			registrationNumber.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Sector 1 Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setSector1CheckboxField() {
		if (!sector1.isSelected()) {
			sector1.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Sector 2 Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setSector2CheckboxField() {
		if (!sector2.isSelected()) {
			sector2.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Sector 3 Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setSector3CheckboxField() {
		if (!sector3.isSelected()) {
			sector3.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Skills Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setSkillsCheckboxField() {
		if (!skills.isSelected()) {
			skills.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Skills Developed Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setSkillsDevelopedCheckboxField() {
		if (!skillsDeveloped.isSelected()) {
			skillsDeveloped.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Start Date Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setStartDateCheckboxField() {
		if (!startDate.isSelected()) {
			startDate.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Start Time Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setStartTimeCheckboxField() {
		if (!startTime.isSelected()) {
			startTime.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Street Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setStreetCheckboxField() {
		if (!street.isSelected()) {
			street.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Tags Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setTagsCheckboxField() {
		if (!tags.isSelected()) {
			tags.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Teams Needed Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setTeamsNeededCheckboxField() {
		if (!teamsNeeded.isSelected()) {
			teamsNeeded.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Tel Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setTelCheckboxField() {
		if (!tel.isSelected()) {
			tel.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Time Of Day Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setTimeOfDayCheckboxField() {
		if (!timeOfDay.isSelected()) {
			timeOfDay.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Title Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setTitleCheckboxField() {
		if (!title.isSelected()) {
			title.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Town Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setTownCheckboxField() {
		if (!town.isSelected()) {
			town.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Type Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setTypeCheckboxField() {
		if (!type.isSelected()) {
			type.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Set Visibility Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 setVisibilityCheckboxField() {
		if (!visibility.isSelected()) {
			visibility.click();
		}
		LOGGER.info(" ");
		return this;
	}





	/**
	 * Unset Actual Team Count Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetActualTeamCountCheckboxField() {
		if (actualTeamCount.isSelected()) {
			actualTeamCount.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset default value from Add An Optional Filter Drop Down List field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetAddAnOptionalFilterDropDownListField() {
		return unsetAddAnOptionalFilterDropDownListField(data.get("ADD_AN_OPTIONAL_FILTER"));
	}

	/**
	 * Unset value from Add An Optional Filter Drop Down List field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetAddAnOptionalFilterDropDownListField(String addAnOptionalFilterValue) {
		new Select(addAnOptionalFilter).deselectByVisibleText(addAnOptionalFilterValue);
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Aliases Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetAliasesCheckboxField() {
		if (aliases.isSelected()) {
			aliases.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Apply By Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetApplyByCheckboxField() {
		if (applyBy.isSelected()) {
			applyBy.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Are Guests Allowed Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetAreGuestsAllowedCheckboxField() {
		if (areGuestsAllowed.isSelected()) {
			areGuestsAllowed.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Bigco Programme Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetBigcoProgrammeCheckboxField() {
		if (bigcoProgramme.isSelected()) {
			bigcoProgramme.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Bigco Theme Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetBigcoThemeCheckboxField() {
		if (bigcoTheme.isSelected()) {
			bigcoTheme.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Can Choose When Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCanChooseWhenCheckboxField() {
		if (canChooseWhen.isSelected()) {
			canChooseWhen.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Cancelled Date Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCancelledDateCheckboxField() {
		if (cancelledDate.isSelected()) {
			cancelledDate.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Charity Address Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCharityAddressCheckboxField() {
		if (charityAddress.isSelected()) {
			charityAddress.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Charity Country Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCharityCountryCheckboxField() {
		if (charityCountry.isSelected()) {
			charityCountry.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Charity County Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCharityCountyCheckboxField() {
		if (charityCounty.isSelected()) {
			charityCounty.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Charity Details Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCharityDetailsCheckboxField() {
		if (charityDetails.isSelected()) {
			charityDetails.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Charity Id Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCharityIdCheckboxField() {
		if (charityId.isSelected()) {
			charityId.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Charity Postcode Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCharityPostcodeCheckboxField() {
		if (charityPostcode.isSelected()) {
			charityPostcode.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Charity Rejected Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCharityRejectedCheckboxField() {
		if (charityRejected.isSelected()) {
			charityRejected.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Charity Street Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCharityStreetCheckboxField() {
		if (charityStreet.isSelected()) {
			charityStreet.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Charity Town Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCharityTownCheckboxField() {
		if (charityTown.isSelected()) {
			charityTown.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Charity Web Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCharityWebCheckboxField() {
		if (charityWeb.isSelected()) {
			charityWeb.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Coding 3 Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCoding3CheckboxField() {
		if (coding3.isSelected()) {
			coding3.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Coding 4 Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCoding4CheckboxField() {
		if (coding4.isSelected()) {
			coding4.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Coding 5 Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCoding5CheckboxField() {
		if (coding5.isSelected()) {
			coding5.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Country Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCountryCheckboxField() {
		if (country.isSelected()) {
			country.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset County Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCountyCheckboxField() {
		if (county.isSelected()) {
			county.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Created By Admin Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCreatedByAdminCheckboxField() {
		if (createdByAdmin.isSelected()) {
			createdByAdmin.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Created By Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCreatedByCheckboxField() {
		if (createdBy.isSelected()) {
			createdBy.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Created By Employee Id Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCreatedByEmployeeIdCheckboxField() {
		if (createdByEmployeeId.isSelected()) {
			createdByEmployeeId.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Created By First Name Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCreatedByFirstNameCheckboxField() {
		if (createdByFirstName.isSelected()) {
			createdByFirstName.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Created By Last Name Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCreatedByLastNameCheckboxField() {
		if (createdByLastName.isSelected()) {
			createdByLastName.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Created Date Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetCreatedDateCheckboxField() {
		if (createdDate.isSelected()) {
			createdDate.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Description Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetDescriptionCheckboxField() {
		if (description.isSelected()) {
			description.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Email Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetEmailCheckboxField() {
		if (email.isSelected()) {
			email.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset End Date Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetEndDateCheckboxField() {
		if (endDate.isSelected()) {
			endDate.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset End Time Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetEndTimeCheckboxField() {
		if (endTime.isSelected()) {
			endTime.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Estimated Hours Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetEstimatedHoursCheckboxField() {
		if (estimatedHours.isSelected()) {
			estimatedHours.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset default value from Home Address Drop Down List field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetHomeAddress1DropDownListField() {
		return unsetHomeAddress1DropDownListField(data.get("HOME_ADDRESS_1"));
	}

	/**
	 * Unset value from Home Address Drop Down List field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetHomeAddress1DropDownListField(String homeAddress1Value) {
		new Select(homeAddress1).deselectByVisibleText(homeAddress1Value);
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset default value from Home Address Drop Down List field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetHomeAddress2DropDownListField() {
		return unsetHomeAddress2DropDownListField(data.get("HOME_ADDRESS_2"));
	}

	/**
	 * Unset value from Home Address Drop Down List field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetHomeAddress2DropDownListField(String homeAddress2Value) {
		new Select(homeAddress2).deselectByVisibleText(homeAddress2Value);
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Is Dbspvg Required Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetIsDbspvgRequiredCheckboxField() {
		if (isDbspvgRequired.isSelected()) {
			isDbspvgRequired.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Is Family Friendly Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetIsFamilyFriendlyCheckboxField() {
		if (isFamilyFriendly.isSelected()) {
			isFamilyFriendly.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Is Team Opportunity Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetIsTeamOpportunityCheckboxField() {
		if (isTeamOpportunity.isSelected()) {
			isTeamOpportunity.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Is Training Provided Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetIsTrainingProvidedCheckboxField() {
		if (isTrainingProvided.isSelected()) {
			isTrainingProvided.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Is Virtual Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetIsVirtualCheckboxField() {
		if (isVirtual.isSelected()) {
			isVirtual.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Legal Name Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetLegalNameCheckboxField() {
		if (legalName.isSelected()) {
			legalName.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Location Description Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetLocationDescriptionCheckboxField() {
		if (locationDescription.isSelected()) {
			locationDescription.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Max Team Count Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetMaxTeamCountCheckboxField() {
		if (maxTeamCount.isSelected()) {
			maxTeamCount.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Max Team Size Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetMaxTeamSizeCheckboxField() {
		if (maxTeamSize.isSelected()) {
			maxTeamSize.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Min Age Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetMinAgeCheckboxField() {
		if (minAge.isSelected()) {
			minAge.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Min Team Size Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetMinTeamSizeCheckboxField() {
		if (minTeamSize.isSelected()) {
			minTeamSize.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Name Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetNameCheckboxField() {
		if (name.isSelected()) {
			name.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Opportunity Stage Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetOpportunityStageCheckboxField() {
		if (opportunityStage.isSelected()) {
			opportunityStage.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Opportunity Type Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetOpportunityTypeCheckboxField() {
		if (opportunityType.isSelected()) {
			opportunityType.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Opportuntity Id Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetOpportuntityIdCheckboxField() {
		if (opportuntityId.isSelected()) {
			opportuntityId.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Physical Requirements Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetPhysicalRequirementsCheckboxField() {
		if (physicalRequirements.isSelected()) {
			physicalRequirements.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Places Available Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetPlacesAvailableCheckboxField() {
		if (placesAvailable.isSelected()) {
			placesAvailable.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Places Filled In Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetPlacesFilledInCheckboxField() {
		if (placesFilledIn.isSelected()) {
			placesFilledIn.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Places Taken Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetPlacesTakenCheckboxField() {
		if (placesTaken.isSelected()) {
			placesTaken.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Postcode Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetPostcodeCheckboxField() {
		if (postcode.isSelected()) {
			postcode.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Programme Rule Application Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetProgrammeRuleApplicationCheckboxField() {
		if (programmeRuleApplication.isSelected()) {
			programmeRuleApplication.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Programme Rule Opportunity Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetProgrammeRuleOpportunityCheckboxField() {
		if (programmeRuleOpportunity.isSelected()) {
			programmeRuleOpportunity.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Registration Number Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetRegistrationNumberCheckboxField() {
		if (registrationNumber.isSelected()) {
			registrationNumber.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Sector 1 Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetSector1CheckboxField() {
		if (sector1.isSelected()) {
			sector1.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Sector 2 Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetSector2CheckboxField() {
		if (sector2.isSelected()) {
			sector2.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Sector 3 Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetSector3CheckboxField() {
		if (sector3.isSelected()) {
			sector3.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Skills Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetSkillsCheckboxField() {
		if (skills.isSelected()) {
			skills.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Skills Developed Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetSkillsDevelopedCheckboxField() {
		if (skillsDeveloped.isSelected()) {
			skillsDeveloped.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Start Date Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetStartDateCheckboxField() {
		if (startDate.isSelected()) {
			startDate.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Start Time Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetStartTimeCheckboxField() {
		if (startTime.isSelected()) {
			startTime.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Street Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetStreetCheckboxField() {
		if (street.isSelected()) {
			street.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Tags Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetTagsCheckboxField() {
		if (tags.isSelected()) {
			tags.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Teams Needed Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetTeamsNeededCheckboxField() {
		if (teamsNeeded.isSelected()) {
			teamsNeeded.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Tel Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetTelCheckboxField() {
		if (tel.isSelected()) {
			tel.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Time Of Day Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetTimeOfDayCheckboxField() {
		if (timeOfDay.isSelected()) {
			timeOfDay.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Title Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetTitleCheckboxField() {
		if (title.isSelected()) {
			title.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Town Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetTownCheckboxField() {
		if (town.isSelected()) {
			town.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Type Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetTypeCheckboxField() {
		if (type.isSelected()) {
			type.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Visibility Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetVisibilityCheckboxField() {
		if (visibility.isSelected()) {
			visibility.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Volunteering Contact Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetVolunteeringContactCheckboxField() {
		if (volunteeringContact.isSelected()) {
			volunteeringContact.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Volunteering Opportunity Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetVolunteeringOpportunityCheckboxField() {
		if (volunteeringOpportunity.isSelected()) {
			volunteeringOpportunity.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Unset Volunteering Status Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step(" ")
	public BIDomain1 unsetVolunteeringStatusCheckboxField() {
		if (volunteeringStatus.isSelected()) {
			volunteeringStatus.click();
		}
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Verify that the page loaded completely.
	 *
	 * @return the domain1 class instance.
	 */
	@Override
	@Step(" ")
	public BIDomain1 verifyPageLoaded() {
		(new WebDriverWait(driver, timeout)).until(new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver d) {
				return d.getPageSource().contains(pageLoadedText);
			}
		});
		LOGGER.info(" ");
		return this;
	}

	/**
	 * Verify that current page URL matches the expected URL.
	 *
	 * @return the domain1 class instance.
	 */
	@Override
	@Step(" ")
	public BIDomain1 verifyPageUrl() {
		(new WebDriverWait(driver, timeout)).until(new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver d) {
				return d.getCurrentUrl().contains(pageUrl);
			}
		});
		LOGGER.info(" ");
		return this;
	}



}
