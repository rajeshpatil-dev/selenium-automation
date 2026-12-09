package com.givingforce.automation.util;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.apache.log4j.Logger;

import com.givingforce.automation.BaseTest;

/**This Class is read formfield settings from
 * database or from properties file.
 * Based on instance all data will be load in formfields.
 * @author rajeshpatil
 */
public class FormFieldSettings{
	private Logger LOGGER = Logger.getLogger(FormFieldSettings.class);
	private static FormFieldSettings instance;
	private static String currentPropertySet;
	Map<String, List<String>> formFields = new HashMap<String, List<String>>();
	Map<String, String> FieldValidations = new HashMap<String, String>();
	Map<String, List<String>> settings = new HashMap<String, List<String>>();
	public static String SOURCE_DB = "DB";
	public static String SOURCE_PROP = "PROP";

	private FormFieldSettings() {
		String source = TestConfig.getSource(), clientInstanceName = TestConfig.getClient();
		if (source.equals(FormFieldSettings.SOURCE_DB)) {
			LOGGER.info("In FormField Settings Source Found is "+SOURCE_DB);
			loadFromDb(clientInstanceName);
		} else if (source.equals(FormFieldSettings.SOURCE_PROP)) {
			LOGGER.info("In FormField Settings Source Found is "+SOURCE_PROP);
			loadFromProperty();
		}
	}

	public String getSetting(String key,String form) {
		LOGGER.info("In FormField Settings: getSetting() return "+formFields.get(key+","+form));
		return formFields.get(key+","+form).get(0);
	}

	public String getValidation(String key,String form) {
		LOGGER.info("In FormField Validation: getValidation() return "+formFields.get(key+","+form));
		return formFields.get(key+","+form).get(1);
	}

	private void loadFromProperty() {
		String formFieldPropertyFile = System.getProperty("user.dir")+"/src/main/resources/configs/"+ BaseTest.getFormFieldPropertyFileName()+".properties";
		LOGGER.info("In FormField Settings: loadFromProperty(), FormFieldPropertyFile is  "+formFieldPropertyFile);
		currentPropertySet=BaseTest.getFormFieldPropertyFileName();
		formFields = readFromProperty(formFieldPropertyFile);
	}
	private void loadFromDb(String clientInstanceName) {
		LOGGER.info("In FormField Settings: loadFromDb(), cleint instanace is  "+clientInstanceName);
		formFields = readFromDB(clientInstanceName);
	}
	private Map<String, List<String>> readFromDB(String clientInstanceName){
		Map<String, List<String>> formFieldsSettings = new HashMap<>();
		try{
			String query = null;
			if (clientInstanceName != null) {
				query = "select f.field_id, cf.field_name,fd.form_key, f.status, f.skip_validation from "+ clientInstanceName +".form_field_subset f Join core.core_form_field_superset cf on cf.field_id = f.field_id Join core.core_form_details fd on fd.form_id = cf.form_id;";
				LOGGER.info("In FormField Settings: readFromDB(), Query executed is  "+query);
			}
			ResultSet rs = null;
			DBConnection db;
			try {
				db = new DBConnection();
				rs = db.executeSelectQuery(query);
				while (rs.next()) {
					List<String> value = new ArrayList<String>();
					LOGGER.info("Key Value in DB "+rs.getString(2)+","+ rs.getString(3));
					value.add(rs.getString(4));
					LOGGER.info("First Value in DB "+rs.getString(4));
					value.add(rs.getString(5));
					LOGGER.info("Second Value in DB "+rs.getString(5));
					formFieldsSettings.put(rs.getString(2)+","+ rs.getString(3),value);
				}
				rs.close();
				db.disconnectdb();
				LOGGER.info("In FormField Settings: readFromDB(), DB disconnected");
			} catch (Exception e) {
				LOGGER.error("In FormField Settings: readFromDB(), get exception as: ,"+e);
			}
		}
		catch( Exception e){
			LOGGER.error("In FormField Settings: readFromDB(), get exception as: ,"+e);
		}
		return formFieldsSettings;
	}

	private Map<String, List<String>> readFromProperty(String propFile) {

		new HashMap<String, String>();
		try {
			LOGGER.info("In FormField Settings: Property file in readFromProperty() is ,"+propFile);

			ReadProperties_File object = new ReadProperties_File();
			new HashMap<Integer, String>();
			Properties fileProp = object.ReadProperties_File(propFile);
			Set<Object> keys = fileProp.keySet();
			for (Object element : keys) {
				List<String> value = new ArrayList<String>();
				String key = (String) element;
				String value1 = (String) fileProp.get(key);
				LOGGER.info("In FormField Settings:"+value1);
				value.add(value1.split(" ")[0]);
				LOGGER.info(value1.split(" ")[0]);
				value.add(value1.split(" ")[1]);
				LOGGER.info(value1.split(" ")[1]);
				settings.put(key, value);
				//settings.getOrDefault(key, value);
				LOGGER.info("In FormField Settings: In readFromProperty() Key value in Property file is , Key : "+key+", value : "+value);
			}
		} catch (Exception e) {
			LOGGER.error("In FormField Settings: readFromProperty(), get exception as: ,"+e);
		}
		return settings;
	}

	public static FormFieldSettings getInstance() {
		if (instance == null) {
			synchronized (FormFieldSettings.class) {
				instance = new FormFieldSettings();
			}
		}else{
			if(TestConfig.getSource().equalsIgnoreCase(FormFieldSettings.SOURCE_PROP)&&!currentPropertySet.equals(BaseTest.getFormFieldPropertyFileName())){
				instance = new FormFieldSettings();
			}
		}
		return instance;
	}

}