package com.luminastudios.app.utils

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.os.Environment
import android.widget.Toast
import androidx.core.content.FileProvider
import com.luminastudios.app.data.Booking
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

object ReceiptGenerator {

    fun generateReceipt(context: Context, booking: Booking) {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4 size
        val page = pdfDocument.startPage(pageInfo)
        val canvas: Canvas = page.canvas
        val paint = Paint()
        
        // Background Accent
        paint.color = Color.rgb(245, 245, 245)
        canvas.drawRect(0f, 0f, 595f, 150f, paint)

        // Header
        paint.color = Color.BLACK
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        paint.textSize = 28f
        canvas.drawText("LUMINA STUDIOS", 50f, 60f, paint)
        
        paint.color = Color.rgb(184, 134, 11) // Dark Gold
        paint.textSize = 12f
        paint.letterSpacing = 0.2f
        canvas.drawText("PREMIUM PHOTOGRAPHY SERVICES", 50f, 85f, paint)
        paint.letterSpacing = 0f

        paint.color = Color.BLACK
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        paint.textSize = 11f
        canvas.drawText("Nairobi, Kenya | +254 700 000000", 50f, 110f, paint)
        canvas.drawText("www.luminastudios.co.ke", 50f, 125f, paint)

        // Receipt Title
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        paint.textSize = 20f
        paint.textAlign = Paint.Align.RIGHT
        canvas.drawText("RECEIPT", 545f, 65f, paint)
        
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        paint.textSize = 12f
        canvas.drawText("#${booking.id}", 545f, 85f, paint)
        paint.textAlign = Paint.Align.LEFT

        // Divider
        paint.color = Color.LTGRAY
        canvas.drawLine(50f, 160f, 545f, 160f, paint)
        
        // Customer & Transaction Info
        var yPos = 200f
        val lineSpacing = 25f
        
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        paint.textSize = 13f
        paint.color = Color.BLACK
        canvas.drawText("TRANSACTION DETAILS", 50f, yPos, paint)
        yPos += 30f
        
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        paint.textSize = 11f
        drawReceiptLine(canvas, paint, "Booking Date:", SimpleDateFormat("EEE, MMM dd, yyyy", Locale.getDefault()).format(Date()), 50f, yPos)
        yPos += lineSpacing
        drawReceiptLine(canvas, paint, "Transaction ID:", booking.transactionId, 50f, yPos)
        yPos += lineSpacing
        drawReceiptLine(canvas, paint, "Payment Status:", "COMPLETED", 50f, yPos)
        yPos += 50f
        
        // Service Table Header
        paint.color = Color.rgb(240, 240, 240)
        canvas.drawRect(50f, yPos - 20f, 545f, yPos + 10f, paint)
        
        paint.color = Color.BLACK
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        canvas.drawText("DESCRIPTION", 60f, yPos, paint)
        canvas.drawText("PHOTOGRAPHER", 300f, yPos, paint)
        paint.textAlign = Paint.Align.RIGHT
        canvas.drawText("AMOUNT (KES)", 535f, yPos, paint)
        paint.textAlign = Paint.Align.LEFT
        
        yPos += 40f
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        canvas.drawText("${booking.sessionType} Session (${booking.durationHours} Hours)", 60f, yPos, paint)
        canvas.drawText(booking.photographerName, 300f, yPos, paint)
        
        val subtotal = booking.amountKes / 1.05
        val fee = booking.amountKes - subtotal
        
        paint.textAlign = Paint.Align.RIGHT
        canvas.drawText("%,.2f".format(subtotal), 535f, yPos, paint)
        paint.textAlign = Paint.Align.LEFT
        
        yPos += 20f
        paint.color = Color.GRAY
        paint.textSize = 9f
        canvas.drawText("Location: ${booking.locationName}, ${booking.county}", 60f, yPos, paint)
        
        // Bottom Totals
        yPos = 600f
        paint.color = Color.LTGRAY
        canvas.drawLine(350f, yPos, 545f, yPos, paint)
        
        yPos += 30f
        paint.color = Color.BLACK
        paint.textSize = 11f
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        canvas.drawText("Subtotal", 350f, yPos, paint)
        paint.textAlign = Paint.Align.RIGHT
        canvas.drawText("KES %,.2f".format(subtotal), 535f, yPos, paint)
        paint.textAlign = Paint.Align.LEFT
        
        yPos += 25f
        canvas.drawText("Platform Fee (5%)", 350f, yPos, paint)
        paint.textAlign = Paint.Align.RIGHT
        canvas.drawText("KES %,.2f".format(fee), 535f, yPos, paint)
        paint.textAlign = Paint.Align.LEFT
        
        yPos += 35f
        paint.textSize = 15f
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        canvas.drawText("TOTAL PAID", 350f, yPos, paint)
        paint.textAlign = Paint.Align.RIGHT
        paint.color = Color.rgb(184, 134, 11)
        canvas.drawText("KES ${"%,d".format(booking.amountKes)}", 535f, yPos, paint)
        paint.textAlign = Paint.Align.LEFT

        // Footer
        yPos = 750f
        paint.color = Color.BLACK
        paint.textSize = 10f
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.ITALIC)
        paint.textAlign = Paint.Align.CENTER
        canvas.drawText("This is an electronically generated receipt. No signature is required.", 297f, yPos, paint)
        yPos += 20f
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        canvas.drawText("THANK YOU FOR CHOOSING LUMINA STUDIOS!", 297f, yPos, paint)

        pdfDocument.finishPage(page)

        val fileName = "Receipt_${booking.id}.pdf"
        val file = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)

        try {
            pdfDocument.writeTo(FileOutputStream(file))
            pdfDocument.close()
            Toast.makeText(context, "Receipt saved to Documents", Toast.LENGTH_SHORT).show()
            sharePdf(context, file)
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Failed to generate receipt", Toast.LENGTH_SHORT).show()
        }
    }

    private fun drawReceiptLine(canvas: Canvas, paint: Paint, label: String, value: String, x: Float, y: Float) {
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        canvas.drawText(label, x, y, paint)
        paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
        canvas.drawText(value, x + 150f, y, paint)
    }

    private fun sharePdf(context: Context, file: File) {
        val uri: Uri = FileProvider.getUriForFile(context, "${context.packageName}.provider", file)
        val intent = Intent(Intent.ACTION_VIEW)
        intent.setDataAndType(uri, "application/pdf")
        intent.flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
        
        try {
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "No app found to open PDF", Toast.LENGTH_SHORT).show()
        }
    }
}
