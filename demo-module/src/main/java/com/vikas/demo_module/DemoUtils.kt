package com.vikas.demo_module

import android.content.Context
import android.widget.Toast

object DemoUtils {

    fun showToast(context: Context, message: String) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    fun sum(a: Int, b: Int): Int {
        return a + b
    }
}
