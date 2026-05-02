package com.example.studentsurvival

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    var stressScore = 0
    var assignmentScore = 0
    var sleepScore = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ROW 1: Stress
        val btnChill = findViewById<Button>(R.id.btnChill)
        val btnStressed = findViewById<Button>(R.id.btnStressed)
        val btnCrying = findViewById<Button>(R.id.btnCrying)

        // ROW 2: Assignments
        val btnDone = findViewById<Button>(R.id.btnDone)
        val btnHalfway = findViewById<Button>(R.id.btnHalfway)
        val btnMissing = findViewById<Button>(R.id.btnMissing)

        // ROW 3: Sleep
        val btn8hrs = findViewById<Button>(R.id.btn8hrs)
        val btn4hrs = findViewById<Button>(R.id.btn4hrs)
        val btnNoSleep = findViewById<Button>(R.id.btnNoSleep)

        // CALCULATE button and RESULT text
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // INSTRUCTIONS button
        val btnInstructions = findViewById<Button>(R.id.btnInstructions)

        // --- WHAT HAPPENS WHEN EACH BUTTON IS CLICKED ---

        // Row 1: Stress
        btnChill.setOnClickListener { stressScore = 1 }
        btnStressed.setOnClickListener { stressScore = 2 }
        btnCrying.setOnClickListener { stressScore = 3 }

        // Row 2: Assignments
        btnDone.setOnClickListener { assignmentScore = 1 }
        btnHalfway.setOnClickListener { assignmentScore = 2 }
        btnMissing.setOnClickListener { assignmentScore = 3 }

        // Row 3: Sleep
        btn8hrs.setOnClickListener { sleepScore = 1 }
        btn4hrs.setOnClickListener { sleepScore = 2 }
        btnNoSleep.setOnClickListener { sleepScore = 3 }

        // --- CALCULATE BUTTON LOGIC ---
        btnCalculate.setOnClickListener {

            // Check if the user forgot to select from any row
            if (stressScore == 0 || assignmentScore == 0 || sleepScore == 0) {
                tvResult.text = "⚠️ Please select one from EACH row first!"
                return@setOnClickListener
            }

            // Add up the 3 scores
            val total = stressScore + assignmentScore + sleepScore

            // Determine result based on total
            val message = if (total <= 4) {
                "🔥 Thriving\nYou're actually doing great!"
            } else if (total <= 6) {
                "⚠️ Barely Surviving\nHang in there..."
            } else {
                "💀 Academic Victim\nMay your GPA rest in peace."
            }

            // Show the result in the TextView
            tvResult.text = message
        }

        // --- INSTRUCTIONS BUTTON — MODAL POPUP ---
        btnInstructions.setOnClickListener {
            val dialog = androidx.appcompat.app.AlertDialog.Builder(this)

            dialog.setTitle("📖 How to Use")

            dialog.setMessage(
                "Welcome to the Student Survival Level Calculator!\n\n" +
                        "👆 HOW TO PLAY:\n" +
                        "1. Pick ONE button from each row\n" +
                        "2. Row 1: How stressed are you?\n" +
                        "3. Row 2: How are your assignments?\n" +
                        "4. Row 3: How much did you sleep?\n\n" +
                        "⚡ Then tap CALCULATE!\n\n" +
                        "📊 RESULTS:\n" +
                        "🔥 Thriving = You're doing great!\n" +
                        "⚠️ Barely Surviving = Hang in there\n" +
                        "💀 Academic Victim = Good luck bestie"
            )

            dialog.setPositiveButton("Got it! 👍") { popUp, _ ->
                popUp.dismiss()
            }

            dialog.show()
        }
    }
}