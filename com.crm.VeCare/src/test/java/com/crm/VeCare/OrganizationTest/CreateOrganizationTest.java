package com.crm.VeCare.OrganizationTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.crm.VeCare.GenericLibrary.BaseClass;
import com.crm.VeCare.GenericLibrary.Fileutility;
import com.crm.VeCare.GenericLibrary.JavaUtility;
import com.crm.VeCare.GenericLibrary.ListenerImplementation;
import com.crm.VeCare.GenericLibrary.SeleniumUtility;

import ObjectRepository.HomePage;
import ObjectRepository.OrganizationPage;
@Listeners(ListenerImplementation.class)
public class CreateOrganizationTest extends BaseClass {

	@Test
	public void createorg() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.getOrgelement().click();
		OrganizationPage op=new OrganizationPage(driver);
		op.getPlusicon().click();
		Fileutility f=new Fileutility();
		String name = f.readDataFromExcelStringValue("OrganizationData", 2, 1);
		JavaUtility jutil=new JavaUtility();
		int number = jutil.generateRandom(20);
		op.getOrgname().sendKeys(name+number);
		op.getPhoneno().sendKeys("9876543210");
		String email = f.readDataFromExcelStringValue("OrganizationData", 2, 3);
		op.getEmailid().sendKeys(email);
		WebElement address = op.getIndustrydrop();
		
		String type = f.readDataFromExcelStringValue("OrganizationData", 2, 11);
		SeleniumUtility sutil=new SeleniumUtility();
		sutil.selectbyVisibletext(address, type);
		String billaddress = f.readDataFromExcelStringValue("OrganizationData", 2, 4);
		op.getBilladdress().sendKeys(billaddress);
		String shipadress = f.readDataFromExcelStringValue("OrganizationData", 2, 5);
		op.getShippadrress().sendKeys(shipadress);
		String city = f.readDataFromExcelStringValue("OrganizationData", 2, 7);
		op.getBillcity().sendKeys(city);
		String shipcity = f.readDataFromExcelStringValue("OrganizationData", 2, 9);
		op.getShipcity().sendKeys(shipcity);
		String billstate = f.readDataFromExcelStringValue("OrganizationData", 2, 6);
		op.getBillstate().sendKeys(billstate);
	String shipstate = f.readDataFromExcelStringValue("OrganizationData", 2, 8);
		op.getShpstate().sendKeys(shipstate);
		String billcountry = f.readDataFromExcelStringValue("OrganizationData", 2, 12);
	op.getBillcountry().sendKeys(billcountry);
	String shipcountry = f.readDataFromExcelStringValue("OrganizationData", 2, 13);
	op.getShipcountry().sendKeys(shipcountry);
	String esp = f.readDataFromExcelStringValue("OrganizationData", 2, 10);
		op.getDesp().sendKeys(esp);
		op.getSavebtn().click();
//		 String Actualorgname = driver.findElement(By.xpath("//span[text()='[ ACC2 ] "+name+" -  Organization Information']")).getText();
//		String expectedresult = "[ ACC2 ] Infosys - Organization Information";
//		SoftAssert s=new SoftAssert();
//		s.assertEquals(Actualorgname, expectedresult);
//		s.assertAll();
		 
	}
}
