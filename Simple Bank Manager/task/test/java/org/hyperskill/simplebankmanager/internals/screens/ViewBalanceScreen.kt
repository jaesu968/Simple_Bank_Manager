package org.hyperskill.simplebankmanager.internals.screens

import android.widget.TextView
import androidx.activity.ComponentActivity
import org.hyperskill.simplebankmanager.internals.SimpleBankManagerUnitTest
import org.junit.Assert.assertEquals

// version 1.5
class ViewBalanceScreen<T : ComponentActivity>(test: SimpleBankManagerUnitTest<T>) {

    val viewBalanceLabelTextView: TextView = with(test) {
        val idString = "viewBalanceLabelTextView"
        activity.findViewByString<TextView>(idString).apply {
            assertText(idString, "balance:")
        }
    }
    val viewBalanceShowBalanceTextView: TextView = with(test) {
        activity.findViewByString("viewBalanceAmountTextView")
    }

    fun assertBalanceAmountDisplay(expectedBalance: String, caseDescription: String = "") {
        val actualBalance = viewBalanceShowBalanceTextView.text.toString()
        val message = "Wrong balance on viewBalanceAmountTextView, $caseDescription"
        assertEquals(message, expectedBalance, actualBalance)
    }
}
