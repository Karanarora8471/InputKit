package com.inputkitlibrary


import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.EditText
import android.widget.TextView

// 🔹 Email validation
fun EditText.enableEmailValidation(errorMsg: String = "Invalid Email") {
    this.addTextChangedListener(object : TextWatcher {
        override fun afterTextChanged(s: Editable?) {
            val text = s.toString()
            if (text.isNotEmpty() && !Patterns.EMAIL_ADDRESS.matcher(text).matches()) {
                this@enableEmailValidation.error = errorMsg
            } else {
                this@enableEmailValidation.error = null
            }
        }
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
    })
}

// 🔹 Password validation
fun EditText.enablePasswordValidation(
    minLength: Int = 6,
    errorMsg: String = "Password too short"
) {
    this.addTextChangedListener(object : TextWatcher {
        override fun afterTextChanged(s: Editable?) {
            val text = s.toString()
            if (text.length < minLength) {
                this@enablePasswordValidation.error = errorMsg
            } else {
                this@enablePasswordValidation.error = null
            }
        }
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
    })
}

// 🔹 Character counter
fun EditText.enableCounter(counterView: TextView) {
    this.addTextChangedListener(object : TextWatcher {
        override fun afterTextChanged(s: Editable?) {
            counterView.text = "${s?.length ?: 0}"
        }
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
    })
}