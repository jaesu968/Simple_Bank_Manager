package org.hyperskill.simplebankmanager

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // The user's current account balance. 
    // We use a Double to represent currency with decimal points.
    var currentBalance: Double = 100.0

    // A map that stores currency exchange rates. 
    // The outer key is the source currency (e.g., "EUR"), 
    // and the inner map contains the target currency and its rate.
    private val defaultMap: Map<String, Map<String, Double>> = mapOf(
        "EUR" to mapOf(
            "GBP" to 0.5,
            "USD" to 2.0
        ),
        "GBP" to mapOf(
            "EUR" to 2.0,
            "USD" to 4.0
        ),
        "USD" to mapOf(
            "EUR" to 0.5,
            "GBP" to 0.25
        )
    )

    // The active exchange map that fragments will use.
    // It starts with default values but can be updated from the Intent.
    var exchangeMap: Map<String, Map<String, Double>> = defaultMap

    // Information about available bills.
    // Key: Billing code (e.g., "ELEC")
    // Triple: (Bill Name, Bill Code, Bill Amount)
    val defaultBillInfoMap = mapOf(
        "ELEC" to Triple("Electricity", "ELEC", 45.0),
        "GAS" to Triple("Gas", "GAS", 20.0),
        "WTR" to Triple("Water", "WTR", 25.5)
    )

    // The active bill info map that PayBillsFragment will use.
    var activeBillInfoMap: Map<String, Triple<String, String, Double>> = defaultBillInfoMap

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Set the layout for the activity (defined in activity_main.xml)
        setContentView(R.layout.activity_main)

        // Fragments can access this Activity's properties to share data.
        
        // Retrieve the balance from the Intent extras if provided, otherwise use 100.0.
        currentBalance = intent?.extras?.getDouble("balance", 100.0) ?: 100.0

        // Retrieve the custom exchange map from the Intent if provided by tests.
        @Suppress("DEPRECATION", "UNCHECKED_CAST")
        val mapFromIntent = intent?.extras
            ?.getSerializable("exchangeMap") as? Map<String, Map<String, Double>>

        // Update the active exchange map.
        exchangeMap = mapFromIntent ?: defaultMap

        // Retrieve the custom bill info map from the Intent if provided by tests.
        @Suppress("DEPRECATION", "UNCHECKED_CAST")
        val billInfoMap = intent?.extras
            ?.getSerializable("billInfo") as? Map<String, Triple<String, String, Double>>

        // Update the active bill info map.
        activeBillInfoMap = billInfoMap ?: defaultBillInfoMap
    }
}
