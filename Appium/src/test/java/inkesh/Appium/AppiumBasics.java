package inkesh.Appium;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class AppiumBasics extends BaseTest{
	
	@Test
	public void wifiSettingsName() {
		
		
		//Acutal Automation code
		//Locators - Xpath, id, accesibilityId, classname, androidUIAutomator
		
		driver.findElement(AppiumBy.accessibilityId("Preference")).click();
		

	}
}
