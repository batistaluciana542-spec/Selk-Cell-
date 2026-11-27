package br.com.meutecladodesimbolos

import android.content.ClipDescription
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.net.Uri
import android.os.Build
import android.view.Gravity
import android.view.View
import android.view.inputmethod.InputContentInfo
import android.view.inputmethod.InputConnection
import android.inputmethodservice.InputMethodService
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

class SymbolKeyboardService : InputMethodService() {
    override fun onCreateInputView(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(12, 12, 12, 12)
            setBackgroundColor(0xFF172238.toInt())
        }
        root.addView(TextView(this).apply {
            text = "Meu emoji personalizado"
            textSize = 15f
            setTextColor(0xFFFFFFFF.toInt())
            gravity = Gravity.CENTER
        }, LinearLayout.LayoutParams(-1, -2))

        val emoji = ImageButton(this).apply {
            setImageResource(R.drawable.emoji_personalizado)
            contentDescription = "Enviar meu emoji como imagem"
            scaleType = android.widget.ImageView.ScaleType.FIT_CENTER
            setBackgroundColor(0xFF263653.toInt())
            setPadding(28, 12, 28, 12)
            setOnClickListener { insertEmojiImage() }
        }
        root.addView(emoji, LinearLayout.LayoutParams(-1, 150))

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

    private fun insertEmojiImage() {
        val file = File(cacheDir, "emoji-personalizado.png")
        try {
            if (!file.exists()) {
                val drawable = getDrawable(R.drawable.emoji_personalizado)!!
                val bitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888)
                val canvas = Canvas(bitmap)
                drawable.setBounds(0, 0, canvas.width, canvas.height)
                drawable.draw(canvas)
                FileOutputStream(file).use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
                bitmap.recycle()
            }
            val uri = FileProvider.getUriForFile(this, "$packageName.fileprovider", file)
            if (Build.VERSION.SDK_INT >= 25) {
                val description = ClipDescription("Emoji personalizado", arrayOf("image/png"))
                val content = InputContentInfo(uri, description, null)
                val accepted = currentInputConnection?.commitContent(
                    content,
                    InputConnection.INPUT_CONTENT_GRANT_READ_URI_PERMISSION,
                    null
                ) ?: false
                if (accepted) return
            }
            val share = Intent(Intent.ACTION_SEND).apply {
                type = "image/png"
                putExtra(Intent.EXTRA_STREAM, uri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            startActivity(Intent.createChooser(share, "Enviar meu emoji").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        } catch (_: Exception) {
            val share = Intent(Intent.ACTION_SEND).apply {
                type = "image/png"
                putExtra(Intent.EXTRA_STREAM, FileProvider.getUriForFile(this@SymbolKeyboardService, "$packageName.fileprovider", file))
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            startActivity(Intent.createChooser(share, "Compartilhar emoji").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }
    }
}
