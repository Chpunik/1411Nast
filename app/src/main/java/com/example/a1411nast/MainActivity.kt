package com.example.a1411nast

import android.graphics.Bitmap
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import com.google.zxing.BarcodeFormat
import com.google.zxing.WriterException
import com.journeyapps.barcodescanner.BarcodeEncoder
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private var img: ImageView? = null
    private var btnGenerate: Button? = null
    private var textEncoding: EditText? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        img = findViewById(R.id.imageView_QR)
        btnGenerate = findViewById(R.id.button_getQR)
        textEncoding = findViewById(R.id.editTextText_encodingText)

        btnGenerate?.setOnClickListener {
            generateQRCode()
        }
    }

    private fun generateQRCode() {
        val text = textEncoding?.text?.toString()?.trim()

        if (text.isNullOrEmpty()) {
            Toast.makeText(this, "Введите текст", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val barcodeEncoder = BarcodeEncoder()
            val bitmap: Bitmap = barcodeEncoder.encodeBitmap(text, BarcodeFormat.QR_CODE, 700, 700)
            img?.setImageBitmap(bitmap)

        } catch (e: WriterException) {
            Toast.makeText(this, "Ошибка при генерации QR-кода", Toast.LENGTH_SHORT).show()
            e.printStackTrace()
        }
    }
}