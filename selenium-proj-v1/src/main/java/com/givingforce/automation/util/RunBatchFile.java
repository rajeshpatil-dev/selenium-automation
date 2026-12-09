package com.givingforce.automation.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.concurrent.TimeUnit;

public class RunBatchFile {
    // public static void main(String[] args)
    public void runBatch(String command) {
        RunBatchFile obj = new RunBatchFile();
        // in mac oxs
        // String command = "ping -c 3 " + domainName;
        // String output = obj.executeCommand(command);
        obj.executeCommand(command);
        return;
    }

    private String executeCommand(String command) {
        StringBuilder output = new StringBuilder();
        Process p;
        try {
            p = Runtime.getRuntime().exec(command);
            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
            p.waitFor(20, TimeUnit.SECONDS);
            if (p.exitValue() == 0) {
                System.out.println("Program Exit Successfully");
            } else {
                System.out.println("An Error Occured");
            }
            String line = "";
            while ((line = reader.readLine()) != null) {
                output.append(line + "\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return output.toString();
    }

    public void clearCache() {
        try {
            String[] command = { "cmd.exe", "/C", "Start", "D:/automation_data/cacheclear.sh" };
            Process run = Runtime.getRuntime().exec(command);
        } catch (Exception e) {
            System.out.println("Exceptio in clearCache() method");
        }
    }
    public void executeCron() {
    	try {
    	 String[] command = { "cmd.exe", "/C", "Start", "D:\\Givingforce\\git-repo\\qa-automation\\selenium-proj-v1\\cron.sh" };
    	  Process run = Runtime.getRuntime().exec(command);
    	}catch(Exception e) {
    		System.out.println("Exceptio in executeCron() method");
    	}
    }
public void killChromeProcesses(){
	try {
		String[] command = { "cmd.exe", "/C", "Start","taskkill /F /IM chrome.exe /T"};
		String[] command1 = { "cmd.exe", "/C", "Start","taskkill /F /IM chromedriver.exe /T"};
		Process run = Runtime.getRuntime().exec(command);
		Process run1 = Runtime.getRuntime().exec(command1);
	}catch(Exception e) {
		System.out.println("Exceptio in executeCron() method");
	}
}
}
