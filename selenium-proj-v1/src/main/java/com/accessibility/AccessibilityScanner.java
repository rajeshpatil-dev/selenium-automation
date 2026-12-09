package com.accessibility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

import com.givingforce.automation.util.AccessabilityData;

public class AccessibilityScanner {

	private WebDriver driver;
	private JavascriptExecutor js;
	private Logger LOGGER = Logger.getLogger(AccessibilityScanner.class);
	private JsFactory jsFactory;
	int count = 0;

	public AccessibilityScanner(WebDriver driver) throws IOException {
		this.driver = driver;
		js = (JavascriptExecutor) driver;
		jsFactory = JsFactory.getInstance();

	}

	/* Run Accessability report by executing axe javascript */
	/* returns hashmap as accessability report */
	public Map<String, Object> runAccessibilityAudit() throws IOException {
		Map<String, Object> audit_report = new HashMap<String, Object>();
		js.executeScript(jsFactory.getAccessibility_content());
		String accessibility_tests = "var auditConfig = new axs.AuditConfiguration(); "
				+ "var results = axs.Audit.run(auditConfig);" + "var auditResults = axs.Audit.auditResults(results);"
				+ "var report = axs.Audit.createReport(results);return report";
		LOGGER.info("Accessability javascript" + accessibility_tests);
		String report = (String) js.executeScript(accessibility_tests);
		LOGGER.info("Report" + report);
		try {
			LOGGER.info(js.executeScript("$.active;"));
		} catch (WebDriverException e) {
			LOGGER.error("Exception is" + e.getMessage());
			js.executeScript(jsFactory.getJquery_content());
		}
		List<Result> errors = parseReport(report, "Error:");
		List<Result> warnings = parseReport(report, "warning:");
		decorateElements(errors, "red");
		decorateElements(warnings, "yellow");
		File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshot, new File(this.getPath()));
		LOGGER.info("Image path" + this.getPath());
		audit_report.put("error", errors);
		audit_report.put("path", this.getPath());
		audit_report.put("warning", warnings);
		audit_report.put("screenshot", screenshot);
		audit_report.put("plain_report", report);
		return audit_report;
	}

	private void decorateElements(List<Result> results, String color) {
		for (Result result : results) {
			List<String> locators = result.getElements();
			addBorder(locators, result.getRule(), color);
		}
	}

	public List<Result> parseReport(String report, String filter_on) {
		if (filter_on.toLowerCase().contains("error")) {
			filter_on = "Error:";
		} else if (filter_on.toLowerCase().contains("warning")) {
			filter_on = "Warning:";
		} else {
			throw new IllegalArgumentException("Currently only support filtering on Error: and Warning:");
		}
		if (report == null) {
			throw new NullPointerException("Report to parse cannot be null");
		}
		List<Result> parsed_result = new ArrayList<Result>();
		int start_error = report.indexOf(filter_on);
		while (start_error > 0) {
			Result result = new Result();
			int end = report.indexOf("\n\n", start_error);
			String error = report.substring(start_error + filter_on.length(), end).trim();
			result.setRule(error.substring(0, error.indexOf("\n")));
			String link = null;
			String[] locators;
			int element_start = error.indexOf("\n") + 1;
			String element;
			if (error.indexOf("See") > 0) {
				element = error.substring(element_start, error.indexOf("See"));
				link = error.substring(error.indexOf("See"));
			} else {
				element = error.substring(element_start);
			}
			locators = element.split("\n");
			result.setElements(Arrays.asList(locators));
			result.setUrl(link);
			parsed_result.add(result);
			start_error = report.indexOf(filter_on, end);
		}
		return parsed_result;
	}

	private void addBorder(List<String> locators, String rule, String color) {
		for (String locator : locators) {
			rule = "<p>" + rule + "</p>";
			String script = "$(\"" + locator + "\").css(\"border\",\"5px solid " + color + "\")";
			LOGGER.info(script);
			js.executeScript(script);
		}
	}

	/*
	 * Returns Accessability errors image path return type:string
	 */
	public String getPath() {
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		LOGGER.info("Timestamp" + timeStamp);
		String path = ("D:\\AccessblityErrors\\" + timeStamp + ".png");
		LOGGER.info("Image path" + path);
		return path;
	}

	public List<AccessabilityData> getAccessabilityErrorsAndwarnings(String urlName) {
		List<AccessabilityData> d = new ArrayList<AccessabilityData>();
		try {
			AccessibilityScanner scanner = new AccessibilityScanner(driver);
			Map<String, Object> audit_report = scanner.runAccessibilityAudit();
			StringBuilder sb = new StringBuilder();
			if (audit_report.containsKey("error")) {
				List<Result> errors = (List<Result>) audit_report.get("error");
				for (Result error : errors) {
					for (String s : error.getElements()) {
						sb.append(s);
					}
					count++;
					LOGGER.info("Type" + "errors");
					LOGGER.info("Rule" + error.getRule());
					LOGGER.info("URL" + error.getUrl());
					LOGGER.info("Elements" + error.getElements());
					LOGGER.info("Image Path" + this.getPath());
					AccessabilityData data = new AccessabilityData(count, "error", error.getRule(), error.getUrl(),
							sb.toString(), this.getPath(), urlName);
					d.add(data);
				}

			}
			if (audit_report.containsKey("warning")) {
				List<Result> warnings = (List<Result>) audit_report.get("warning");
				for (Result error : warnings) {
					for (String s : error.getElements()) {
						sb.append(s);
					}
					count++;
					LOGGER.info("Type" + "errors");
					LOGGER.info("Rule" + error.getRule());
					LOGGER.info("URL" + error.getUrl());
					LOGGER.info("Elements" + sb.toString());
					LOGGER.info("Image Path" + this.getPath());
					AccessabilityData data = new AccessabilityData(count, "warning", error.getRule(), error.getUrl(),
							sb.toString(), this.getPath(), urlName);
					d.add(data);
				}
			}

		} catch (IOException e) {
			LOGGER.error("Exception is " + e.getMessage());
		}
		return d;
	}

}
