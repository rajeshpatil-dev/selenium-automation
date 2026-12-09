package com.givingforce.automation.util;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.phantomjs.PhantomJSDriver;
import org.openqa.selenium.phantomjs.PhantomJSDriverService;
import org.openqa.selenium.remote.DesiredCapabilities;

public class Util {

    public static File getResourceAsFile(String fileName) throws URISyntaxException {
        URI configFile = Util.class.getResource(fileName).toURI();
        return new File(configFile);
    }

    public static Object[][] loadTestData(String fileName) throws IOException {
        try {
            // File excelFile = Util.getResourceAsFile(fileName);
            // ExcelReader excelReader = new ExcelReader(excelFile);
            ExcelReader excelReader = new ExcelReader("//Users/rajeshpatil/Downloads/4810_TestData.xls");
            int rowCount = excelReader.getRowCount("Sheet1");

            Object[][] data = new Object[rowCount - 1][1];
            for (int i = 1; i < excelReader.getRowCount("Sheet1"); i++) {
                Map<String, String> dataMap = new HashMap<String, String>();
                for (int j = 0; j < excelReader.getColumnCount("Sheet1", 0); j++) {
                    dataMap.put(excelReader.getCellStringData("Sheet1", 0, j),
                            excelReader.getCellStringData("Sheet1", i, j));
                }
                data[i - 1][0] = dataMap;
            }
            return data;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static Object[][] getTestData(String excelPath) {
        try {

            System.out.println("Excel path is " + excelPath);
            ExcelReader excelReader = new ExcelReader(excelPath);
            int rowCount = excelReader.getRowCount("Sheet1");
            // System.out.println("Excel row are"+rowCount);
            Object[][] data = new Object[rowCount - 1][1];
            for (int i = 1; i < excelReader.getRowCount("Sheet1"); i++) {
                Map<String, String> dataMap = new HashMap<String, String>();
                for (int j = 0; j < excelReader.getColumnCount("Sheet1", 0); j++) {
                    dataMap.put(excelReader.getCellStringData("Sheet1", 0, j),
                            excelReader.getCellStringData("Sheet1", i, j));
                }
                data[i - 1][0] = dataMap;
            }
            return data;
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void generateEnvFile() throws IOException {
        // String timeStamp = new SimpleDateFormat("yyyy_MM_dd").format(new
        // Date());

        // String basePath = "" + timeStamp + pathSeparator +
        // System.getenv("client.name") + pathSeparator +
        // System.getenv("driver");

        // String envText = "<qa:environment
        // xmlns:qa=\"urn:model.commons.qatools.yandex.ru\">"+
        // "<id>2a54c4d7-7d79-4615-b80d-ffc1107016a1</id>" +
        // "<name>Allure Report </name>" +
        // "<parameter>" +
        // "<name>Browser</name>" +
        // "<key> " +
        // "</key>" +
        // "<value>Chrome</value>" +
        // "</parameter>" +
        // "<parameter>" +
        // "<name>Test stand</name>" +
        // "<key>my.properties.url</key>" +
        // "<value>britishgas.givingforce.local</value>" +
        // "</parameter>" +
        // "</qa:environment>" ;

        String pathSeparator = System.getProperty("path.separator");
        String clientName = System.getenv("client.name");
        String browserName = System.getenv("driver");

        String fileText = "<qa:environment xmlns:qa=\"urn:model.commons.qatools.yandex.ru\">"
                + "<id>2a54c4d7-7d79-4615-b80d-ffc1107016a1</id>" + "<name>Allure Report</name>" + "<parameter>"
                + "<name>Browser</name>" + "<key>my.properties.browser</key>" + "<value>Chrome</value>" + "</parameter>"
                + "<parameter>" + "<name>Site</name> " + "<key>my.properties.url</key>"
                + "<value>britishgas.givingforce.local</value>" + "</parameter>" + "</qa:environment>";

        String path = "E:\\gf projects\\qa_automation\\selenium-proj-v1" + pathSeparator + fileText + pathSeparator
                + "environment.xml";

        File f = new File(path);
        f.getParentFile().mkdirs();
        f.createNewFile();
    }

    public static void allureScreenshot() throws IOException {

        String clientName = System.getenv("client.name");
        String browserName = System.getenv("driver");

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate localDate = LocalDate.now();
        System.out.println(dtf.format(localDate)); // 2017/7/26

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setJavascriptEnabled(true);
        caps.setCapability("takesScreenshot", true);
        caps.setCapability(PhantomJSDriverService.PHANTOMJS_EXECUTABLE_PATH_PROPERTY,
                "C:\\Program Files\\phantomjs-2.1.1-windows\\bin\\phantomjs.exe");

        WebDriver driver = new PhantomJSDriver(caps);
        driver.get("http://www.google.com");

        File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(scrFile, new File("E:\\screenshots\\sample.png"), true);

        // driver.quit();
    }

}
