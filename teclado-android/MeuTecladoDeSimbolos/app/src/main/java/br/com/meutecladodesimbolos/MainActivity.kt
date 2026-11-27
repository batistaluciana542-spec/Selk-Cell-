package br.com.meutecladodesimbolos

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (16 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
        }
        layout.addView(TextView(this).apply {
            text = "Meu Teclado de Símbolos\n\nSeu símbolo personalizado usa o código U+E000. Ative o teclado abaixo e depois selecione-o no seletor de teclados do Android."
            textSize = 18f
        })
        layout.addView(Button(this).apply {
            text = "1. Ativar teclado nas configurações"
            setOnClickListener { startActivity(Intent("android.settings.INPUT_METHOD_SETTINGS")) }
        })
        layout.addView(Button(this).apply {
            text = "2. Escolher Meu Teclado de Símbolos"
            setOnClickListener {
                (getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager).showInputMethodPicker()
            }
        })
        layout.addView(TextView(this).apply {
            text = "\nObservação: outros aplicativos e aparelhos só mostrarão o desenho se tiverem a fonte correspondente. Caso contrário, poderão exibir um quadrado vazio."
            textSize = 14f
        })
        setContentView(layout)
    }
}
