import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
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

WebUI.openBrowser(null)

WebUI.navigateToUrl('https://pisd-b.vercel.app/login?tab=log-activity')

WebUI.setText(findTestObject('TC06 Memastikan Data Sumber Tidak Berubah saat Log Activity Dilihat/input_nameandima.co.id'), 
    'dellarosa@andima.co.id')

WebUI.setEncryptedText(findTestObject('TC06 Memastikan Data Sumber Tidak Berubah saat Log Activity Dilihat/input_'), 'u19km5q2Y1jwgD7+j9EDpw==')

WebUI.click(findTestObject('TC06 Memastikan Data Sumber Tidak Berubah saat Log Activity Dilihat/button_MASUK'))

WebUI.rightClick(findTestObject('TC06 Memastikan Data Sumber Tidak Berubah saat Log Activity Dilihat/div_Angela DellarosaInformation TechnologyAD'))

WebUI.assertElementPresent(findTestObject('TC06 Memastikan Data Sumber Tidak Berubah saat Log Activity Dilihat/div_Angela DellarosaInformation TechnologyAD'), 
    0)

WebUI.click(findTestObject('TC06 Memastikan Data Sumber Tidak Berubah saat Log Activity Dilihat/div_ITInformation Security ManagementManajemen k'))

WebUI.delay(5)

WebUI.rightClick(findTestObject('TC06 Memastikan Data Sumber Tidak Berubah saat Log Activity Dilihat/button_Buka profil pengguna'))

WebUI.assertElementPresent(findTestObject('TC06 Memastikan Data Sumber Tidak Berubah saat Log Activity Dilihat/button_Buka profil pengguna'), 
    0)

WebUI.click(findTestObject('TC06 Memastikan Data Sumber Tidak Berubah saat Log Activity Dilihat/button_Riwayat Aktivitas'))

WebUI.delay(10)

WebUI.rightClick(findTestObject('TC06 Memastikan Data Sumber Tidak Berubah saat Log Activity Dilihat/td_ADAngela Dellarosa'))

WebUI.delay(3)

WebUI.assertElementPresent(findTestObject('TC06 Memastikan Data Sumber Tidak Berubah saat Log Activity Dilihat/td_ADAngela Dellarosa'), 
    0)

