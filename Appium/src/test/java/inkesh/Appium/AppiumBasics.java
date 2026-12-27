package inkesh.Appium;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumBasics {
	
	@Test
	public void AppiumTest() throws MalformedURLException, URISyntaxException {
		
		//code to Start Appium Server
		//Appium code -> Appium Server -> Mobile
	
		AppiumDriverLocalService service = new AppiumServiceBuilder()
				.withAppiumJS(new File("//home//hp//.nvm//versions//node//v26.15.1//lib//node_modules//appium//build//lib//main.js"))
				.withIPAddress("127.0.0.1")
				.usingPort(4723)
				.build(); //Here we are building the appium local service
		
		service.start();
						
		UiAutomator2Options options = new UiAutomator2Options();
		
		options.setDeviceName("OnePlus CPH2423");
		options.setApp("//home//hp//Eclipse-Appium-Projects//Appium//src//test//java//resources//ApiDemos-debug.apk");
		
		
		//Android Driver, IOS Driver
		AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
		
		//Acutal Automation code
		//Locators - Xpath, id, accesibilityId, classname, androidUIAutomator
		
		driver.findElement(AppiumBy.accessibilityId("Preference")).click();
		
	
		
		driver.quit();
		service.stop();
		
	}
}
