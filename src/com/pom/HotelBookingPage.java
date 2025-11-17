package com.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base_Concept.BaseClass;

public class HotelBookingPage extends BaseClass{
	
	public HotelBookingPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "first_name")
	private WebElement firstName;
	@FindBy(name = "last_name")
	private WebElement lastName;
	@FindBy(name = "address")
	private WebElement addresss;
	@FindBy(name = "cc_num")
	private WebElement creditCardNo;
	@FindBy(id = "cc_type")
	private WebElement CardType;
	@FindBy(id = "cc_exp_month")
	private WebElement expiryMonth;
	@FindBy(id = "cc_exp_year")
	private WebElement expiryYear;
	@FindBy(id = "cc_cvv")
	private WebElement cvvNo;
	@FindBy(name = "book_now")
	private WebElement submit;
	
	public WebElement getSubmit() {
		return submit;
	}
	public WebElement getFirstName() {
		return firstName;
	}
	public WebElement getLastName() {
		return lastName;
	}
	public WebElement getAddresss() {
		return addresss;
	}
	public WebElement getCreditCardNo() {
		return creditCardNo;
	}
	public WebElement getCardType() {
		return CardType;
	}
	public WebElement getExpiryMonth() {
		return expiryMonth;
	}
	public WebElement getExpiryYear() {
		return expiryYear;
	}
	public WebElement getCvvNo() {
		return cvvNo;
	}
	
	

}
