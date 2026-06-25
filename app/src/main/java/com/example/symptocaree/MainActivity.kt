package com.example.symptocaree

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val fever = findViewById<CheckBox>(R.id.cbFever)
        val sweating = findViewById<CheckBox>(R.id.cbSweating)
        val headache = findViewById<CheckBox>(R.id.cbHeadache)
        val cold = findViewById<CheckBox>(R.id.cbCold)
        val chest = findViewById<CheckBox>(R.id.cbChest)
        val dizzy = findViewById<CheckBox>(R.id.cbDizzy)

        val input = findViewById<EditText>(R.id.inputSymptom)
        val button = findViewById<Button>(R.id.analyzeBtn)
        val result = findViewById<TextView>(R.id.resultText)

        button.setOnClickListener {

            var symptoms = input.text.toString().lowercase()

            if (fever.isChecked) symptoms += " fever"
            if (sweating.isChecked) symptoms += " sweating"
            if (headache.isChecked) symptoms += " headache"
            if (cold.isChecked) symptoms += " cold"
            if (chest.isChecked) symptoms += " chest"
            if (dizzy.isChecked) symptoms += " dizziness"

            var disease = "Unknown Condition"
            var specialist = "General Physician"
            var diet = "Drink water and rest"
            var hospitals = ""

            when {

                "fever" in symptoms && "cold" in symptoms -> {
                    disease = "Viral Infection"
                    specialist = "General Physician"

                    diet = """
✓ Warm Water
✓ Fruits
✓ Soup
✓ Rest
                    """.trimIndent()

                    hospitals = """
🏥 Apollo Hospital
⭐ 4.8

🏥 Fortis Hospital
⭐ 4.7
                    """.trimIndent()
                }

                "headache" in symptoms -> {
                    disease = "Migraine / Stress"

                    specialist = "Neurologist"

                    diet = """
✓ Hydration
✓ Avoid Screen Time
✓ Proper Sleep
                    """.trimIndent()

                    hospitals = """
🏥 MGM Healthcare
⭐ 4.8

🏥 Apollo Hospital
⭐ 4.7
                    """.trimIndent()
                }

                "chest" in symptoms -> {
                    disease = "Possible Cardiac Issue"

                    specialist = "Cardiologist"

                    diet = """
✓ Low Salt Food
✓ Avoid Junk Food
✓ Water Intake
                    """.trimIndent()

                    hospitals = """
🏥 Apollo Greams Road
⭐ 4.9

🏥 Fortis Malar
⭐ 4.8
                    """.trimIndent()
                }

                "sweating" in symptoms -> {
                    disease = "Stress / Hormonal Issue"

                    specialist = "Endocrinologist"

                    diet = """
✓ Fresh Fruits
✓ Hydration
✓ Avoid Excess Sugar
                    """.trimIndent()

                    hospitals = """
🏥 SIMS Hospital
⭐ 4.7

🏥 Kauvery Hospital
⭐ 4.6
                    """.trimIndent()
                }
            }

            result.text =
                """
🩺 POSSIBLE CONDITION

$disease


👨‍⚕️ RECOMMENDED SPECIALIST

$specialist


🥗 DIET PLAN

$diet


🏥 NEARBY HOSPITALS

$hospitals
                """.trimIndent()
        }
    }
}