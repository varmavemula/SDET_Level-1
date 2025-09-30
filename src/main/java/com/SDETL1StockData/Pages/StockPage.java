package com.SDETL1StockData.Pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StockPage {
	private WebDriverWait wait;
	
	
	@FindBy(xpath="//*[@id=\"priceinfo-scroll\"]//div[@class=\"blkbox-whitetxt\"]//span")
	private WebElement stockPrice;
	
	@FindBy(xpath="//*[@id='loadHistoricalData']")
	private WebElement historicDataTab;
	
	@FindBy(xpath="//*[@id='phld']")
	private WebElement phldTab;
	
	@FindBy(xpath="//*[@id=\"card1\"]")
	private WebElement Week52HistoricData;
	
	@FindBy(xpath="//*[@id=\"card1\"]//*[@id=\"data_52_week\"]")
	private WebElement Week52HistoricDataTableHeading;
	
	@FindBy(xpath="//*[@id=\"card1\"]//*[@class=\"card-body\"]//*[@class=\"card-table\"]//tr/th")
	private List<WebElement> Week52HistoricDataTableHeaders;
	
	@FindBy(xpath="//tr[@class='blacktopborder' or @class='graytopborder']")
	private List<WebElement> rows;
	
	
	public StockPage(WebDriver driver) {
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}
	
	//Actions
	//Get stockPrice
	public String getStockPrice() {
		System.out.println(stockPrice.getText());
		System.out.println("Stock Price");
		return wait.until(ExpectedConditions.visibilityOf(stockPrice)).getAttribute("textContent");
	}
	
	//Click the historic data tab on stockPage
	public void clickHistoricTab() {
		try{
			wait.until(ExpectedConditions.visibilityOf(historicDataTab));
			if(historicDataTab.isDisplayed()) {
				historicDataTab.click();
			}
		}
		catch(Exception e){
			System.out.println("Historic Data Tab is not present to click");
		}
		
	}
	
	public void clickPHLDTab() {
		try{
			wait.until(ExpectedConditions.visibilityOf(phldTab));
			if(phldTab.isDisplayed()) {
				phldTab.click();
			}
		}
		catch(Exception e){
			System.out.println("phld Tab is not present to click");
		}
	}

	public String getHistoricDataTableTitle() {
		try {
			wait.until(ExpectedConditions.visibilityOf(Week52HistoricDataTableHeading));
			if(Week52HistoricDataTableHeading.isDisplayed()) {
				return Week52HistoricDataTableHeading.getText();
			}
		}catch(Exception e) {
			
			System.out.println("Exception is occured: "+ e); 
			
		}
		return null;
		
		
		
		
	}

	public List<List<String>> getHDTableContent() {
		List<String> th = new ArrayList<>();
		List<List<String>> allRows = new ArrayList<>();
		for(WebElement i: Week52HistoricDataTableHeaders) {
			
			th.add(i.getText());
		}
		for(WebElement row: rows)
			 {
			    List<String> rowData = new ArrayList<>();
			    List<WebElement> cols = row.findElements(By.tagName("td"));
			    for (WebElement col : cols) {
			        rowData.add(col.getText());
			    }
			    allRows.add(rowData);
			}
			
	
		allRows.add(th);
		
		
		
		return allRows;
	}

	
	
	
	
	

}
