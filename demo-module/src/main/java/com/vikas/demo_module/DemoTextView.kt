package com.vikas.demomodule

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView

class DemoTextView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : AppCompatTextView(context, attrs) {

    init {
        text = "Hello from Demo Module 🚀"
        textSize = 18f
        setPadding(20, 20, 20, 20)
    }
}
