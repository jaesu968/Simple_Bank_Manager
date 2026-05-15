package org.hyperskill.simplebankmanager

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.TextView

class ViewBalanceFragment : Fragment(R.layout.fragment_view_balance) {
    // create onViewCreated to display the current balance
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // get current balance from MainActivity via intent
        val balance = (requireActivity() as MainActivity).currentBalance
        // get balance text view and set the text to display the current balance
        val amountText = String.format("$%.2f", balance)
        // display the balance in the text view
        view.findViewById<TextView>(R.id.viewBalanceAmountTextView).text = amountText
    }

}