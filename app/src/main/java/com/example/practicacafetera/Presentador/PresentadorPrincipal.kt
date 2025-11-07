package com.example.practicacafetera.Presentador

import com.example.practicacafetera.Contrato.ContratoCafe
import com.example.practicacafetera.Modelo.Repositorio
import com.example.practicacafetera.Modelo.VariedadCafe

class PresentadorPrincipal {
    class MainPresenter(
        private val view: ContratoCafe.View,
        private val repo: Repositorio = Repositorio()
    ) : ContratoCafe.Presenter {

        private var lista: List<VariedadCafe> = emptyList()
        private var idSeleccionado: Int? = null

        override fun onInit() {
            lista = repo.obtenerVariedadesDeCafe()
            view.cargarNombresEnSpinner(lista.map { it.nombre })
            idSeleccionado = lista.firstOrNull()?.id
        }

        override fun onItemSeleccionado(posicion: Int) {
            idSeleccionado = lista.getOrNull(posicion)?.id
        }

        override fun onVerDetallesClick() {
            val id = idSeleccionado ?: view.obtenerIdSeleccionado()
            if (id != null) view.navegarADetalle(id)
            else view.mostrarError("Selecciona una variedad primero.")
        }
    }
}