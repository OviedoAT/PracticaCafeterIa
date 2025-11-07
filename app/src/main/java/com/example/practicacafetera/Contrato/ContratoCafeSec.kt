package com.example.practicacafetera.Contrato

import com.example.practicacafetera.Modelo.VariedadCafe

interface ContratoCafeSec {
    interface View {
        fun mostrarCafe(cafe: VariedadCafe)
        fun mostrarTotal(formatoMoneda: String)
        fun mostrarErrorStock(mensaje: String)
        fun ocultarErrorStock()
    }

    interface Presenter {
        fun onInit(idCafe: Int)
        fun onCantidadCambia(nuevaCantidad: Int?)
    }
}