import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

class CustomChromeSetupListener {

    @BeforeTestCase
    def beforeTestCase(TestCaseContext testCaseContext) {
        RunConfiguration.setWebDriverPreferencesProperty('args', [
            '--disable-save-password-bubble',
            '--disable-popup-blocking',
            '--disable-infobars',
            '--disable-notifications',
            '--no-default-browser-check',
            '--test-type',
            '--remote-debugging-pipe',
            '--no-first-run',
            '--password-store=basic',
            '--start-maximized',
			'--disable-features=AutofillServerCommunication,PasswordLeakDetection,AutofillKeyedPasswords,PasswordManagerOnboarding,PasswordImport,SafeBrowsing',
			'--disable-save-password-bubble',
			'--disable-extensions',
			'--user-data-dir=C:\\Temp\\NewChromeProfile'
        ])

        RunConfiguration.setWebDriverPreferencesProperty('prefs', [
            'credentials_enable_service': false,
            'profile.password_manager_enabled': false,
            'profile.default_content_setting_values.notifications': 2
        ])
    }

    @AfterTestCase
    def afterTestCase(TestCaseContext testCaseContext) {
        if (testCaseContext.getTestCaseStatus() == 'FAILED') {
            println "[INFO] Test Case FAILED → Closing browser..."
            try {
                WebUI.closeBrowser()
            } catch (Exception e) {
                println "[WARN] Browser already closed or failed to close."
            }
        }
    }
}
