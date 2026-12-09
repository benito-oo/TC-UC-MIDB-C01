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

WebUI.setText(findTestObject('TC18 Mengisi Rentang Tanggal tanpa Menekan Apply/input_nameandima.co.id'), 'griselda@andima.co.id')

WebUI.setEncryptedText(findTestObject('TC18 Mengisi Rentang Tanggal tanpa Menekan Apply/input_'), 'Pa/uc61YZ+UCgmL/AVnGFg==')

WebUI.click(findTestObject('TC18 Mengisi Rentang Tanggal tanpa Menekan Apply/button_MASUK'))

WebUI.click(findTestObject('TC18 Mengisi Rentang Tanggal tanpa Menekan Apply/div_ITInformation Security ManagementManajemen k'))

WebUI.click(findTestObject('TC18 Mengisi Rentang Tanggal tanpa Menekan Apply/button_Riwayat Aktivitas'))

WebUI.click(findTestObject('TC18 Mengisi Rentang Tanggal tanpa Menekan Apply/button_activity-start-date'))

WebUI.click(findTestObject('TC18 Mengisi Rentang Tanggal tanpa Menekan Apply/button_activity-start-date-day-2026-12-02'))

WebUI.click(findTestObject('TC18 Mengisi Rentang Tanggal tanpa Menekan Apply/svg_lucide lucide-calendar-days h-4 w-4 shrink-0'))

WebUI.click(findTestObject('TC18 Mengisi Rentang Tanggal tanpa Menekan Apply/button_activity-end-date-day-2026-12-03'))

WebUI.rightClick(findTestObject('TC18 Mengisi Rentang Tanggal tanpa Menekan Apply/td_03 Des 2026, 22.40 WIB'))

WebUI.assertElementPresent(findTestObject('TC18 Mengisi Rentang Tanggal tanpa Menekan Apply/td_03 Des 2026, 22.40 WIB'), 0)

