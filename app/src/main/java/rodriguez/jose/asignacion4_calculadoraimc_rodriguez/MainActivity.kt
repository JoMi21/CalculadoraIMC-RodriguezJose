package rodriguez.jose.asignacion4_calculadoraimc_rodriguez

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnCalcular: Button = findViewById(R.id.btnCalcular)
        val resultado1: TextView = findViewById(R.id.resultado1)
        val resultado2: TextView = findViewById(R.id.resultado2)
        val weight: EditText = findViewById(R.id.weight)
        val height: EditText = findViewById(R.id.height)

        btnCalcular.setOnClickListener {
            if (weight.text.toString().isNotEmpty() && height.text.toString().isNotEmpty()) {
                val weightValue: Double = weight.text.toString().toDouble()
                val heightValue: Double = height.text.toString().toDouble()
                val imc: Double = weightValue / (heightValue * heightValue)
                resultado1.text=String.format("%.4f",imc)
                when {
                    imc < 18.5 -> {
                        resultado2.setText("Bajo peso")
                        resultado2.setBackgroundResource(R.color.colorYellow)
                    }
                    imc in 18.5..24.9 -> {
                        resultado2.setText("Peso normal")
                        resultado2.setBackgroundResource(R.color.colorGreen)
                    }
                    imc in 25.0..29.9 -> {
                        resultado2.setText("Sobrepeso")
                        resultado2.setBackgroundResource(R.color.colorYellow)
                    }
                    imc in 30.0..34.9 -> {
                        resultado2.setText("Obesidad grado 1")
                        resultado2.setBackgroundResource(R.color.colorOrange)
                    }
                    imc in 35.0..39.9 -> {
                        resultado2.setText("Obesidad grado 2")
                        resultado2.setBackgroundResource(R.color.colorRed)
                    }
                    imc >= 40.0 -> {
                        resultado2.setText("Obesidad grado 3")
                        resultado2.setBackgroundResource(R.color.colorBrown)
                    }
                }
            }
        }
    }
}