package com.example.practicacafetera

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicacafetera.Contrato.ContratoCafe
import com.example.practicacafetera.Contrato.ContratoCafeSec
import com.example.practicacafetera.Modelo.VariedadCafe
import com.example.practicacafetera.Presentador.PresentadorSec

class DetallePantalla : AppCompatActivity(), ContratoCafeSec.View {

    private lateinit var tvNombre: TextView
    private lateinit var tvDescripcion: TextView
    private lateinit var tvPrecio: TextView
    private lateinit var tvStock: TextView
    private lateinit var tvTotal: TextView
    private lateinit var tvError: TextView
    private lateinit var etCantidad: EditText

    private lateinit var presenter: ContratoCafeSec.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_pantalla)

        tvNombre = findViewById(R.id.tvNombre)
        tvDescripcion = findViewById(R.id.tvDescripcion)
        tvPrecio = findViewById(R.id.tvPrecio)
        tvStock = findViewById(R.id.tvStock)
        tvTotal = findViewById(R.id.tvTotal)
        tvError = findViewById(R.id.tvError)
        etCantidad = findViewById(R.id.etCantidad)

        presenter = PresentadorSec(this)

        val idCafe = intent.getIntExtra(MainActivity.EXTRA_ID_CAFE, -1)
        if (idCafe != -1) {
            presenter.onInit(idCafe)
        }

        etCantidad.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val cantidad = s?.toString()?.toIntOrNull()
                presenter.onCantidadCambia(cantidad)
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    // === View ===
    override fun mostrarCafe(cafe: VariedadCafe) {
        tvNombre.text = cafe.nombre
        tvDescripcion.text = cafe.descripcion
        tvPrecio.text = "Precio: $${"%.2f".format(cafe.precio)}"
        tvStock.text = "Stock: ${cafe.stock}"
        tvTotal.text = "$0.00"
        tvError.visibility = View.GONE
    }

    override fun mostrarTotal(formatoMoneda: String) {
        tvTotal.text = formatoMoneda
    }

    override fun mostrarErrorStock(mensaje: String) {
        tvError.text = mensaje
        tvError.visibility = View.VISIBLE
    }

    override fun ocultarErrorStock() {
        tvError.visibility = View.GONE
    }
}