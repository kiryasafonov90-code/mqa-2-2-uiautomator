package ru.netology.testing.uiautomator

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith


const val MODEL_PACKAGE = "ru.netology.testing.uiautomator"

const val TIMEOUT = 10000L

@RunWith(AndroidJUnit4::class)
class ChangeTextTest {

    private lateinit var device: UiDevice
    private val textToSet = "Netology"

    @Before
    fun beforeEachTest() {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        device.pressHome()
        val context = ApplicationProvider.getApplicationContext<Context>()
        val intent = requireNotNull(context.packageManager.getLaunchIntentForPackage(MODEL_PACKAGE))
        intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK or
            android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK)
        context.startActivity(intent)
        element("userInput")
    }

    private fun element(id: String) =
        requireNotNull(device.wait(Until.findObject(By.res(MODEL_PACKAGE, id)), TIMEOUT)) {
            "Не найден элемент $id за $TIMEOUT мс"
        }

    @Test
    fun testChangeText() {
        element("userInput").text = textToSet
        element("buttonChange").click()
        assertEquals(textToSet, element("textToBeChanged").text)
    }

    @Test
    fun testBlankInputKeepsText() {
        val original = element("textToBeChanged").text
        for (input in listOf("", "   ")) {
            element("userInput").text = input
            element("buttonChange").click()
            device.waitForIdle()
            assertEquals("Длина ввода: ${input.length}", original, element("textToBeChanged").text)
        }
    }

    @Test
    fun testTextInNewActivity() {
        element("userInput").text = textToSet
        element("buttonActivity").click()
        assertEquals(textToSet, element("text").text)
    }
}
