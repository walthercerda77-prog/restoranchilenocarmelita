package com.example.restaurantchileno

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.restaurantchileno.modelo.CuentaMesa
import com.example.restaurantchileno.modelo.ItemMenu
import com.example.restaurantchileno.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val formatoCLP: NumberFormat = NumberFormat.getCurrencyInstance(Locale("es", "CL")).apply {
        maximumFractionDigits = 0
    }

    private lateinit var etCantPastel: EditText
    private lateinit var etCantCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvTotalComida: TextView
    private lateinit var tvTotalPropina: TextView
    private lateinit var tvTotalFinal: TextView
    private lateinit var swPropina: Switch

    private val pastelChoclo = ItemMenu("Pastel de Choclo", 12000)
    private val cazuela = ItemMenu("Cazuela", 10000)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etCantPastel = findViewById(R.id.etCantPastel)
        etCantCazuela = findViewById(R.id.etCantCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvTotalComida = findViewById(R.id.tvTotalComida)
        tvTotalPropina = findViewById(R.id.tvTotalPropina)
        tvTotalFinal = findViewById(R.id.tvTotalFinal)
        swPropina = findViewById(R.id.swPropina)

        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                actualizarMontos()
            }
        }

        etCantPastel.addTextChangedListener(textWatcher)
        etCantCazuela.addTextChangedListener(textWatcher)
        swPropina.setOnCheckedChangeListener { _, _ -> actualizarMontos() }

        actualizarMontos()
    }

    private fun actualizarMontos() {
        val cantPastel = etCantPastel.text.toString().toIntOrNull() ?: 0
        val cantCazuela = etCantCazuela.text.toString().toIntOrNull() ?: 0

        val itemPastel = ItemMesa(pastelChoclo, cantPastel)
        val itemCazuela = ItemMesa(cazuela, cantCazuela)

        val cuentaMesa = CuentaMesa(mesa = 1).apply {
            aceptaPropina = swPropina.isChecked
            agregarItem(itemPastel)
            agregarItem(itemCazuela)
        }

        tvSubtotalPastel.text = formatoCLP.format(itemPastel.calcularSubtotal())
        tvSubtotalCazuela.text = formatoCLP.format(itemCazuela.calcularSubtotal())
        tvTotalComida.text = formatoCLP.format(cuentaMesa.calcularTotalSinPropina())
        tvTotalPropina.text = formatoCLP.format(cuentaMesa.calcularPropina())
        tvTotalFinal.text = formatoCLP.format(cuentaMesa.calcularTotalConPropina())
    }
}
