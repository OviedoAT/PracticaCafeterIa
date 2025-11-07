package com.example.practicacafetera.Modelo

class Repositorio {
    fun obtenerVariedadesDeCafe(): List<VariedadCafe> {
        return listOf(
            VariedadCafe(1, "Espresso Americano", "Clásico café americano, suave y aromático.", 2.50, 100),
            VariedadCafe(2, "Latte Macchiato", "Leche manchada con un toque de espresso.", 3.50, 80),
            VariedadCafe(3, "Mocha", "Mezcla de espresso, chocolate y leche vaporizada.", 4.00, 60),
            VariedadCafe(4, "Cappuccino", "Espresso, leche vaporizada y abundante espuma.", 3.25, 75),
            VariedadCafe(5, "Cold Brew", "Infusión en frío 12h, intenso y bajo en acidez.", 4.50, 50),
            VariedadCafe(6, "Caramel Frappé", "Bebida helada con sirope de caramelo.", 5.00, 40),
            VariedadCafe(7, "Geisha de Panamá", "Exótico, notas florales y afrutadas.", 8.00, 15),
            VariedadCafe(8, "Bourbon Rojo", "Origen único, cuerpo medio, frutos rojos.", 5.50, 30),
            VariedadCafe(9, "Kopi Luwak", "Exótico de Indonesia, procesado por civetas.", 15.00, 10),
            VariedadCafe(10, "Ristretto", "Espresso corto y muy concentrado.", 2.25, 90)
        )
    }

    fun obtenerPorId(id: Int): VariedadCafe? =
        obtenerVariedadesDeCafe().firstOrNull { it.id == id }
}