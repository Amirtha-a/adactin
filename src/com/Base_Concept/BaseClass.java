package com.Base_Concept;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {
	
	public static WebDriver driver;
	
	public void launchingBrowser(String browser) {
		
		if(browser.equalsIgnoreCase("chrome")) {
			
			driver =new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		else if (browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		driver.manage().window().maximize();
	}
	
	public void launchingUrl(String url) {
		
		driver.get(url);
	}
	public void findElement(By Locator) {
		driver.findElement(Locator);
	}
	public void sendKey(WebElement ele,String value) {
		
		ele.sendKeys(value);
	}
	public void clickingValue(WebElement element) {
		
		element.click();
	}
	public static void TakeScreenShot(String name) throws IOException {
		TakesScreenshot ts=(TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination=new File("C:\\Users\\AMIRTHA\\eclipse-workspace\\Adactin Website Testing\\Images"+name+".png");
		FileHandler.copy(source, destination);
		
	}
	public static void implicitwait(int second) {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(second));
	}
	
	public static Select DropDown(WebElement ele) {
		
		Select s=new Select(ele);
		return s;
	}
	
	public static void selectByIndex(WebElement ele,int index) {
		DropDown(ele).selectByIndex(index);
	
	}
	public static void selectByValue(WebElement ele,String value) {
		DropDown(ele).selectByValue(value);
	}
	public static void selectByVisibleText(WebElement ele,String value) {
		DropDown(ele).selectByVisibleText(value);
		
	}
	public static void deselectByIndex(WebElement ele,int index) {
		DropDown(ele).selectByIndex(index);
	
	}
	public static void deselectByValue(WebElement ele,String value) {
		DropDown(ele).selectByValue(value);
	}
	public static void deselectByVisibleText(WebElement ele,String value) {
		DropDown(ele).selectByVisibleText(value);
	}
	public static void getAllSelectedOption(WebElement ele) {
		List<WebElement> li=DropDown(ele).getAllSelectedOptions();
		for (WebElement list:li) {
			System.out.println(list.getText());
		}
	}
	public static void getFirstSelectedOption(WebElement ele) {
		
		WebElement firstSelectedOption = DropDown(ele).getFirstSelectedOption();
		System.out.println(firstSelectedOption.getText());
	}
	public static JavascriptExecutor JavaScriptObject() {
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		return js;
	}
	public static void ScrollDownUsingJs() {
		
		JavaScriptObject().executeScript("window.scrollBy(0,300);");
	}
	public static void ScrollIntoViewUsingJs(WebElement ele) {
		JavaScriptObject().executeScript("argument[0].ScrollIntoView();",ele);
	}
	public static void clickingUsingJs() {
		
		JavaScriptObject().executeScript("argument[0].click();");
	}
	
	public void close() {
		
		driver.close();
	}
	public void quit() {
		driver.quit();
	}

}
