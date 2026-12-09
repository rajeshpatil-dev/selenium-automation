/**
 *
 */
package com.givingforce.automation.util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Properties;

import com.givingforce.automation.BaseTest;

/**
 * @author rajeshpatil
 *
 */
public class ReadProperties_File  {

	public Properties ReadProperties_File(String file) //read properties file
	{
		Properties prop=new Properties();
		FileInputStream cp = null;
		try {
			cp = new FileInputStream(file);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			prop.load(cp);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return prop;
	}

	/*
	 * Reading Barclays client Properties
	 */

	String BarclaysfilePath = System.getProperty("user.dir")+"/src/main/resources/configs/Properties_File1.properties";
	Properties vanilla_prop = ReadProperties_File(BarclaysfilePath);
	public void updateBarclaysProperties() //update barclays properties file in DB
	{
		Enumeration em = vanilla_prop.keys();
		while(em.hasMoreElements()){
			String str = (String)em.nextElement();
			System.out.println(str);
			String dbname = "bigco";
			//System.out.println(str + ": " + p.get(str));
			DBConnection db = new DBConnection();
			try {

				db.updateClientGlobalSetting(dbname,str,vanilla_prop.getProperty(str));

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}}
	public String getBarclaysData(String Setting_Name) throws Exception // Method is reading data against setting in barclays table.
	{
		// Read value using the logical name as Key
		String data = vanilla_prop.getProperty(Setting_Name);
		if (data == null){
			data = core_prop.getProperty(Setting_Name);
		}
		return data;
	}

	String Activefile = System.getProperty("user.dir")+"/src/main/resources/configs/"+ BaseTest.getPropertyFileName()+".properties";
	Properties active_prop = ReadProperties_File(Activefile);

	public String getActiveGlobalSetting(String Setting_Name) throws Exception // Method is reading data against setting in barclays table.
	{
		// Read value using the logical name as Key
		System.out.println("Active File is " + Activefile);
		String data = active_prop.getProperty(Setting_Name);
		System.out.println("Data is "+data);
		if (data == null){
			data = core_prop.getProperty(Setting_Name);
		}
		return data;
	}


	String ActiveFormfieldfile = System.getProperty("user.dir")+"/src/main/resources/configs/"+ BaseTest.getFormFieldPropertyFileName()+".properties";
	Properties active_formfield = ReadProperties_File(ActiveFormfieldfile);

	public String getActiveFormFieldSetting(String FormField_Name) throws Exception // Method is reading data against setting in barclays table.
	{
		String form = null, status = null, validation = null;
		// Read value using the logical name as Key
		System.out.println("Active FormField File is " + ActiveFormfieldfile);
		String data = active_formfield.getProperty(FormField_Name,"ADMIN_MF_APP_APPLY A N");


		String[] value1 = data.split(" ");

		for (@SuppressWarnings("unused") String element : value1) {
			form = value1[0];
			status = value1[1];
			validation = value1[2];
		}
		System.out.println("FormField is "+data);
		System.out.println("FormField form name is "+ form);
		System.out.println("FormField Status name is "+ status);
		System.out.println("FormField Validation name is "+ validation);

		//		if (data == null){
		//			data = core_prop.getProperty(FormField_Name);
		//		}
		return data;
	}


	/*
	 * Reading Core client Properties
	 */
	String filePath =System.getProperty("user.dir")+"/src/main/resources/configs/Core_Client_Settings.properties";
	Properties core_prop= ReadProperties_File( filePath);
	public void updateCoreProperties() //update core properties file in DB
	{
		// System.out.println(p.getProperty("volunteering_type"));
		Enumeration em1 = core_prop.keys();
		while(em1.hasMoreElements()){
			String str = (String)em1.nextElement();
			//System.out.println(str + ": " + p.get(str));
			DBConnection db = new DBConnection();
			try {
				db.updateCoreGlobalSetting(str, core_prop.getProperty(str));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	public String getCoreData(String Setting_Name) throws Exception  // Method is reading data against setting in core table.
	{
		// Read value using the logical name as Key
		String data = core_prop.getProperty(Setting_Name);
		return data;
	}
}