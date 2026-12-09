
/**
 *
 */
package com.givingforce.automation.util;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.BasePage;

import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Step;

/**
 * @author rajeshpatil This page is used to fetch data from mail hog (docker)
 */
public class MailClient extends BasePage {
	Logger LOGGER = Logger.getLogger(MailClient.class);

	public MailClient() {
		/*this.driver = driver;
 		PageFactory.initElements(driver, this);*/
	}

	/*
	 * This funcation is used to open mail hog & read mail templates from it.
	 *
	 * @parameter : search criteria (VolApp ID, Vol Opp ID etc) Developed by:
	 * Rajesh Patil Date: 16-May-2019
	 */
	public List<String> getEmailTemplate(String appNum) throws InterruptedException {
		LOGGER.info("In getEmailTemplate funcation");
		System.out.println("Title of first occurunce"+driver.getTitle());
		driver.getWindowHandle();
		String originalTabInstance = driver.getWindowHandle();
		List<String> values = new ArrayList<String>();
		String url = TestConfig.getProperty("application_url").substring(6);
		LOGGER.info("App URL in MailHog is " + url);
		// open new tab
		((JavascriptExecutor) driver).executeScript("window.open()");
		ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
		// Switch focus to new tab
		driver.switchTo().window(tabs.get(1));
		System.out.println("Title of Sercond occurunce"+driver.getTitle());
		LOGGER.info("Switched focus on new tab");
		// get mail hog url runtime from app url
		driver.get("http://localhost:99" + url.substring(url.lastIndexOf(":") + 1) + "/");
		LOGGER.info("Navigate to mailhog url " + "http://localhost:99" + url.substring(url.lastIndexOf(":") + 1) + "/");
		waitForPageLoaded();
		// Enter the search criteria in mail hog search textbox
		driver.findElement(By.cssSelector("#search")).sendKeys(appNum);
		LOGGER.info("Searching mails with search criteria " + appNum);
		// Click on Enter key
		driver.findElement(By.cssSelector("#search")).sendKeys(Keys.RETURN);
		LOGGER.info("Clicked on Enter key button");
		List<WebElement> elements = driver.findElements(By.xpath("//div[contains(@class,'msglist-message')]"));
		LOGGER.info("Test number of emails are : " + elements.size());
		// Store total mails count
		int mailcnt = elements.size();
		String[] str = new String[mailcnt];
		int i = 0;
		do {
			int j = 1 + i;
			LOGGER.info("In Do While loop");
			driver.findElement(By.cssSelector(".msglist-message:nth-child(" + j + ")")).click();
			LOGGER.info("In Search mailed Click on the mail number " + j);
			LOGGER.info("Mail subject which open is "
					+ driver.findElement(By.cssSelector(".msglist-message:nth-child(" + j + ") .subject")).getText());
			waitForPageLoaded();
			// Find if Opened mail having HTML tab
			if (driver.findElements(By.xpath(".//a[contains(text(),'HTML')]")).size() != 0) {
				LOGGER.info("In HTML tab of Opened mail");
				waitForPageLoaded();
				WebElement iframeMsg = driver.findElement(By.xpath("//*[@id='preview-html']"));
				driver.switchTo().frame(iframeMsg);
				System.out.println("Title of Third occurunce"+driver.getTitle());
				WebElement body = driver.findElement(By.cssSelector("body"));
				LOGGER.info("Mail HTML contents are :->" + body.getText());
				str[i] = body.getText();
				int firstoc = str[i].indexOf("E-mail ID:");
				int lastoc = str[i].lastIndexOf("]");
				LOGGER.info(" Mail Template ID is : " + str[i].substring(firstoc, lastoc));
				String temp = str[i].substring(firstoc, lastoc);
				temp = temp.substring(temp.indexOf(":") + 1);
				values.add(temp);
			}
			// else navigate to plain text tab area
			else {
				LOGGER.info("In Plain text tab of Opened mail");
				driver.findElement(By.xpath("//a[contains(@href, '#preview-plain')]")).click();
				LOGGER.info("Mail HTML contents are :->"
						+ driver.findElement(By.xpath("//div[contains(@class, 'mail-content')]/div[1]//*")).getText());
				str[i] = driver.findElement(By.xpath("//div[contains(@class, 'mail-content')]/div[1]//*")).getText();
				int firstoc = str[i].lastIndexOf("E-mail ID:");
				int lastoc = str[i].lastIndexOf("]");
				LOGGER.info(" Mail Template ID is : " + str[i].substring(firstoc, lastoc));
				String temp = str[i].substring(firstoc, lastoc);
				temp = temp.substring(temp.indexOf(":") + 1);
				values.add(temp);
			}
			i++;
			// driver.findElement(By.xpath("(//a[contains(@href,
			// '#')])[3]")).click();
			driver.switchTo().window(tabs.get(1));
			JavascriptExecutor executor = (JavascriptExecutor) driver;
			executor.executeScript("arguments[0].click();",
					driver.findElement(By.xpath("(//a[contains(@href, '#')])[3]")));
			LOGGER.info("Clicked on Inbox link");
			driver.findElement(By.cssSelector("#search")).sendKeys(appNum);
			LOGGER.info("Searching mails with search criteria " + appNum);
			driver.findElement(By.cssSelector("#search")).sendKeys(Keys.ENTER);
			LOGGER.info("Clicked on Enter key button");
		} while (i < mailcnt);
		// LOGGER.info("Return value is "+values.);
		LOGGER.info("Return value is " + Arrays.toString(values.toArray()));
		// LOGGER.info(values.forEach(System.out::println));
		System.out.println(driver.getTitle());
		driver.switchTo().window(tabs.get(1));
		driver.findElement(By.cssSelector("li:nth-child(3) > a")).click();
		Thread.sleep(1000);
		//String deletePoup = driver.getWindowHandle();
		//driver.switchTo().window(deletePoup);
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", driver.findElement(By.cssSelector(".modal-dialog:nth-child(2) .btn-danger")));
		//driver.findElement(By.cssSelector(".modal-dialog:nth-child(2) .btn-dangercss:finder")).click();
		//driver.close();
		((JavascriptExecutor) driver).executeScript("window.close()");
		driver.switchTo().window(originalTabInstance);
		driver.switchTo().defaultContent();
		return values;
	}

