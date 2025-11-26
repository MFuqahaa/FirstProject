package SignUpTest;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SignupLoginTest {
	
	WebDriver driver = new ChromeDriver();

	
	String Website = "https://automationexercise.com/";
	String Name = "Mohammad Fuqahaa";
	String Email = "m.fuqahaa@outlook.com";
	String PassWord = "123456789";
	String FirstName = "Mohammad";
	String LastName = "Fuqaha";
	String Company = "Horus Delivery Service";
	String Adress1 = "UAE-AlAin";
	String Adress2 = "ALjahli";
	String State = "kirla";
	String City = "Mombay";
	String Zipcode = "1234";
	String MobileNumber="0544583883";
	
	@BeforeTest
	public void MySetup() {
		
		driver.get(Website);
		driver.manage().window().maximize();
		
	}
	

	@Test(priority = 1)
	public void SignUp() {
		
		driver.navigate().to("https://automationexercise.com/login");
		
		WebElement SignUpNameField = driver.findElement(By.name("name"));
		SignUpNameField.sendKeys(Name);
		
		WebElement EmailField = driver.findElement(By.cssSelector("input[data-qa='signup-email']"));
		EmailField.sendKeys(Email);
		
		WebElement SignUpButton = driver.findElement(By.cssSelector("button[data-qa='signup-button']"));
		SignUpButton.click();
		
		WebElement GenderOption = driver.findElement(By.id("id_gender1"));
		GenderOption.click();
		
		WebElement PawssrordField = driver.findElement(By.id("password"));
		PawssrordField.sendKeys(PassWord);
		
		WebElement DayOfBirth = driver.findElement(By.id("days"));				
		Select SelectDay = new Select(DayOfBirth);
		SelectDay.selectByValue("15");
		
		
		WebElement MothOfBirth = driver.findElement(By.id("months"));
		Select SelectMonth = new Select(MothOfBirth);
		SelectMonth.selectByValue("7");
		
		
		WebElement YearOfBirth = driver.findElement(By.id("years"));
		Select SelectYear = new Select(YearOfBirth);
		SelectYear.selectByValue("1994");
		

		WebElement checkbox1 = driver.findElement(By.id("newsletter"));
		checkbox1.click();
		
		WebElement checkbox2 = driver.findElement(By.name("optin"));
		checkbox2.click();
		
		WebElement FirstNameField = driver.findElement(By.name("first_name"));
		FirstNameField.sendKeys(FirstName);
		
		WebElement LastNameField = driver.findElement(By.name("last_name"));
		LastNameField.sendKeys(LastName);
		
		WebElement CompanyField = driver.findElement(By.name("company"));
		CompanyField.sendKeys(Company);
		
		WebElement Adress1Field = driver.findElement(By.name("address1"));
		Adress1Field.sendKeys(Adress1);
		
		WebElement Adress2Field = driver.findElement(By.name("address2"));
		Adress2Field.sendKeys(Adress2);
		
		WebElement CountryOption = driver.findElement(By.id("country"));
		Select SelcetCounty = new Select(CountryOption);
		SelcetCounty.selectByValue("United States");
		
		WebElement StateField = driver.findElement(By.id("state"));
		StateField.sendKeys(State);
		
		WebElement CityField = driver.findElement(By.id("city"));
		CityField.sendKeys(City);
		
		WebElement ZipCodeField = driver.findElement(By.id("zipcode"));
		ZipCodeField.sendKeys(Zipcode);
		
		WebElement MobileNumberField = driver.findElement(By.id("mobile_number"));
		MobileNumberField.sendKeys(MobileNumber);
		
		WebElement CreateAccountButton = driver.findElement(By.cssSelector("button[data-qa=\"create-account\"]"));
		CreateAccountButton.click();
		
		WebElement Continue = driver.findElement(By.xpath("/html/body/section/div/div/div/div/a"));
		Continue.click();

		WebElement LogOut = driver.findElement(By.linkText("Logout"));
		LogOut.click();
	}

	@Test(priority = 2)
	public void login() {
		
		driver.navigate().to("https://automationexercise.com/login");
		
		WebElement EmailLoginField = driver.findElement(By.cssSelector("input[data-qa=\"login-email\"]"));
		EmailLoginField.sendKeys(Email);
		
		WebElement PassWordLoginField = driver.findElement(By.cssSelector("input[data-qa=\"login-password\"]"));
		PassWordLoginField.sendKeys(PassWord);
		
		WebElement LoginBottom = driver.findElement(By.cssSelector("button[data-qa=\"login-button\"]"));
		LoginBottom.click();
	}
	
	@Test(priority = 3)
	public void Delete() {
		WebElement DeleteAcount = driver.findElement(By.linkText("Delete Account"));
		DeleteAcount.click();
	}
	
	@AfterTest
	public void Close() {
		
		WebElement Continue = driver.findElement(By.linkText("Continue"));
		Continue.click();		
	}
}