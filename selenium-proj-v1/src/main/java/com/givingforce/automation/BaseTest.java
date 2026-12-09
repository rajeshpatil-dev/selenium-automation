package com.givingforce.automation;

import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.givingforce.automation.pages.common.Home;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.util.DBConnection;
import com.givingforce.automation.util.GlobalSettings;
import com.givingforce.automation.util.RunBatchFile;
import com.givingforce.automation.util.TestConfig;
import com.givingforce.automation.util.WebDriverFactory;

import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Step;
import ru.yandex.qatools.allure.annotations.Stories;

public abstract class BaseTest {

	private static String propertyFileName = "";
	private static String formFieldPropertyFileName = "";
	protected GlobalSettings globalSetting;
	protected static WebDriver driver;
	Logger LOGGER = Logger.getLogger(BaseTest.class);

	@BeforeClass(groups = { "login" })
	@Parameters({ "property_file" })
	public void updateDbProperties(String propertyFile) throws Exception {
		LOGGER.info("Starting before test for group login");
		LOGGER.info("update DB Properties");
		ResourceBundle bundle = PropertyResourceBundle.getBundle("configs." + propertyFile);
		ResourceBundle bundle_ff = PropertyResourceBundle.getBundle("configs." + propertyFile + "_ff");
		Map<String, String> map = convertResourceBundleToMap(bundle_ff);
		Enumeration<String> keys = bundle.getKeys();
		DBConnection con = new DBConnection();
		propertyFileName = propertyFile;
		LOGGER.info("Properties file name is " + propertyFile);
		System.out.println("Properties file name is " + propertyFile);
		while (keys.hasMoreElements()) {
			String key = keys.nextElement();
			con.updateClientGlobalSetting("bigco", key, bundle.getString(key));
			LOGGER.info("Your Resource Bundle Name is " + bundle.getString(key) + ".");
			LOGGER.info("Your Resource Bundle Name is " + bundle.getBaseBundleName() + ".");
		}
		formFieldPropertyFileName = propertyFile + "_ff";
		bundle_ff.getKeys();
		System.out.println("Form Field Properties file name is " + propertyFile + "_ff");
		LOGGER.info("Form Field Properties file name is " + propertyFile + "_ff");
		Iterator<String> iterator = map.keySet().iterator();
		while (iterator.hasNext()) {
			String status = null;
			String form = null;
			String validation = null;
			String field_name = null;
			String key = iterator.next();
			String value = map.get(key);
			LOGGER.info(key + " = " + value);
			key.split(",");
			field_name = key.split(",")[0];
			form = key.split(",")[1];
			status = value.split(" ")[0];
			validation = value.split(" ")[1];
			LOGGER.info("field_name value is" + key.split(",")[0]);
			LOGGER.info("Form is" + form);
			LOGGER.info("Status is" + status);
			LOGGER.info("Form validation is" + validation);

			con.updateClientFormFieldSettings("barclays", field_name, form, status, validation);

		}
		con.disconnectdb();
		new RunBatchFile().clearCache();
		// driver = WebDriverFactory.getDriver();
		// ReadProperties_File test = new ReadProperties_File();
		// test.updateBarclaysProperties();
		// activePropertiesFile = bundle.getBaseBundleName();
		// test_Login();
	}

	private Map<String, String> convertResourceBundleToMap(ResourceBundle bundle_ff) {
		Map<String, String> map = new HashMap<String, String>();

		Enumeration<String> keys = bundle_ff.getKeys();
		while (keys.hasMoreElements()) {
			String key = keys.nextElement();
			map.put(key, bundle_ff.getString(key));
		}
		return map;

	}

	public static String getPropertyFileName() {
		return propertyFileName;
	}

	public static String getFormFieldPropertyFileName() {
		return formFieldPropertyFileName;
	}

	@BeforeMethod(groups = { "login" })
	@Features("Login")
	@Stories("Login")
	public void test_Login() throws InterruptedException {
		LOGGER.info("Starting test test_Login");
		// Create Login Page object
		driver = WebDriverFactory.getDriver();
		System.out.println("Driver Name is " + " " + TestConfig.getDriver());
		Login loginPage = new Login(driver);
		// login to application
		loginPage.doLogIn(TestConfig.getProperty("username"), TestConfig.getProperty("password"));
		// go the next page
		// Verify home page
		Home homePage = new Home(driver);
		// Assert.assertTrue(homePage.getLoggedInUserName().toLowerCase()
		// .equals(TestConfig.getProperty("userNameText").toLowerCase()));
	}

	@AfterMethod(groups = { "logout" })
	@Step("Test done, closing browser.")
	public void closeDriver() throws IOException {
		LOGGER.info("calling after test for group login");
		driver.quit();
		LOGGER.info("Driver closed");
		System.out.println("Driver closed");
		// new RunBatchFile().killChromeProcesses();
	}
}
