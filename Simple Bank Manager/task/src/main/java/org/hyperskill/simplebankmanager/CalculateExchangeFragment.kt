package org.hyperskill.simplebankmanager

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import java.util.Locale

class CalculateExchangeFragment : Fragment(R.layout.fragment_calculate_exchange) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Exchange rates are provided by MainActivity (default map or test-provided map).
        val exchangeMap = (requireActivity() as MainActivity).exchangeMap

        val calculateExchangeDisplay =
            view.findViewById<TextView>(R.id.calculateExchangeDisplayTextView)
        val fromCurrencySpinner = view.findViewById<Spinner>(R.id.calculateExchangeFromSpinner)
        val toCurrencySpinner = view.findViewById<Spinner>(R.id.calculateExchangeToSpinner)
        val amountEditText = view.findViewById<EditText>(R.id.calculateExchangeAmountEditText)
        val calculateButton = view.findViewById<Button>(R.id.calculateExchangeButton)

        var isAdjustingSelection = false

        // Keep spinners different and show the required warning when equal values are chosen.
        fun keepSpinnersDifferent(changedFromSpinner: Boolean) {
            if (isAdjustingSelection) return
            if (fromCurrencySpinner.selectedItemPosition == toCurrencySpinner.selectedItemPosition) {
                Toast.makeText(requireContext(), "Cannot convert to same currency", Toast.LENGTH_SHORT).show()
                isAdjustingSelection = true
                val targetSpinner = if (changedFromSpinner) toCurrencySpinner else fromCurrencySpinner
                val nextIndex = (targetSpinner.selectedItemPosition + 1) % targetSpinner.count
                targetSpinner.setSelection(nextIndex)
                isAdjustingSelection = false
            }
        }

        fromCurrencySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                keepSpinnersDifferent(true)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) = Unit
        }

        toCurrencySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                keepSpinnersDifferent(false)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) = Unit
        }


        calculateButton.setOnClickListener {
            val fromCurrency = fromCurrencySpinner.selectedItem.toString()
            val toCurrency = toCurrencySpinner.selectedItem.toString()

            // Empty or non-numeric input is treated as missing amount.
            val enteredAmount = amountEditText.text.toString().trim().toDoubleOrNull()
            if (enteredAmount == null) {
                Toast.makeText(requireContext(), "Enter amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Stage requirement: block same-currency conversion, show toast, and auto-move "to" spinner.
            if (fromCurrency == toCurrency) {
                Toast.makeText(requireContext(), "Cannot convert to same currency", Toast.LENGTH_SHORT).show()
                val nextIndex = (toCurrencySpinner.selectedItemPosition + 1) % toCurrencySpinner.count
                toCurrencySpinner.setSelection(nextIndex)
                return@setOnClickListener
            }

            // Look up the selected rate and compute the converted amount.
            val rate = exchangeMap[fromCurrency]?.get(toCurrency) ?: 1.0
            val convertedAmount = enteredAmount * rate

            // Display as: <from symbol+amount> = <to symbol+amount>
            val fromDisplay = formatMoney(fromCurrency, enteredAmount)
            val toDisplay = formatMoney(toCurrency, convertedAmount)
            calculateExchangeDisplay.text = getString(R.string.exchange_result_format, fromDisplay, toDisplay)
            calculateExchangeDisplay.visibility = View.VISIBLE
        }
    }

    private fun formatMoney(currency: String, amount: Double): String {
        val symbol = when (currency) {
            "EUR" -> "\u20AC"
            "GBP" -> "\u00A3"
            "USD" -> "$"
            else -> currency
        }
        return "$symbol${String.format(Locale.US, "%.2f", amount)}"
    }

}