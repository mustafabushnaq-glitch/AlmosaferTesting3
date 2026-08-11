package MyTestCases;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyData {

	WebDriver driver = new ChromeDriver();

	String mywebsite = "https://www.almosafer.com/ar";

	Random rand = new Random();

	String[] cities = { "Amman", "Cairo", "Tokyo", "Berlin", "Toronto", "Sydney", "Paris", "Rome", "Dubai",
			"Valencia" };
	String[] cities2 = { "Lisbon", "Seoul", "Madrid", "Oslo", "Chicago", "Bangkok", "Vienna", "Melbourne", "Prague",
			"Mexico City" };
 
	int randcity=rand.nextInt(cities.length);
	
	int randcity2=rand.nextInt(cities2.length);
	
	String city=cities[randcity];
	String city2=cities2[randcity2];

	
	public void beforeTestSetup() {

		driver.get(mywebsite);
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

}
