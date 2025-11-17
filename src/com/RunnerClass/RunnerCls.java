package com.RunnerClass;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.Base_Concept.BaseClass;
import com.pom.HotelBookingPage;
import com.pom.HotelSelectPage;
import com.pom.LoginPage;
import com.pom.SearchHotelPage;

public class RunnerCls extends BaseClass {
	
	
	@BeforeTest

	public void SetUp() {
		
		launchingBrowser("Chrome");
		launchingUrl("http://adactinhotelapp.com/");
	
	}
	@Test(priority = 1)
	public void LoginPage() {
		
		LoginPage lp=new LoginPage();
		
		sendKey(lp.getUserName(),"amirtha29");
		sendKey(lp.getPass(), "M140NL");
		clickingValue(lp.getLogin());
	}
	@Test(priority = 2)

	public void DetailsPage() {
		SearchHotelPage shp=new SearchHotelPage();
		
		selectByIndex(shp.getLocation(),4);
		selectByValue(shp.getHotel(), "Hotel Sunshine");
		selectByVisibleText(shp.getRoomtype(), "Deluxe");
		selectByVisibleText(shp.getRoomnumber(), "4 - Four");
		sendKey(shp.getCheckInDate(), "07/11/2025");
		sendKey(shp.getCheckOutDate(), "08/11/2025");
		selectByVisibleText(shp.getAdultPerRoom(), "2 - Two");
		selectByVisibleText(shp.getChildPerRoom(), "1 - One");
		clickingValue(shp.getSearch());
		
	}
	@Test(priority = 3)
	public void selectPage() {
		HotelSelectPage hsp=new HotelSelectPage();
		clickingValue(hsp.getSelect());
		clickingValue(hsp.getContinuePage());
		
		
	}
	@Test(priority = 4)
	public void bookAHotelPage() {
		HotelBookingPage hbp=new HotelBookingPage();
		sendKey(hbp.getFirstName(), "Amirtha");
		sendKey(hbp.getLastName(), "A");
		sendKey(hbp.getAddresss(), "chennai");
		sendKey(hbp.getCreditCardNo(), "0123456789101112");
		selectByVisibleText(hbp.getCardType(), "VISA");
		selectByVisibleText(hbp.getExpiryMonth(), "March");
		selectByVisibleText(hbp.getExpiryYear(), "2027");
		sendKey(hbp.getCvvNo(), "001");
		clickingValue(hbp.getSubmit());
	}
	@AfterTest
	public void terminating() {
		close();
	}

}
