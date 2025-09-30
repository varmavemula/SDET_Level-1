package com.SDETL1StockData.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class StockHomePage {
	private WebDriver driver;
	
	
	//modal
	@FindBy(xpath = "//*[@role=\"dialog\"]")
	private WebElement modal;

	//Close button for modal
	@FindBy(xpath = "//*[@role=\"dialog\"]/div/div/div/button")
	private WebElement modalCloseBtn;
	
    // PageFactory locators
    @FindBy(xpath = "//*[@class=\"input-group get-quote-search\"]/div/div/input") 
    private WebElement searchBox;
    
    //check the searchlist
    @FindBy(xpath="//*[@class=\"autocompleteList\"]/p[@class=\"line1\"]/span[2]")
    private WebElement searchListFirstItem;

    @FindBy(xpath = "//*[@title=\"Search\"]") 
    private WebElement searchButton;

    @FindBy(xpath = "//*[@id=\"quoteName\"]/span") 
    private WebElement resultTitle;

    // Constructor
    public StockHomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Actions
    
 // Handle modal safely
    public void closeModalIfPresent() {
        try {
            if (modal.isDisplayed()) {
            	//System.out.println("Modal is displayed.");
                modalCloseBtn.click();
            }
        } catch (Exception e) {
            // Modal not present, ignore
        }
    }
    
    public void searchStock(String stockName) {
        searchBox.clear();
        searchBox.sendKeys(stockName);
        Actions a = new Actions(driver);
        a.moveToElement(searchListFirstItem).click().perform();
        
        
    }
    
    public void closeModal() {
    	modalCloseBtn.click();
    }

    public String getStockTitle() {
        return resultTitle.getText();
    }
}