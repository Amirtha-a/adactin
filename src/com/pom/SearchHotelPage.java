package com.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base_Concept.BaseClass;

public class SearchHotelPage extends BaseClass{
	public SearchHotelPage() {
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "location" )
	private WebElement location;
	@FindBy(id = "hotels")
	private WebElement hotel;
	@FindBy(id = "room_type")
	private WebElement roomtype;
	@FindBy(id = "room_nos")
	private WebElement roomnumber;
	@FindBy(id = "datepick_in")
	private WebElement CheckInDate;
	@FindBy(id = "datepick_out")
	private WebElement checkOutDate;
	@FindBy(id = "adult_room")
	private WebElement AdultPerRoom;
	@FindBy(id = "child_room")
	private WebElement ChildPerRoom;
	@FindBy(id = "Submit")
	private WebElement search;
	public WebElement getLocation() {
		return location;
	}
	public WebElement getHotel() {
		return hotel;
	}
	public WebElement getRoomtype() {
		return roomtype;
	}
	public WebElement getRoomnumber() {
		return roomnumber;
	}
	public WebElement getCheckInDate() {
		return CheckInDate;
	}
	public WebElement getCheckOutDate() {
		return checkOutDate;
	}
	public WebElement getAdultPerRoom() {
		return AdultPerRoom;
	}
	public WebElement getChildPerRoom() {
		return ChildPerRoom;
	}
	public WebElement getSearch() {
		return search;
	}
	

}
