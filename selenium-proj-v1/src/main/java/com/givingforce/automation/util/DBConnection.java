package com.givingforce.automation.util;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.log4j.Logger;
import org.testng.SkipException;

import ru.yandex.qatools.allure.annotations.Step;

/**
 *
 */
public class DBConnection {

    private Logger LOGGER = Logger.getLogger(DBConnection.class);
    String url = "jdbc:mysql://" + TestConfig.getProperty("dbHost") + ":3381";
    String driver = "com.mysql.jdbc.Driver";

    String userName = TestConfig.getProperty("dbUserName");
    String password = TestConfig.getProperty("dbpassword");
    String dbName = TestConfig.getProperty("dbName");

    Connection conn = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    Statement st = null;

    public DBConnection() {
        connectdb();
    }

    public void connectdb() {
        try {
            Class.forName(driver).newInstance();
            conn = DriverManager.getConnection(url, userName, password);
            LOGGER.info("DB Name is " + dbName);
            LOGGER.info("User Name is " + userName);
            LOGGER.info("Password is " + password);
            LOGGER.info("Url is " + url);

        } catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException e) {
            LOGGER.error("Could not established DB Connection, exception is " + e);
            // Assert.fail();
            throw new SkipException("Could not established DB Connection");
            // e.printStackTrace();
        }
    }

    public void updateCoreGlobalSetting(String value, String column) throws Exception {
        try {
            String query = "UPDATE core.core_global_settings SET value=? WHERE setting_name=?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, column);
            stmt.setString(2, value);
            int ps = stmt.executeUpdate();
            LOGGER.info("update core global setting in DB");
            LOGGER.info(ps);
        } catch (Exception e) {
            LOGGER.error("Could not update core Global Settings in DB Connection, exception is " + e);
            this.disconnectdb();
        }
    }

    public void updateClientGlobalSetting(String DatabaseName, String value, String column) throws Exception {
        try {
            String query = "UPDATE " + DatabaseName + ".global_settings SET value=? WHERE setting_name=?";
            LOGGER.info("DB Name in loop is " + DatabaseName);
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, column);
            stmt.setString(2, value);
            int ps = stmt.executeUpdate();
            LOGGER.info("update client global setting in DB");
            LOGGER.info(ps);
        } catch (Exception e) {
            LOGGER.error("Could not update core Client Settings in DB Connection, exception is " + e);
            this.disconnectdb();
        }
    }

    public void executeCronQuery(String cronID) throws Exception {
        try {
            String query = "UPDATE core.core_crons SET STATUS ='1',next_run_dts = '0000-00-00 00:00:00',last_run_dts ='0000-00-00 00:00:00' WHERE core_cron_id = ?";

            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, cronID);
            int ps = stmt.executeUpdate();
            LOGGER.info("Executed update query in DB");
            LOGGER.info(ps);
        } catch (Exception e) {
            LOGGER.error("Could not exuected cron query in DB Connection, exception is " + e);
            this.disconnectdb();
        }
    }

    public String getClientSettingValue(String settingName) throws Exception {
        String[] arr = null;
        String flag = null;
        try {

            String query = "select value from barclays.`global_settings` where setting_name =?";

            conn.prepareStatement(query);
            st = conn.createStatement();
            rs = pstmt.executeQuery();

            while (rs.next()) {
                String em = rs.getString("value");
                arr = em.split("\n");
                for (String element : arr) {
                    LOGGER.info(element);
                }
                flag = Arrays.toString(arr);
                LOGGER.info("Executed select query in DB");
                LOGGER.info(rs);

            }
        } catch (Exception e) {
            LOGGER.error("Could not executed Client Setting query in DB Connection, exception is " + e);
            this.disconnectdb();
            return flag;
        }
        return flag;
    }

    public ResultSet executeSelectQuery(String query) throws SQLException {

        try {

            PreparedStatement pstmt = conn.prepareStatement(query);
            // PreparedStatement pstmt = conn.prepareStatement("select status
            // from barclays.form_field_subset where field_id in (SELECT
            // field_id from core.core_form_field_superset where (field_name =
            // 'skills-and-training' and form_id =3));");
            // PreparedStatement pstmt = conn.prepareStatement("select * from
            // barclays.vol_opportunity WHERE `contact_email` = ? and
            // contact_tel= ?;");
            st = conn.createStatement();
            /*
             * pstmt.setString(1, "deveshr@covelix.com"); pstmt.setString(2,
             * "9890487129");
             */
            rs = pstmt.executeQuery();

            /*
             * while (rs.next()) { //LOGGER.info(rs.getString(5) + "-----" +
             * rs.getString(4) + "-----" + rs.getString(3)); LOGGER.info
             * (rs.getString(1)+" this is result from db"); }
             */
            // checking if ResultSet is empty
            /*
             * if (!rs.next() ) { LOGGER.info("ResultSet in empty");
             * this.disconnectdb(); }
             */
            return rs;
        } catch (Exception e) {
            LOGGER.error("Could not executed select query in DB Connection, exception is " + e);
            e.printStackTrace();
            this.disconnectdb();
            return null;
        }
    }

    // @AfterTest
    public void disconnectdb() {
        try {
            if (rs != null) {
                rs.close();
            }

            if (pstmt != null) {
                pstmt.close();
            }

            if ((conn != null) && (!conn.isClosed())) {
                conn.close();
            }
        } catch (SQLException e1) {
            LOGGER.error("Could not Disconnected DB Connection, exception is " + e1);
            e1.printStackTrace();
        }

    }

    public void updateClientFormFieldSettings(String DatabaseName, String ColumnName, String FormName, String Status,
            String Validation) {
        try {
            // String query ="UPDATE core.core_global_settings SET value=? WHERE
            // setting_name=?";
            String query = "UPDATE " + DatabaseName
                    + ".form_field_subset SET status = ? , skip_validation = ? where field_id in (SELECT  field_id FROM core.core_form_field_superset  WHERE field_name = ? and form_id = (SELECT form_id FROM core.core_form_details WHERE form_key = ?))";
            LOGGER.info("Column name is " + ColumnName);
            LOGGER.info("FormName name is " + FormName);
            LOGGER.info("Status name is " + Status);
            LOGGER.info("Validation name is " + Validation);
            LOGGER.info("Query is " + query);
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, Status);
            stmt.setString(2, Validation);
            stmt.setString(3, ColumnName);
            stmt.setString(4, FormName);
            int ps = stmt.executeUpdate();
            LOGGER.info("update form field setting in DB");
            LOGGER.info(ps);
        } catch (Exception e) {
            // LOGGER.info("Could not execute query");
            // Assert.fail("Could not execute query"+e.getMessage());
            // throw new SkipException("Could not execute query")
            e.printStackTrace();
            this.disconnectdb();
        }
    }

    public void executeUpdateQuery(String query) {
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            int ps = stmt.executeUpdate();
            LOGGER.info(ps);
        } catch (Exception e) {
            LOGGER.error("Could not update execute query, exception is " + e);
            this.disconnectdb();
        }
    }

    /*
     * This method is to run the db script to Update charity reference No
     */
    @Step("Execute Database scripts to Update Charity Reference No")
    public void executeDbScriptToUpdateCharityRef(int charityId, int dataSourceId, int refNo) {
        String query = " INSERT IGNORE INTO core.core_charity_client_reference (`charity_id`, `datasource_id`, `client_reference`) VALUES (?,?,?)";
        LOGGER.info(query);
        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, charityId);
            pstmt.setInt(2, dataSourceId);
            pstmt.setInt(3, refNo);
            int ps = pstmt.executeUpdate();
            LOGGER.info(ps);
        } catch (SQLException e) {
            LOGGER.error("Could not insert  query, exception is " + e.getMessage());
        }
    }

    /*
     * This method is to used delete charity reference no from
     * core_charity_client_ref_no
     */
    @Step("Execute Database scripts to Delete Charity Reference No")
    public void executeScriptsToDeleteCharityRef(int charityId, int dataSourceId) {
        String query = "delete from core.core_charity_client_reference where `charity_id`=? And  `datasource_id`=?";
        LOGGER.info(query);
        PreparedStatement pstmt = null;
        try {
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, charityId);
            pstmt.setInt(2, dataSourceId);
            int ps = pstmt.executeUpdate();
            LOGGER.info(ps);
        } catch (SQLException e) {
            LOGGER.error("Could not execute delete  query, exception is " + e.getMessage());
        }
    }

    public void executeScriptsToUpdatePayrollInstruction() {
        String query = " UPDATE bigco.`payroll_instructions` SET `status`='I'";
        LOGGER.info(query);
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            int ps = stmt.executeUpdate();
            LOGGER.info(ps);
        } catch (SQLException e) {
            LOGGER.error("Could not execute update query, exception is" + e.getMessage());
        }
    }

    @Step("Execute Database scripts to Get Vg Application Count")
    public String executescriptToGetVgApplicationCount() {
        String query = "select count(`vg_id`) from `" + TestConfig.getClient() + "`.`vg_applications`;";
        LOGGER.info(query);
        ResultSet rs;
        String noOfApp = null;
        try {
            PreparedStatement ps = conn.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                int count = rs.getInt(1);
                LOGGER.info("Total Applications" + count);
                noOfApp = Integer.toString(count);
            }
        } catch (SQLException e) {
            LOGGER.error("Could not execute update query, exception is" + e.getMessage());
        }
        return noOfApp;
    }

    /**
     * This Method is used to delete or empty email log table.
     */
    public boolean executeScriptToDeleteTableRecord(String query) {
        LOGGER.info("In executeScriptToDeleteEmailLog() method");
        boolean flag = false;
        LOGGER.info(query);
        PreparedStatement pstmt = null;
        try {
            pstmt = conn.prepareStatement(query);
            int ps = pstmt.executeUpdate();
            LOGGER.info("Query Exuectuion result " + ps);
            flag = true;
        } catch (SQLException e) {
            LOGGER.error("Could not execute delete  query, exception is " + e.getMessage());
            flag = false;
        }
        return flag;
    }

    public Map<String, List<String>> readFromDB1(String clientInstanceName) {
        Map<String, List<String>> formFieldsSettings = new HashMap<>();
        try {
            String query = null;
            if (clientInstanceName != null) {
                query = "select f.field_id, cf.field_name,fd.form_key, f.status, f.skip_validation from "
                        + clientInstanceName
                        + ".form_field_subset f Join core.core_form_field_superset cf on cf.field_id = f.field_id LEFT Join core.core_form_details fd on cf.form_id =fd.form_id ;";
                LOGGER.info("In FormField Settings: readFromDB(), Query executed is  " + query);
            }
            ResultSet rs = null;
            DBConnection db;
            try {
                db = new DBConnection();
                rs = db.executeSelectQuery(query);
                while (rs.next()) {
                    List<String> value = new ArrayList<String>();
                    LOGGER.info("Key Value in DB " + rs.getString(2) + "," + rs.getString(3));
                    value.add(rs.getString(4));
                    LOGGER.info("First Value in DB " + rs.getString(4));
                    value.add(rs.getString(5));
                    LOGGER.info("Second Value in DB " + rs.getString(5));
                    formFieldsSettings.put(rs.getString(2) + "," + rs.getString(3), value);
                }
                rs.close();
                db.disconnectdb();
                LOGGER.info("In FormField Settings: readFromDB(), DB disconnected");
            } catch (Exception e) {
                LOGGER.error("In FormField Settings: readFromDB(), get exception as: ," + e);
            }
        } catch (Exception e) {
            LOGGER.error("In FormField Settings: readFromDB(), get exception as: ," + e);
        }
        return formFieldsSettings;
    }

    public void overWriteGlobalSettingFile(String clientInstance, String fileName) throws IOException {
        Map<String, String> settings = new HashMap<String, String>();
        File file = new File(fileName);
        settings = this.readFromDB(clientInstance);
        FileWriter fw = new FileWriter(file.getAbsoluteFile());
        BufferedWriter bw = new BufferedWriter(fw);
        for (Entry<String, String> entry : settings.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue() + "\n");
            bw.write(entry.getKey() + " = " + entry.getValue() + "\n");
        }
        bw.close();
    }

    public void overWriteFormFieldFile(String clientInstance, String fileName) throws IOException {
        Map<String, List<String>> map = new HashMap<>();
        File file = new File(fileName);
        map = this.readFromDB1(clientInstance);
        FileWriter fw = new FileWriter(file.getAbsoluteFile());
        BufferedWriter bw = new BufferedWriter(fw);
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            List<String> values = entry.getValue();
            Object[] arr = values.toArray();

            bw.write(entry.getKey() + " = " + arr[0] + " " + arr[1] + "\n");
        }
        bw.close();
    }

    public void executeScriptToUpdateSetting(String query) {
        LOGGER.info(query);
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            int ps = stmt.executeUpdate();
            LOGGER.info(ps);
        } catch (SQLException e) {
            LOGGER.error("Could not execute update query, exception is" + e.getMessage());
        }
    }

    public void updateVolApplicationStages(String refNo) {
        String query = "UPDATE `bigco`.`vol_applications` SET `stage`='5' WHERE  `reference_id`=?;";
        LOGGER.info(query);
        PreparedStatement stmt;
        try {
            stmt = conn.prepareStatement(query);
            stmt.setString(1, refNo);
            int ps = stmt.executeUpdate();
            LOGGER.info(ps);
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
        }

    }

    private Map<String, String> readFromDB(String clientInstanceName) {
        String strSQL = "";
        DBConnection dbCon = new DBConnection();
        if (clientInstanceName != null) {
            strSQL = "Select * from " + clientInstanceName + ".global_settings";
        } else {
            strSQL = "Select * from core.core_global_settings";
        }
        LOGGER.info("In Global Settings: In readFromDB(), query is  : " + strSQL);
        Map<String, String> settings = new HashMap<String, String>();
        try {
            ResultSet rs = dbCon.executeSelectQuery(strSQL);
            settings = resultSetToMap(rs);
            rs.close();
            dbCon.disconnectdb();
            LOGGER.info("In Global Settings: In readFromDB(), DB is disconnected");
        } catch (SQLException e) {
            dbCon.disconnectdb();
            LOGGER.error("In Global Settings: In readFromDB(), exception occur as : " + e);
        }
        return settings;
    }

    private Map<String, String> resultSetToMap(ResultSet rs) {
        Map<String, String> settings = new HashMap<String, String>();
        try {
            while (rs.next()) {
                settings.put(rs.getString("Setting_name"), rs.getString("value"));
                LOGGER.info("In Global Settings: In resultSetToMap(), Setting is : + " + rs.getString("Setting_name")
                        + " , Value is : " + rs.getString("value"));
            }
        } catch (SQLException e) {
            LOGGER.error("In Global Settings: In resultSetToMap(), exception occur as : " + e);
        }
        return settings;
    }

}
