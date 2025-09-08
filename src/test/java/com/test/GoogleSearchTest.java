package com.test;

import org.testng.annotations.Test;

import com.utils.ActionKeywords;
import com.utils.ExcelUtils;

public class GoogleSearchTest {

	@Test(invocationCount = 5)
	public void runKeywordTest() throws Exception {
		// Load Excel sheet
		ExcelUtils.loadExcel("src/test/resources/KeyworDrivenTestCases.xlsx", "Sheet1");

		int rowCount = ExcelUtils.getRowCount();

		for (int i = 1; i <= rowCount; i++) {
			String keyword = ExcelUtils.getCellData(i, 1).toLowerCase();
			String locatorType = ExcelUtils.getCellData(i, 2);
			String locatorValue = ExcelUtils.getCellData(i, 3);
			String testData = ExcelUtils.getCellData(i, 4);

			switch (keyword) {
			case "openbrowser":
				ActionKeywords.openBrowser(testData);
				break;
			case "navigate":
				ActionKeywords.navigate(testData);
				break;
			case "entertext":
				ActionKeywords.enterText(locatorType, locatorValue, testData);
				break;
			case "click":
				ActionKeywords.click(locatorType, locatorValue);
				break;
			case "closebrowser":
				ActionKeywords.closeBrowser();
				break;
			default:
				System.out.println("Unknown keyword: " + keyword);
			}
		}
	}
}
