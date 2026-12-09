package com.givingforce.automation.util;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.apache.log4j.Logger;
import org.openqa.selenium.InvalidArgumentException;

import com.givingforce.automation.BaseTest;

/**This Class is read Global settings from
 * database or from properties file.
 * Based on instance all data will be load in globalsettings.
 * @author rajeshpatil
 */

public class GlobalSettings  {
	private Logger LOGGER = Logger.getLogger(GlobalSettings.class);
	private static GlobalSettings instance;
	private Map<ClientSettings, String> mapClientSettings = new HashMap<ClientSettings, String>();
	private Map<CoreSettings, String> mapCoreSettings = new HashMap<CoreSettings, String>();

	private Map<String, String> coreSettings = new HashMap<String, String>();
	private Map<String, String> clientSettings = new HashMap<String, String>();
	private static String currentPropertySet;

	public static String SOURCE_DB = "DB";
	public static String SOURCE_PROP = "PROP";

	private GlobalSettings() {
		String source = TestConfig.getSource(), clientInstanceName = TestConfig.getClient();
		if (source.equals(GlobalSettings.SOURCE_DB)) {
			LOGGER.info("In Global Settings Source Found is "+SOURCE_DB);
			loadFromDb(clientInstanceName);
		} else if (source.equals(GlobalSettings.SOURCE_PROP)) {
			LOGGER.info("In Global Settings Source Found is "+SOURCE_PROP);
			loadFromProperty();
		}
	}

	private void loadFromProperty() {
		currentPropertySet=BaseTest.getPropertyFileName();
		coreSettings =  readFromProperty(System.getProperty("user.dir")+"/src/main/resources/configs/Core_Client_Settings.properties");
		clientSettings = readFromProperty(System.getProperty("user.dir")+"/src/main/resources/configs/"+ BaseTest.getPropertyFileName()+".properties");
	}

	private Map<String, String> readFromProperty(String propFile) {
		Map<String, String> settings = new HashMap<String, String>();
		ReadProperties_File object = new ReadProperties_File();
		new HashMap<Integer, String>();
		Properties fileProp = object.ReadProperties_File(propFile);
		Set<Object> keys = fileProp.keySet();
		for (Object element : keys) {
			String key = (String) element;
			String value = (String) fileProp.get(key);
			settings.put(key, value);
		}
		return settings;
	}

	public static GlobalSettings getInstance() {
		if (instance == null) {
			synchronized (GlobalSettings.class) {
				instance = new GlobalSettings();
			}
		}else{
			if(TestConfig.getSource().equalsIgnoreCase(GlobalSettings.SOURCE_PROP)&&!currentPropertySet.equals(BaseTest.getPropertyFileName())){
				instance = new GlobalSettings();
			}
		}

		return instance;
	}

	public String getSetting(String key) {
		if (clientSettings.containsKey(key)) {
			LOGGER.info("In Global Settings: In getSetting(), Client Settings key found and return "+clientSettings.get(key));
			return clientSettings.get(key);
		}
		else if (coreSettings.containsKey(key)) {
			LOGGER.info("In Global Settings: In getSetting(), Global Settings key found and return "+coreSettings.get(key));
			return coreSettings.get(key);
		}
		else {
			LOGGER.error("In Global Settings: In getSetting(), Found exception so Global setting [" + key + "] not found");
			throw new IllegalArgumentException("Global setting [" + key + "] not found");
		}
	}

	private void loadFromDb(String clientInstanceName) {
		LOGGER.info("In Global Settings: In loadFromDb() :DB is loading");
		coreSettings = readFromDB(null);
		clientSettings = readFromDB(clientInstanceName);
	}

	private Map<String, String> readFromDB(String clientInstanceName) {
		String strSQL = "";
		DBConnection dbCon = new DBConnection();
		if (clientInstanceName != null) {
			strSQL = "Select * from " + clientInstanceName + ".global_settings";
		} else {
			strSQL = "Select * from core.core_global_settings";
		}
		LOGGER.info("In Global Settings: In readFromDB(), query is  : "+strSQL);
		Map<String, String> settings = new HashMap<String, String>();
		try {
			;
			ResultSet rs = dbCon.executeSelectQuery(strSQL);
			settings = resultSetToMap(rs);
			rs.close();
			dbCon.disconnectdb();
			LOGGER.info("In Global Settings: In readFromDB(), DB is disconnected");
		} catch (SQLException e) {
			dbCon.disconnectdb();
			LOGGER.error("In Global Settings: In readFromDB(), exception occur as : "+e);
		}
		return settings;
	}

	private Map<String, String> resultSetToMap(ResultSet rs) {
		Map<String, String> settings = new HashMap<String, String>();
		try {
			while (rs.next()) {
				settings.put(rs.getString("Setting_name"), rs.getString("value"));
				LOGGER.info("In Global Settings: In resultSetToMap(), Setting is : + "+rs.getString("Setting_name")+" , Value is : "+rs.getString("value"));
			}
		} catch (SQLException e) {
			LOGGER.error("In Global Settings: In resultSetToMap(), exception occur as : "+e);
		}
		return settings;
	}

	public String getClientSetting(ClientSettings clientSetting) {
		return mapClientSettings.get(clientSetting);
	}

	public String[] getSetofClientSetting(ClientSettings clientSetting) {
		return mapClientSettings.get(clientSetting).split(",");
	}

	public String getCoreSetting(CoreSettings coreSetting) {
		return mapCoreSettings.get(coreSetting);
	}

	public String[] getSetofCoreSetting(CoreSettings coreSetting) {
		return mapCoreSettings.get(coreSetting).split(",");
	}

	public GlobalSettings getinstance() {
		if (instance == null) {
			instance = new GlobalSettings() {
			};
		}
		return instance;

	}
}