package com.example.laba3

import android.content.ContentValues
import android.content.Intent
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.example.laba3.data.models.CartItemSpec
import com.example.laba3.data.repository.CartRepository
import com.example.laba3.databinding.ActivityRecieptBinding
import java.io.File
import java.io.FileWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ReceiptActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecieptBinding
    private lateinit var receiptContent: String
    private lateinit var tempFile: File
    private var orderData: OrderManager.OrderData? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecieptBinding.inflate(layoutInflater)
        setContentView(binding.root)

        getOrderDataFromIntent()
        generateReceipt()
        setupUI()
    }
    private fun getOrderDataFromIntent() {
        orderData = OrderManager.getLastOrder()
        OrderManager.clearLastOrder()

        println("Received order data: ${orderData?.items?.size} items")
    }

    private fun generateReceipt() {
        val order = orderData ?: run {
            receiptContent = "Нет данных о заказе"
            binding.receiptContent.text = receiptContent
            return
        }

        val dateFormat = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
        val currentDate = dateFormat.format(Date())

        val receipt = StringBuilder()
        receipt.append("=== ЧЕК ЗАКАЗА ===\n")
        receipt.append("Дата: $currentDate\n")
        receipt.append("Номер заказа: #${System.currentTimeMillis() % 1000000}\n")
        receipt.append("=".repeat(30) + "\n")


        // Товары
        receipt.append("ТОВАРЫ:\n")
        receipt.append("-".repeat(30) + "\n")
        order.items.forEach { item ->
            val totalPrice = item.price * item.quantity
            receipt.append("${item.productName}\n")
            receipt.append("  ${item.quantity} x $${item.price} = $${String.format("%.2f", totalPrice)}\n")
        }

        receipt.append("-".repeat(30) + "\n")


        receipt.append("ИТОГО: ${String.format("%.2f", order.total)}\n")
        receipt.append("СПАСИБО ЗА ПОКУПКУ!\n")
        receipt.append("=".repeat(30))

        receiptContent = receipt.toString()
        binding.receiptContent.text = receiptContent
    }

    private fun setupUI() {
        binding.shareButton.setOnClickListener {
            shareReceipt()
        }

        binding.saveButton.setOnClickListener {
            saveReceiptToFile()
        }
    }

    private fun shareReceipt() {
        try {

            tempFile = File.createTempFile("receipt_${System.currentTimeMillis()}", ".txt", cacheDir)
            FileWriter(tempFile).use { writer ->
                writer.write(receiptContent)
            }


            val fileUri = FileProvider.getUriForFile(
                this,
                "${packageName}.fileprovider",
                tempFile
            )


            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Чек заказа")
                putExtra(Intent.EXTRA_TEXT, receiptContent)
                putExtra(Intent.EXTRA_STREAM, fileUri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }

            startActivity(Intent.createChooser(shareIntent, "Поделиться чеком"))

        } catch (e: Exception) {
            Toast.makeText(this, "Ошибка при отправке чека", Toast.LENGTH_SHORT).show()
            e.printStackTrace()
        }
    }

    private fun saveReceiptToFile() {
        try {
            val dateFormat = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
            val fileName = "receipt_${dateFormat.format(Date())}.txt"

            val values = ContentValues().apply {
                put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                put(MediaStore.MediaColumns.MIME_TYPE, "text/plain")
                put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOCUMENTS + "/Receipts")
            }

            val uri = contentResolver.insert(MediaStore.Files.getContentUri("external"), values)
            uri?.let {
                contentResolver.openOutputStream(it)?.use { outputStream ->
                    outputStream.write(receiptContent.toByteArray())
                }
                Toast.makeText(this, "Чек сохранен в Documents/Receipts", Toast.LENGTH_LONG).show()
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Ошибка при сохранении чека", Toast.LENGTH_SHORT).show()
            e.printStackTrace()
        }
    }

    companion object {
        fun start(activity: AppCompatActivity) {
            val intent = Intent(activity, ReceiptActivity::class.java)
            activity.startActivity(intent)
        }

    }
}