	public void waitForPageLoaded() {
		ExpectedCondition<Boolean> expectation = new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver driver) {
				return ((JavascriptExecutor) driver).executeScript("return document.readyState").toString()
						.equals("complete");
			}
		};
		try {
			Thread.sleep(1000);
			WebDriverWait wait = new WebDriverWait(driver, 30);
			wait.until(expectation);
		} catch (Throwable error) {
			Assert.fail("Timeout waiting for Page Load Request to complete.");
		}
	}

	/**
	 * This check if email template exists in searched mail.
	 *
	 * @parameter : search criteria & mailtemplate id list (VolApp ID, Vol Opp
	 * ID etc) Developed by: Rajesh Patil
	 **/
	public void checkMailTemplate(@Parameter String SearchCriteria, String maillist) {
		LOGGER.info("In checkMailTemplate Funcation");
		SoftAssert soft_assert = new SoftAssert();
		try {
			List<String> expectedMailList = Arrays.asList(maillist.split(","));
			List<String> actualErrors = new ArrayList<String>();
			actualErrors = this.getEmailTemplate(SearchCriteria);
			actualErrors.removeIf(Objects::isNull);
			LOGGER.info("Expected mailid List is " + Arrays.toString(expectedMailList.toArray()));
			LOGGER.info("Actual mailid List is " + Arrays.toString(actualErrors.toArray()));
			soft_assert.assertTrue(actualErrors.containsAll(expectedMailList), "Mail templates expected were " + maillist);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		soft_assert.assertAll();
	}

	/**
	 * This execute mail_log table & stored values from table into parameters
	 * Written By: Rajesh Patil
	 * @param string
	 **/
	public Map<String, List<String>> getEmail_Log(String string,String list){
		LOGGER.info("IN getemail_log Funcation");
		Map<String, List<String>> emailLog = new HashMap<>();
		Map<String, List<String>> emailRecords = new HashMap<>();
		Map<String, List<String>> emailLists = new HashMap<>();
		ResultSet rs = null;
		DBConnection db;
		try {
			db = new DBConnection();
			LOGGER.info("DB Connection estabilshed");
			rs = db.executeSelectQuery(string);
			LOGGER.info("Restult Set of Query "+string+" is as below");
			// checking if ResultSet is empty
			while (rs.next()) {
				List<String> value = new ArrayList<String>();
				List<String> records = new ArrayList<String>();
				List<String> lists = new ArrayList<String>();
				String message = null;
				String subject = null;
				LOGGER.info("Kye is "+rs.getString(1));
				LOGGER.info("Key Value in DB "+rs.getString(2)+","+ rs.getString(3));
				lists.add(rs.getString(3)); //Stored to_email column value
				value.add(rs.getString(4)); //Stored Subject column value
				subject = rs.getString(4);
				records.add(rs.getString(3)); //Stored to_email column value
				LOGGER.info("Message_text Value in DB "+rs.getString(4));
				records.add(rs.getString(4)); //Stored Subject column value
				message = rs.getString(5); //Stored Message column value
				if(message.equalsIgnoreCase(null) || message.length() == 0){
					message = rs.getString(6);
					LOGGER.info("Message Text in Email_log is "+message);
				}
				value.add(message);
				lists.add(message);
				LOGGER.info("Second Value in DB "+rs.getString(5));
				LOGGER.info("from_email "+ rs.getString(2)+",to_email "+ rs.getString(3));
				emailLog.put(rs.getString(1), value);
				emailRecords.put(rs.getString(1), records);
				emailLists.put(rs.getString(1), lists);
				checkGetException(subject, message);
				checkVariableExists(value); // check if variable [$ exists
			}
			checkDuplicateValueInMap(emailRecords); // check duplicate mails found
			checkToEmailWithMailTemplate(emailLists,list);
			Iterator it = emailLog.entrySet().iterator();
			while (it.hasNext()) {
				Map.Entry pair = (Map.Entry)it.next();
				LOGGER.info("================================");
				LOGGER.info("Key = " + pair.getKey() +
						", Value = " + pair.getValue());
				//it.remove();
			}
			rs.close();
			db.disconnectdb();
			checkDBExecuted();
			//checkToEmailWithMailTemplate("dhruva","VOL-119");
			//soft_assert.assertFalse(flag, "Variable found in Mail Conent");
			LOGGER.info("In MailHog: getemail_log(), DB disconnected");
		} catch (Exception e) {
			LOGGER.error("In MailHog: getemail_log(), get exception as: ,"+e);
		}
		return emailLog;
	}

	/**
	 * This method check if exception mail is genrated or not
	 * Written By: Rajesh Patil
	 * @param string
	 */
	@Step("Check Exception Mail from mailhog")
	private void checkGetException(String subject, String message) {
		LOGGER.info("In MailHog:checkVariableExists()");
		SoftAssert soft_assert = new SoftAssert();
		// for loop
		Boolean flag = false;
		try {
			//			for (String string : subject)
			if(subject.toLowerCase().contains("exception".toLowerCase())){
				LOGGER.info("**** EXCEPTION MAIL GENRATED ****\n " + subject + "\n");
				flag = true;
				LOGGER.info("**** EXCEPTION MAIL IS **** \n" + subject + "\n MESSAGE TEXT IS : \n"+message);
				soft_assert.fail("\n**** EXCEPTION MAIL IS **** \n" + subject + "\n MESSAGE TEXT IS : \n"+message);
				//				}
				soft_assert.assertAll();
				return;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			LOGGER.error("Exception found in MailHog:checkGetException() ", e);
			soft_assert.fail("Exception found in MailHog:checkGetException() ", e);
		}
		soft_assert.assertFalse(flag, "Exception mail is not genrated");
		soft_assert.assertAll();
	}

	/**
	 * This Method is used to delete or empty email log table.
	 * Written By: Rajesh Patil
	 */
	@Step("Execute script to delete all records from email_log")
	public void executeScriptToDeleteEmailLog() {
		LOGGER.info("In executeScriptToDeleteEmailLog() method");
		try {
			String query = "DELETE FROM `"+TestConfig.getClient()+"_log`.`email_logs`;";
			DBConnection db = new DBConnection();
			if (db.executeScriptToDeleteTableRecord(query)){
				LOGGER.info("Record Deleted Succesfully from "+TestConfig.getClient()+"_log`.`email_logs`.");
			}
			else {
				LOGGER.info("Record Cound not deleted from "+TestConfig.getClient()+"_log`.`email_logs`.");
			}
		}catch (Exception e) {
			LOGGER.error("Could not execute delete  query, exception is " + e.getMessage());
		}

	}

	/**
	 * This method checks if to_email & template id subject get exists in mail.
	 * return true else return false.
	 * Written By: Rajesh Patil
	 * @param emailLists, list (to_Mail:template_ID,to_Mail:template_ID)
	 * @return void
	 */
	@Step("Check To_Mail and Message from mail_hog")
	private void checkToEmailWithMailTemplate(Map<String, List<String>> emailLists, String list) {
		SoftAssert soft_assert = new SoftAssert();
		try {
			//split parameter list by "," & stored into another list.
			List<String> expectedList = Arrays.asList(list.split(","));
			//itreate list.
			int counter = 0;
			for (String temp : expectedList) {
				//counter = 0;
				//split string by ":"
				String[] values = temp.split(":");
				//itreate email_log table
				for(Object key1:emailLists.keySet()){
					//stored actual email value
					String toMail = "Actual Email:"+values[0].trim();
					//stored email template id
					String mailTemplateID = "E-mail ID:"+values[1].trim()+"]";
					//stored to_mail & subject in list
					List<String> x=emailLists.get(key1);
					LOGGER.info("X value is "+emailLists.get(key1));
					int count = 0;
					//itreate to_mail & subject list
					for (int i = 0; i < x.size(); i++) {
						//if to_mail matched with to_mail in variable
						if (i==0 && x.get(i).toLowerCase().contains(toMail.toLowerCase())){
							LOGGER.info("MAIL HAS BEEN SENT TO CORRECT ACTUAL MAIL ID, WHICH IS "+toMail);
							//increase counter
							count ++;
						}
						//if subject contains with mailTemplateID in variable
						if (i == 1 && x.get(i).toLowerCase().contains(mailTemplateID.toLowerCase())){
							LOGGER.info("TEMPLATE ID IS EXACTLY SAME WHICH YOU DESIRED "+mailTemplateID);
							//increase counter
							count ++;
						}
					}
					//if toMail & mailTemplateID exists
					if (count == 2){
						//increase outer counter
						LOGGER.info("\n Found Matched "+toMail+ " with "+mailTemplateID);
						counter ++;
					}
				}
			}
			if (counter ==expectedList.size()){
				LOGGER.info("Element Size matched");
			}
			soft_assert.assertEquals(counter, expectedList.size(), "Expected Mail ID & Template Found");
		} catch (Exception e) {
			LOGGER.error("Exception found in MailHog:checkToEmailWithMailTemplate() ", e);
			soft_assert.fail("Exception found in MailHog:checkToEmailWithMailTemplate() ", e);
		}
		soft_assert.assertAll();
	}

	/**
	 * @return
	 *
	 */
	private Boolean checkDBExecuted() {
		Boolean flag = true;
		return flag;
	}

	/**
	 * This method verify if variable [$ is exists in subject & in message or not
	 * Written By: Rajesh Patil (7-June-2109)
	 * @param List<String>
	 * @return void
	 */
	@Step("check variable [$...] is exists in mail")
	private void checkVariableExists(List<String> value) {
		LOGGER.info("In MailHog:checkVariableExists()");
		SoftAssert soft_assert = new SoftAssert();
		// for loop
		Boolean flag = true;
		try {
			for (String string : value) {
				if(string.contains ("[$")){
					int element = value.indexOf(string);
					LOGGER.info("\n****value in CHECKVARIABLEEXISTS *****\n" + string + "\n");
					flag = false;
					if (element == 0){
						LOGGER.info("Variable Found in Subject");
						soft_assert.fail("Variable [$...] Found in Subject of Mail \n"+ string);
					}
					else if (element == 1){
						LOGGER.info("Variable Found in Message Text");
						soft_assert.fail("Variable [$...] Found in Message Text of Mail \n" + string);
					}
					soft_assert.assertTrue(flag, "Variable [$...] is not exists");
					soft_assert.assertAll();
					return;
				}
			}
		} catch (Exception e) {
			LOGGER.error("Exception found in MailHog:checkVariableExists() ", e);
			soft_assert.fail("Exception found in MailHog:checkVariableExists() ", e);
		}
		soft_assert.assertTrue(flag, "Variable [$...] is not exists");
		soft_assert.assertAll();
	}

	/**
	 * This method checks if to_email & subject get matched from two mails
	 * return true else return false.
	 * Written By: Rajesh Patil (7-June-2109)
	 * @param emailRecords
	 * @return void
	 */
	@Step("Check duplicate mails in mail hog")
	private void checkDuplicateValueInMap(Map<String, List<String>> emailRecords) {
		LOGGER.info("In MailHog:checkDuplicateValueInMap()");
		SoftAssert soft_assert = new SoftAssert();
		Boolean flag = false;
		try {
			for(Object key1:emailRecords.keySet()){
				for(Object key2:emailRecords.keySet()){
					if(!key1.toString().equals(key2.toString())){
						List<String> x=emailRecords.get(key1);
						LOGGER.info("X value is "+emailRecords.get(key1));
						List<String> y=emailRecords.get(key2);
						LOGGER.info("Y value is "+emailRecords.get(key2));
						// check if to_email & subject are same from two mails
						if(x.equals(y)){
							LOGGER.info("DUPLICATE RECORD FOUND " + emailRecords.get(key2));
							flag = true;
						}
					}
				}
			}
		} catch (Exception e) {
			LOGGER.error("Exception found in MailHog:checkDuplicateValueInMap() ", e);
			soft_assert.fail("Exception found in MailHog:checkDuplicateValueInMap() ", e);
		}
		LOGGER.info("Return value is "+flag);
		soft_assert.assertFalse(flag, "No Duplicate Mails in EmailLog Table Found");
		soft_assert.assertAll();
	}

	public <K, V> Set<K> getKey(Map<K, List<String>> map, V value) {
		Set<K> keys = new HashSet<>();
		for (Entry<K, List<String>> entry : map.entrySet()) {
			if (entry.getValue().get(1).contains("Dhruva")) {
				keys.add(entry.getKey());
			}
		}
		return keys;
	}

	/**
	 * This method execute query for email_log table
	 *
	 * Written By: Rajesh Patil (7-June-2109)
	 * @param list of to_mail:template_ID
	 * @return void
	 */
	@Step("Execute Query for fetching all records from email_log")
	public void validateEMailLog(String list) throws InterruptedException{
		LOGGER.info("Flag is "+ TestConfig.getMailTestingFlag());
		String flag = TestConfig.getMailTestingFlag();
		if (flag.equalsIgnoreCase("Y")){
			Thread.sleep(2000);
			new HashSet<String>();
			new HashMap<String, List<String>>();
			//this.getemail_log("select * from `"+TestConfig.getClient()+"_log`.`email_logs` where TIMESTAMPDIFF(MINUTE,sent_dts,NOW()) < 10;", list);
			this.getEmail_Log("select * from `"+TestConfig.getClient()+"_log`.`email_logs`;", list);
		}
	}

	/**
	 * @return
	 * This method return totp number from mail
	 * Written by Rajesh patil
	 *
	 */
	public String getOneTimePassword() {
		ResultSet rs = null;
		try {
			DBConnection db = new DBConnection();
			LOGGER.info("DB Connection estabilshed");
			rs = db.executeSelectQuery("select * from `"+TestConfig.getClient()+"_log`.`email_logs` where TIMESTAMPDIFF(MINUTE,sent_dts,NOW()) < 10;");
			while (rs.next()) {
				String totp = null;
				String message = null;
				if (rs.getString(4).contains("two-factor authentication"))
				{
					message = rs.getString(5);
					LOGGER.info("Two Factor Authentication Mail is "+message);
					int firstIndex = message.lastIndexOf("authentication is:");
					totp = message.substring(firstIndex+19,firstIndex+28).trim().replaceAll("\\s", "");
					LOGGER.info("Two Factor Authentication code found in mail is "+totp);
					return totp;
				}
				else {
					LOGGER.info("Mail for Two factor authentication could not found");
				}
			}
		}
		catch (Exception e) {
			LOGGER.info("Exception found in getOneTimePassword () for Two Factor Authentication which is:"+e);
		}
		return null;
	}
}