

package com.unida.proyecto1_poo_avanzado;

public class Proyecto1_POO_Avanzado {
    public static void main(String[] args) {
        Pagable emp = new EmpleadoAsalariado("Derlis Caballero", 4500000.0);
        System.out.println("Sueldo liquidado: Gs. " + emp.calcularSueldo());
    }
}
