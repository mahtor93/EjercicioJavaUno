package com.ejercicios.Productos;

public class Productos {
    private int stock;
    private int precio;
    private String nombreProducto;

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if(stock<0){
            System.out.printf("Como es posible que haya %d productos??",precio);
            return;
        }
        this.stock = stock;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        if(precio<0){
            System.out.printf("El producto no puede costar $%d !!", precio);
            return;
        }
        this.precio = precio;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    @Override
    public String toString() {
        return String.format("Nombre: %s\n Precio: $%d\n Stock: %d\n",this.nombreProducto, this.precio, this.stock);
    }



}
