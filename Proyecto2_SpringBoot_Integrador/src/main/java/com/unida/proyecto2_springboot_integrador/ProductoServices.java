package com.unida.proyecto2_springboot_integrador;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductoServices {
    private List<Producto> lista = new ArrayList<>();

    public List<Producto> obtenerTodos() {
        return lista;
    }

    public Producto guardar(Producto p) {
        lista.add(p);
        return p;
    }
}