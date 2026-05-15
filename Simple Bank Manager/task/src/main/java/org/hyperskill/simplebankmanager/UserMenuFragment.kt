package org.hyperskill.simplebankmanager

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.navigation.fragment.findNavController

class UserMenuFragment : Fragment() {

    // create override for onCreateView to inflate the layout for this fragment
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceBundle: Bundle?
    ) : View {
        return inflater.inflate(R.layout.fragment_user_menu, container, false)
    }
    // override onViewCreated to set up the buttons and connecting to other fragments
    override fun onViewCreated(view: View, savedInstanceBundle: Bundle?) {
        super.onViewCreated(view, savedInstanceBundle)

        // get username
        val username = arguments?.getString("username").orEmpty()
        // view for welcome message
        view.findViewById<TextView>(R.id.userMenuWelcomeTextView).text = "Welcome $username"
        // set up buttons to navigate to other fragments
        // view balance button
        view.findViewById<Button>(R.id.userMenuViewBalanceButton).setOnClickListener {
            findNavController().navigate(R.id.action_userMenuFragment_to_viewBalanceFragment)
        }
        // transfer funds button
        view.findViewById<Button>(R.id.userMenuTransferFundsButton).setOnClickListener {
            findNavController().navigate(R.id.action_userMenuFragment_to_transferFundsFragment)
        }
        // calculate exchange button
        view.findViewById<Button>(R.id.userMenuExchangeCalculatorButton).setOnClickListener {
            findNavController().navigate(R.id.action_userMenuFragment_to_calculateExchangeFragment)
        }
        // pay bills button
        view.findViewById<Button>(R.id.userMenuPayBillsButton).setOnClickListener {
            findNavController().navigate(R.id.action_userMenuFragment_to_payBillsFragment)
        }
    }
}