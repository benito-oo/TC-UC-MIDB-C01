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

WebUI.setText(findTestObject('TC17 Memfilter Log Activity Berdasarkan Rentang Tanggal/input_nameandima.co.id'), 'griselda@andima.co.id')

WebUI.setEncryptedText(findTestObject('TC17 Memfilter Log Activity Berdasarkan Rentang Tanggal/input_'), 'Pa/uc61YZ+UCgmL/AVnGFg==')

WebUI.click(findTestObject('TC17 Memfilter Log Activity Berdasarkan Rentang Tanggal/button_MASUK'))

WebUI.click(findTestObject('TC17 Memfilter Log Activity Berdasarkan Rentang Tanggal/div_ITInformation Security ManagementManajemen k'))

WebUI.click(findTestObject('TC17 Memfilter Log Activity Berdasarkan Rentang Tanggal/button_Riwayat Aktivitas'))

WebUI.delay(8)

WebUI.click(findTestObject('TC17 Memfilter Log Activity Berdasarkan Rentang Tanggal/button_activity-start-date'))

WebUI.click(findTestObject('TC17 Memfilter Log Activity Berdasarkan Rentang Tanggal/button_activity-start-date-day-2026-12-03'))

WebUI.delay(3)

WebUI.click(findTestObject('TC17 Memfilter Log Activity Berdasarkan Rentang Tanggal/rect_rect'))

WebUI.click(findTestObject('TC17 Memfilter Log Activity Berdasarkan Rentang Tanggal/button_activity-end-date-day-2026-12-04'))

WebUI.delay(3)

WebUI.click(findTestObject('TC17 Memfilter Log Activity Berdasarkan Rentang Tanggal/td_ADAngela Dellarosa'))

WebUI.rightClick(findTestObject('TC17 Memfilter Log Activity Berdasarkan Rentang Tanggal/p_42 sesuai filter tanggal 03_12_2026  04_12_20'))

WebUI.assertElementPresent(findTestObject('TC17 Memfilter Log Activity Berdasarkan Rentang Tanggal/p_42 sesuai filter tanggal 03_12_2026  04_12_20'), 
    0)

