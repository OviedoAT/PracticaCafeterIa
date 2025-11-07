package com.example.practicacafetera.Contrato

import com.example.practicacafetera.Modelo.VariedadCafe

interface ContratoCafe {
    interface View {
        fun cargarNombresEnSpinner(nombres: List<String>)
        fun obtenerIdSeleccionado(): Int?
        fun navegarADetalle(idCafe: Int)
        fun mostrarError(mensaje: String)
    }
    interface Presenter {
        fun onInit()
        fun onVerDetallesClick()
        fun onItemSeleccionado(posicion: Int)
    }
}