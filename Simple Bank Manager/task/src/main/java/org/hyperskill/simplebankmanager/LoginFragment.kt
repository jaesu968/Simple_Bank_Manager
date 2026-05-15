package org.hyperskill.simplebankmanager

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_login_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val userNameEditText = view.findViewById<EditText>(R.id.loginUsername)
        val passwordEditText = view.findViewById<EditText>(R.id.loginPassword)
        val loginButton = view.findViewById<Button>(R.id.loginButton)

        val extras = requireActivity().intent.extras
        val expectedUserName = extras?.getString("username") ?: "Lara"
        val expectedPassword = extras?.getString("password") ?: "1234"

        loginButton.setOnClickListener {
            val enteredUsername = userNameEditText.text.toString().trim()
            val enteredPassword = passwordEditText.text.toString().trim()
            // if the entered credentials match what is expected, then logged in Toast message
            val message = if (enteredUsername == expectedUserName && enteredPassword == expectedPassword) {
                "logged in"
            } else { // if the entered credentials do not match what is expected, then invalid credentials Toast message
                "invalid credentials"
            }
            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()

            if (message == "logged in") {
                findNavController().navigate(
                    R.id.action_loginFragment_to_userMenuFragment,
                    bundleOf("username" to enteredUsername)
                )
            }
        }
    }


}