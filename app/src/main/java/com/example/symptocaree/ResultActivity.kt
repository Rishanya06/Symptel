package com.example.symptocaree

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val symptoms = intent.getStringArrayListExtra("symptoms") ?: arrayListOf()

        val scroll = ScrollView(this)
        val layout = LinearLayout(this)

        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(50, 50, 50, 50)

        val title = TextView(this)
        title.text = "SYMPTEL RESULT"
        title.textSize = 24f

        val result = TextView(this)
        result.textSize = 18f
        result.text = analyze(symptoms)

        layout.addView(title)
        layout.addView(result)

        scroll.addView(layout)
        setContentView(scroll)
    }

    private fun analyze(symptoms: List<String>): String {

        val text = StringBuilder()

        text.append("🧠 Analysis:\n\n")

        val risk = when {
            "Chest Pain" in symptoms -> "🔴 High Risk"
            "Fever" in symptoms && "Headache" in symptoms -> "🟡 Infection"
            "Fatigue" in symptoms -> "🟡 Weakness"
            else -> "🟢 Low Risk"
        }

        text.append("Risk: $risk\n\n")

        val doctor = when {
            "Chest Pain" in symptoms -> "👨‍⚕ Cardiologist"
            "Fever" in symptoms -> "👨‍⚕ General Physician"
            else -> "👨‍⚕ General Physician"
        }

        text.append("Specialist: $doctor\n\n")

        text.append("🥗 Diet Plan:\n")

        val diet = when {
            "Fever" in symptoms -> """
                • Warm water
                • Fruits
                • Light food
            """.trimIndent()

            "Chest Pain" in symptoms -> """
                • Low salt diet
                • No junk food
            """.trimIndent()

            else -> """
                • Balanced diet
                • Hydration
            """.trimIndent()
        }

        text.append(diet)

        text.append("\n\n🏥 Nearby Hospitals:\n")
        text.append(getHospitals())

        return text.toString()
    }

    private fun getHospitals(): String {
        return """
1. Apollo Hospital - Greams Road - ⭐4.8
2. Fortis Malar - Adyar - ⭐4.6
3. GH Chennai - Emergency - 108
""".trimIndent()
    }
}