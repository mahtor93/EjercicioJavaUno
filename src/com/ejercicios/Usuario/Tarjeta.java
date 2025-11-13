package com.ejercicios.Usuario;

public class Tarjeta {
    private int pinTarjeta;
    private int saldoTarjeta;
    private String titularTarjeta;

    public int getPinTarjeta() {
        return pinTarjeta;
    }

    public void setPinTarjeta(int pinTarjeta) {
        if(pinTarjeta<1000 || pinTarjeta>9999){
            System.out.println("El pin debe ser de 4 números");
            return;
        }
        this.pinTarjeta = pinTarjeta;
    }

    public int getSaldoTarjeta() {
        return saldoTarjeta;
    }

    public void setSaldoTarjeta(int saldoTarjeta) {
        if(saldoTarjeta<0){
            System.out.println("No puede añadir ese saldo\n");
            return;
        }
        this.saldoTarjeta = saldoTarjeta;
    }

    public String getTitularTarjeta() {
        return titularTarjeta;
    }

    public void setTitularTarjeta(String titularTarjeta) {
        this.titularTarjeta = titularTarjeta;
    }
}
