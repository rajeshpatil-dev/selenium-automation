package com.givingforce.automation.util;

import java.net.URISyntaxException;

import org.apache.commons.configuration2.INIConfiguration;
import org.apache.commons.configuration2.builder.FileBasedConfigurationBuilder;
import org.apache.commons.configuration2.builder.fluent.Parameters;
import org.apache.commons.configuration2.ex.ConfigurationException;
import org.apache.commons.configuration2.tree.DefaultExpressionEngine;
import org.apache.commons.configuration2.tree.DefaultExpressionEngineSymbols;
import org.apache.commons.configuration2.tree.NodeNameMatchers;

public class TestConfig {

    private static INIConfiguration config = new INIConfiguration();

    static {
        try {
            DefaultExpressionEngine engine = new DefaultExpressionEngine(DefaultExpressionEngineSymbols.DEFAULT_SYMBOLS,
                    NodeNameMatchers.EQUALS_IGNORE_CASE);

            Parameters params = new Parameters();
            FileBasedConfigurationBuilder<INIConfiguration> builder = new FileBasedConfigurationBuilder<INIConfiguration>(
                    INIConfiguration.class);
            builder.configure(
                    params.hierarchical().setFile(Util.getResourceAsFile("/config.ini")).setExpressionEngine(engine));
            config = builder.getConfiguration();

        } catch (ConfigurationException e) {
            e.printStackTrace();
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {

        String section = System.getProperty("client.name");

        if (config.containsKey(section + "." + key)) {
            return config.getString(section + "." + key);
        } else if (config.containsKey("default." + key)) {
            return config.getString("default." + key);
        } else {
            System.err.println("Default");
            return config.getString(key);
        }

    }

    public static String getClient() {

        return System.getProperty("client.name");

    }

    public static void checkSetup() {
        if (System.getProperty("client.name") == null || System.getProperty("driver") == null) {
            System.err.println("*******************************************************************");
            System.err.println("ERROR: Missing system properties 'client.name' and 'driver'");
            System.err.println("USAGE EXAMPLE: mvn clean test -D client.name='barclays' -D driver='chrome'");
            System.err.println("*******************************************************************");
            System.setProperty("client.name", "barclays");
            System.setProperty("driver", "chrome");
        }

    }

    public static String getSource() {
        return TestConfig.getProperty("source");
    }

    public static String getDriver() {
        return System.getProperty("driver");
    }

    public static String getAccessibilityFlag() {
        System.out.println("flag" + System.getProperty("accessabilityFlag"));
        return TestConfig.getProperty("accessabilityFlag");
    }

    public static String getMailTestingFlag() {
        return TestConfig.getProperty("email_testing");
    }

    public static String getCssCoverageFlag() {
        System.out.println("flag" + System.getProperty("cssCoverageFlag"));
        return TestConfig.getProperty("cssCoverageFlag");
    }
}
