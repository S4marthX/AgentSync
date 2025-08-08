package com.example.postoffice.feature.domain.util

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import com.example.postoffice.feature.domain.model.EntryWithAccountName // Assuming this is your data class
import java.io.File
import java.io.FileOutputStream

object PdfGenerator {

    /**
     * Generates a PDF document from a list of entries.
     * Returns null if the date is null or an error occurs.
     */
    fun generateAccountsPdf(context: Context, accounts: List<EntryWithAccountName>, date: String?): File? {
        // If the date is null, we can't generate the report, so return early.
        if (date == null) {
            return null
        }

        val document = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4 page size

        // We need mutable references for the page and canvas to handle multiple pages.
        var page = document.startPage(pageInfo)
        var canvas = page.canvas

        val titlePaint = Paint().apply {
            textSize = 18f
            isFakeBoldText = true
        }
        val textPaint = Paint().apply {
            textSize = 12f
        }
        val boldTextPaint = Paint(textPaint).apply {
            isFakeBoldText = true
        }


        // --- Define Column Positions ---
        val col0X = 40f   // Serial Number
        val col1X = 85f   // Account Name
        val col2X = 290f  // Daily Amount
        val col3X = 385f  // Monthly Collection
        val col4X = 500f  // Installments Deposited

        var yPosition = 40f // Starting Y position

        // --- Draw Title ---
        canvas.drawText("DAILY REPORT : ${DateConverter().convertDateFormat(date)}", col0X, yPosition, titlePaint)
        yPosition += 40f

        // --- Function to draw headers (to reuse on new pages) ---
        fun drawHeaders() {
            canvas.drawText("S.No.", col0X, yPosition, titlePaint)
            canvas.drawText("Account Name", col1X, yPosition, titlePaint)
            canvas.drawText("Amount", col2X, yPosition, titlePaint)
            canvas.drawText("Month Coll.", col3X, yPosition, titlePaint)
            canvas.drawText("Inst.", col4X, yPosition, titlePaint)
            yPosition += 20f
            canvas.drawLine(col0X, yPosition, 555f, yPosition, textPaint) // Separator line
            yPosition += 20f
        }

        drawHeaders()

        // --- Initialize counters for new features ---
        var serialNumber = 1
        var totalAmount = 0.0

        // --- Draw Data Loop ---
        for (account in accounts) {
            // Check if there's enough space on the page.
            if (yPosition > 800) {
                document.finishPage(page)
                page = document.startPage(pageInfo)
                canvas = page.canvas
                yPosition = 40f
                drawHeaders()
            }

            // Update total
            totalAmount += account.dailyAmount

            // Draw data for each column
            canvas.drawText("$serialNumber.", col0X, yPosition, textPaint)
            canvas.drawText(account.accountName, col1X, yPosition, textPaint)
            canvas.drawText("₹${account.dailyAmount}", col2X, yPosition, textPaint)
            canvas.drawText("₹${account.currMonthTotalDeposit}", col3X, yPosition, textPaint)
            canvas.drawText("${account.instDeposited}", col4X, yPosition, textPaint)

            yPosition += 25f
            serialNumber++
        }

        // --- Draw Total Amount at the end ---
        // Check if there's space for the total, if not, create a new page
        if (yPosition > 760) {
            document.finishPage(page)
            page = document.startPage(pageInfo)
            canvas = page.canvas
            yPosition = 40f
        }

        yPosition += 20f
        canvas.drawLine(col0X, yPosition, 555f, yPosition, textPaint) // Final separator line
        yPosition += 25f

        canvas.drawText("Total Collection:", col1X, yPosition, boldTextPaint)
        canvas.drawText("₹$totalAmount", col2X, yPosition, boldTextPaint)


        document.finishPage(page)

        // --- Save the Document ---
        return try {
            val file = File(context.cacheDir, "daily_report.pdf")
            val fos = FileOutputStream(file)
            document.writeTo(fos)
            document.close()
            fos.close()
            file
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
