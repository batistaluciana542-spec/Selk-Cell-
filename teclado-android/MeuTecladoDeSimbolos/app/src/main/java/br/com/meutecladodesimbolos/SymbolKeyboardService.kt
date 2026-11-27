package br.com.meutecladodesimbolos

import android.graphics.Typeface
import android.inputmethodservice.InputMethodService
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class SymbolKeyboardService : InputMethodService() {
    private val symbol = String(Character.toChars(0xE000))

    override fun onCreateInputView(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(12, 12, 12, 12)
            setBackgroundColor(0xFF172238.toInt())
        }
        val label = TextView(this).apply {
            text = "Meu símbolo  •  toque para inserir"
            textSize = 14f
            setTextColor(0xFFFFFFFF.toInt())
            gravity = Gravity.CENTER
        }
        root.addView(label, LinearLayout.LayoutParams(-1, -2))
        val key = Button(this).apply {
            text = symbol
            textSize = 42f
            typeface = Typeface.createFromAsset(assets, "simbolos.ttf")
            contentDescription = "Inserir meu símbolo personalizado"
            setOnClickListener { currentInputConnection?.commitText(symbol, 1) }
        }
        root.addView(key, LinearLayout.LayoutParams(-1, 100))
        val row = LinearLayout(this).apply { gravity = Gravity.CENTER }
        row.addView(Button(this).apply {
            text = "⌫ Apagar"
            setOnClickListener { currentInputConnection?.deleteSurroundingText(1, 0) }
        })
        row.addView(Button(this).apply {
            text = "ABC"
            setOnClickListener { requestHideSelf(0) }
        })
        root.addView(row)
        return root
    }
}
