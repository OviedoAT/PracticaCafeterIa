package com.example.practicacafetera

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicacafetera.Contrato.ContratoCafe
import com.example.practicacafetera.Presentador.PresentadorPrincipal

class MainActivity : AppCompatActivity(), ContratoCafe.View {

    private lateinit var spinner: Spinner
    private lateinit var btnDetalles: Button
    private lateinit var presenter: ContratoCafe.Presenter

    companion object {
        const val EXTRA_ID_CAFE = "extra_id_cafe"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        spinner = findViewById(R.id.spVariedades)
        btnDetalles = findViewById(R.id.btnVerDetalles)

        presenter = PresentadorPrincipal.MainPresenter(this)
        presenter.onInit()

        // Listener simple sin helpers extra
        spinner.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: android.widget.AdapterView<*>?,
                view: android.view.View?,
                position: Int,
                id: Long
            ) {
                presenter.onItemSeleccionado(position)
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {
                // no-op
            }
        }

        btnDetalles.setOnClickListener {
            presenter.onVerDetallesClick()
        }
    }

    // === View ===
    override fun cargarNombresEnSpinner(nombres: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    override fun obtenerIdSeleccionado(): Int? {
        // Si por lo que sea el presenter no lo tiene, tomamos posición y asumimos ids 1..n
        val pos = spinner.selectedItemPosition
        return if (pos >= 0) (pos + 1) else null
    }

    override fun navegarADetalle(idCafe: Int) {
        val i = Intent(this, DetallePantalla::class.java) // ← TU activity real
        i.putExtra(EXTRA_ID_CAFE, idCafe)
        startActivity(i)
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}