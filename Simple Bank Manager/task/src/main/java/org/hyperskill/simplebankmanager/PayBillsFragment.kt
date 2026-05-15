package org.hyperskill.simplebankmanager

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.app.AlertDialog
import android.widget.Toast

class PayBillsFragment : Fragment(R.layout.fragment_pay_bills) {

    // This method is called after the Fragment's view has been created.
    // It is the ideal place to initialize UI components and set up listeners.
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get a reference to MainActivity to access shared data like balance and bill info.
        val mainActivity = requireActivity() as MainActivity
        val billInfoMap = mainActivity.activeBillInfoMap

        // Find the UI elements in the layout by their IDs.
        val billCodeEditText = view.findViewById<EditText>(R.id.payBillsCodeInputEditText)
        val showBillInfoButton = view.findViewById<Button>(R.id.payBillsShowBillInfoButton)

        // Set an action for when the "Show bill info" button is clicked.
        showBillInfoButton.setOnClickListener {
            // Get the billing code entered by the user.
            val billingCode = billCodeEditText.text.toString()

            // Check if the entered code exists in our billing data.
            if (!billInfoMap.containsKey(billingCode)) {
                // If the code is wrong, show an error dialog.
                AlertDialog.Builder(requireContext())
                    .setTitle("Error")
                    .setMessage("Wrong code")
                    .setPositiveButton("Ok", null) // "null" just closes the dialog.
                    .show()
            } else {
                // If the code is correct, retrieve the bill details.
                val billInfo = billInfoMap[billingCode]!!
                val billName = billInfo.first
                val billCode = billInfo.second
                val billAmount = billInfo.third

                // Show a dialog with the bill details and options to Confirm or Cancel.
                AlertDialog.Builder(requireContext())
                    .setTitle("Bill info")
                    .setMessage("Name: $billName\nBillCode: $billCode\nAmount: $${String.format("%.2f", billAmount)}")
                    .setNegativeButton("Cancel", null)
                    .setPositiveButton("Confirm") { _, _ ->
                        // When "Confirm" is clicked, check if the user has enough money.
                        if (mainActivity.currentBalance >= billAmount) {
                            // Deduct the amount and show a success message.
                            mainActivity.currentBalance -= billAmount
                            Toast.makeText(
                                requireContext(),
                                "Payment for bill $billName was successful",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            // If not enough funds, show another error dialog.
                            AlertDialog.Builder(requireContext())
                                .setTitle("Error")
                                .setMessage("Not enough funds")
                                .setPositiveButton("Ok", null)
                                .show()
                        }
                    }
                    .show()
            }
        }
    }
}
