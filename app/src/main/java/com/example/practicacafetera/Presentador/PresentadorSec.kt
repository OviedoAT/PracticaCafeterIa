package com.example.practicacafetera.Presentador

import com.example.practicacafetera.Contrato.ContratoCafeSec
import com.example.practicacafetera.Modelo.Repositorio
import com.example.practicacafetera.Modelo.VariedadCafe
import java.text.NumberFormat
import java.util.Locale

class PresentadorSec(
    private val view: ContratoCafeSec.View,
    private val repo: Repositorio = Repositorio()
) : ContratoCafeSec.Presenter {

    private var cafe: VariedadCafe? = null

    override fun onInit(idCafe: Int) {
        cafe = repo.obtenerPorId(idCafe)
        cafe?.let { view.mostrarCafe(it) }
    }

    override fun onCantidadCambia(nuevaCantidad: Int?) {
        val producto = cafe ?: return
        val cantidad = (nuevaCantidad ?: 0).coerceAtLeast(0)

        if (cantidad > producto.stock) {
            view.mostrarErrorStock("Stock insuficiente. Máximo: ${producto.stock}")
            view.mostrarTotal(formatoMoneda(0.0))
            return
        } else {
            view.ocultarErrorStock()
        }

        val total = cantidad * producto.precio
        view.mostrarTotal(formatoMoneda(total))
    }

    private fun formatoMoneda(valor: Double): String {
        val nf = NumberFormat.getCurrencyInstance(Locale("es","MX"))
        return nf.format(valor)
    }
}