package com.ejercicios.Productos;

import java.util.Comparator;

public class ProdUtil {

    public static Comparator<Productos> compareByName(){
        return Comparator.comparing(Productos::getNombreProducto);
    }

    public static Comparator<Productos> compareByPrice(){
        return Comparator.comparing(Productos::getPrecio);
    }

    public static Comparator<Productos> compareByStock(){
        return Comparator.comparing(Productos::getStock);
    }

}
