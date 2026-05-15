package org.hyperskill.simplebankmanager

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.navigation.fragment.findNavController

class TransferFundsFragment : Fragment(R.layout.fragment_transfer_funds) {
    // variable to use accountRegex to validate the account number input
    private val accountRegex = Regex("^(sa|ca)\\d{4}$")

    // create override for onCreateView to inflate the layout for this fragment
    override fun onViewCreated(view: View, savedInstanceState: Bundle?){
        super.onViewCreated(view, savedInstanceState)

        // variables to hold edit text views and button
        val accountEditText = view.findViewById<EditText>(R.id.transferFundsAccountEditText)
        val amountEditText = view.findViewById<EditText>(R.id.transferFundsAmountEditText)
        val transferButton = view.findViewById<Button>(R.id.transferFundsButton)

        //transfer button on click listener to validate the input and show toast messages
        transferButton.setOnClickListener {
            val account = accountEditText.text.toString().trim()
            val amount  = amountEditText.text.toString().toDoubleOrNull()

            // validate account number input
            val isAccountValid = accountRegex.matches(account)
            val isAmountValid = (amount != null) && (amount > 0.0)

            // error messages
            accountEditText.error = null
            amountEditText.error = null

            // if either is invalid, display the appropriate error messages
            if (!isAccountValid) {
                accountEditText.error = "Invalid account number"
            }
            if(!isAmountValid){
                amountEditText.error = "Invalid amount"
                amountEditText.requestFocus() // makes the error visibly appear
            }
            // otherwise if either are invalid return @setOnClickListener to wait for another click
            if (!isAccountValid || !isAmountValid) return@setOnClickListener

            // set activity to main activity and update balance by subtracting the amount from current balance
            val activity = requireActivity() as MainActivity
            val transferAmount = amount!!
            val amountFormatted = String.format("$%.2f", transferAmount) // format amount to 2 decimal places

            // if transfer amount is greater than current balance
            // show toast message "Not enough funds to transfer <amount>"
            if (transferAmount > activity.currentBalance){
                Toast.makeText(
                    requireContext(),
                    "Not enough funds to transfer $amountFormatted",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }
            // if transfer amount is not greater than current balance deduct the amount from current balance
            activity.currentBalance -= transferAmount
            // and show toast message "Transferred <amount> to account <account>"
            Toast.makeText(
                requireContext(),
                "Transferred $amountFormatted to account $account",
                Toast.LENGTH_SHORT
            ).show()

            // navigate back to user menu fragment
            findNavController().navigateUp()
        }
    }

}