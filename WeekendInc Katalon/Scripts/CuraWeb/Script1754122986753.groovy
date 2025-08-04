import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.WebDriver
import com.kms.katalon.core.webui.common.WebUiCommonHelper
import org.openqa.selenium.WebElement
import org.openqa.selenium.By
import java.util.Random

WebUI.openBrowser('https://katalon-demo-cura.herokuapp.com/')

// Login
WebUI.click(findTestObject('Page_CURA Healthcare/button_Make Appointment'))
WebUI.setText(findTestObject('Page_Login/input_Username'), 'John Doe')
WebUI.setText(findTestObject('Page_Login/input_Password'), 'ThisIsNotAPassword')
WebUI.click(findTestObject('Page_Login/button_Login'))
WebDriver driver = DriverFactory.getWebDriver()
driver.switchTo().activeElement().sendKeys(Keys.ENTER)
WebUI.verifyElementPresent(findTestObject('Page_Appointment/label_Appointment'), 10)

// Make Appointment
WebUI.selectOptionByValue(findTestObject('Page_Appointment/select_Facility'), 'Tokyo CURA Healthcare Center', false)
WebUI.check(findTestObject('Page_Appointment/checkbox_HospitalReadmission'))
List<WebElement> radioButtons = WebUiCommonHelper.findWebElements(
	findTestObject('Page_Appointment/radio_HealthcarePrograms'), 10)
if (radioButtons.size() > 0) {
	Random random = new Random()
	int randomIndex = random.nextInt(radioButtons.size())
	radioButtons[randomIndex].click()
    }

//WebUI.click(findTestObject('Page_Appointment/radio_HealthcarePrograms'))
WebUI.click(findTestObject('Page_Appointment/icon_calendar'))
TestObject parentObject = findTestObject('Page_Appointment/input_VisitDate')
List<WebElement> dates = WebUiCommonHelper.findWebElements(parentObject, 10)
if (!dates.isEmpty()) {
    WebElement randomDate = dates[new Random().nextInt(dates.size())]
    randomDate.click()
    } 

WebUI.setText(findTestObject('Page_Appointment/textarea_Comment'), 'Automated test appointment')
WebUI.click(findTestObject('Page_Appointment/button_BookAppointment'))

WebUI.verifyElementPresent(findTestObject('Page_Confirmation/label_Confirmation'), 10)
WebUI.verifyElementPresent(findTestObject('Page_Confirmation/info_VisitDate'), 10)

// Logout 
WebUI.click(findTestObject('Page_TopNav/button_Menu'))
WebUI.click(findTestObject('Page_TopNav/link_Logout'))

WebUI.verifyElementPresent(findTestObject('Page_CURA Healthcare/button_Make Appointment'), 10)
WebUI.closeBrowser()
