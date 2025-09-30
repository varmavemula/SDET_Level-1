package com.SDETL1StockData.Tests;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.SDETL1StockData.Base.BaseTest;
import com.SDETL1StockData.Pages.StockHomePage;
import com.SDETL1StockData.Pages.StockPage;
import com.SDETL1StockData.Utils.configReader;

public class StockPageTest extends BaseTest {
	private static final Logger log = LogManager.getLogger(StockPageTest.class);

	StockHomePage stockHomePage;
	StockPage stockPage;
	configReader config = new configReader();
	String stockName = config.getProperty("stockName"); //used in verifyStockSearch()
	String stockTitle;         //used in verifyStockSearch()

    @Test
    public void CloseModal() throws InterruptedException {
    	stockHomePage = new StockHomePage(driver);
    	log.info("Navigating to Homepage of stocks");
        // Close popup if it appears
        stockHomePage.closeModalIfPresent();
        log.info("Home Page Modal is closed");
        Thread.sleep(5000);
    }
    
    @Test
    public void verifyStocksearch() throws InterruptedException {
    	stockHomePage = new StockHomePage(driver);
    	stockHomePage.closeModalIfPresent();
//    	String stockName = "RCOM";
        stockHomePage.searchStock(stockName);
        log.info("Searching stock name is search input");
        stockTitle = "RELIANCE COMMUNICATIONS LIMITED";
        String result = stockHomePage.getStockTitle();
        log.info("Getting the title of stock");
        Assert.assertTrue(result.contains(stockTitle),
                "❌ Expected stock result to contain: " + stockTitle + " but found: " + result);
    }
    
    @Test
    public void verifyStockPrice() throws InterruptedException {
    	stockHomePage = new StockHomePage(driver);
    	stockPage = new StockPage(driver);
    	
    	stockHomePage.closeModalIfPresent();
//    	String stockName = "RCOM";
        stockHomePage.searchStock(stockName);
        
        String stockPrice = stockPage.getStockPrice();
        System.out.println("The current price of "+stockName+": "+stockPrice);
        log.info("The current price of "+ stockName+stockPrice);
        //Take Screenshot
        
        //check the historic data
        
    }
    
    
    @Test
    public void verifyHistoricData() throws InterruptedException {
    	stockHomePage = new StockHomePage(driver);
    	stockPage = new StockPage(driver);
    	
    	stockHomePage.closeModalIfPresent();
        stockHomePage.searchStock(stockName);
        
        stockPage.clickHistoricTab();
        stockPage.clickPHLDTab();
        String HDTableTitle = stockPage.getHistoricDataTableTitle();
        System.out.println(HDTableTitle + "of Stock "+ stockName);
        
        List<List<String>> HDTableContent = stockPage.getHDTableContent();
        
        for(int i=0;i<=5;i++){
        System.out.println(HDTableContent.get(i));
        
        //Take Screenshot
        
        //check the historic data
        
    }
    }
    
    
}