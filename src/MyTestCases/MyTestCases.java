package MyTestCases;

import java.sql.Driver;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyTestCases extends MyData {

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	JavascriptExecutor js = (JavascriptExecutor) driver;

	@BeforeTest

	public void mySetup() {

		beforeTestSetup();

	}

	@Test
	public void test() throws InterruptedException {

		wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//*[normalize-space()='تابع بالموقع العام، دولار']")))
				.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@data-testid='change_language']"))).click();

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='tab-flights']"))).click();

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Origin']"))).sendKeys(city);

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Destination']")))
				.sendKeys(city2);
		
		Thread.sleep(2000);
		try {
			WebElement cookieRoot = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("usercentrics-root")));

			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement closeButton = (WebElement) js.executeScript(
					"return arguments[0].shadowRoot.querySelector('button[data-testid=\"uc-close-button\"]');",
					cookieRoot);

			closeButton.click();
			System.out.println("تم الضغط على زر إغلاق نافذة الكوكيز بنجاح.");

			Thread.sleep(500);
		} catch (Exception e) {
			System.out.println("لم تظهر نافذة الكوكيز أو زر الإغلاق غير متاح حالياً.");
		}
		
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//input[@id='testIdPickerPrefix__DatePicker__DepartureDate']")))
				.click();
		Thread.sleep(2000);

		String targetDayAttribute = "2027-02-01";
		String targetDayAttribute2 = "2027-02-28";
		boolean isMonthFound = false;

		while (!isMonthFound) {
			boolean dayOrigin = driver
					.findElements(By.xpath("//button[@data-testid='FlightSearchCalendar__" + targetDayAttribute + "']"))
					.size() > 0;

			if (dayOrigin) {
				isMonthFound = true;
			} else {
				WebElement nextMonthArrow = wait.until(
						ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Go to next month']")));
				nextMonthArrow.click();

				Thread.sleep(250);
			}

		
		System.out.println("وصلنا للشهر المطلوب، جاري تحديد التواريخ...");

		WebElement dayOrigin2 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[@data-testid='FlightSearchCalendar__" + targetDayAttribute + "']")));
		dayOrigin2.click();

		WebElement dayDestination = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[@data-testid='FlightSearchCalendar__" + targetDayAttribute2 + "']")));
		dayDestination.click();

		System.out.println("تم تحديد تاريخ الذهاب والعودة بنجاح!");
		
		wait.until(ExpectedConditions.elementToBeClickable(By.id("FlightHome__PassengerField"))).click();
		
		WebElement cabinMenu =driver.findElement(By.id("FlightHome__Passengers__CabinMenu"));
		List<WebElement> cabinlist =cabinMenu.findElements(By.tagName("label"));
		System.out.println(cabinlist.size());
		cabinlist.get(2).click();
		
		Thread.sleep(3000);
		
		wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='FlightHome__SearchButton']"))).click();
		
		
	}
	
	
	
	
}}