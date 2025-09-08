package com.test;

import org.testng.annotations.Test;
import com.utils.ExcelUtils;
import com.utils.GmailActionKeywords;

public class GmailLoginTest {

		    @Test
		    public void testGmailLogin() throws Exception {
		    	    ExcelUtils.loadExcel("src/test/resources/TestCases.xlsx", "Sheet1");

		    	    int rowCount = ExcelUtils.getRowCount();

		    		for (int i = 1; i <= rowCount; i++) {
		    			String keyword = ExcelUtils.getCellData(i, 0).toLowerCase();
		    			String locatorType = ExcelUtils.getCellData(i, 2);
		    			String locatorValue = ExcelUtils.getCellData(i, 3);
		    			String testData = ExcelUtils.getCellData(i, 4);

		    	        switch (keyword) {
		    	            case "openbrowser":
		    	                GmailActionKeywords.openBrowser(testData);
		    	                break;
		    	            case "navigate":
		    	                GmailActionKeywords.navigate(testData);
		    	                break;
		    	            case "click on sign in button":
		    	                GmailActionKeywords.clickSignIn();
		    	                break;
		    	            case "enteremail":
		    	                GmailActionKeywords.enterEmail(testData);
		    	                break;
		    	            case "click":
		    	                GmailActionKeywords.clickEmailNext();  // If you want dynamic click
		    	                break;
		    	            case "enterpassword":
		    	                GmailActionKeywords.enterPassword(testData);
		    	                break;
		    	            case "closebrowser":
		    	                GmailActionKeywords.closeBrowser();
		    	                break;
		    	            default:
		    	                System.out.println("Unknown keyword: " + keyword);
		    	        }
		    	    }

		    	    ExcelUtils.closeWorkbook();
		    	}
}
