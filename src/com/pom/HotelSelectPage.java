package com.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base_Concept.BaseClass;

public class HotelSelectPage extends BaseClass {

	public HotelSelectPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "radiobutton_0")
	private WebElement select;
	@FindBy(id = "continue")
	private WebElement continuePage;
	public WebElement getSelect() {
		return select;
	}
	public WebElement getContinuePage() {
		return continuePage;
	}
	
	
}
