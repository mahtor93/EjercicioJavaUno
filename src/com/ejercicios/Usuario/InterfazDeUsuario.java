package com.ejercicios.Usuario;

import com.ejercicios.Productos.ProdUtil;
import com.ejercicios.Productos.Productos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InterfazDeUsuario {
    // Esta clase se encarga de procesar las listas de productos.
    // Listar en distintos órdenes.
    // Traspasar los productos de una lista a otra si el usuario cuenta con saldo.
    private static final ArrayList<Productos> productList = new ArrayList<>();
    private static final ArrayList<Productos> shoppingList = new ArrayList<>();


    public static void populateList() {
        ArrayList<String> productNames = new ArrayList<>();
        productNames.add("Espada");
        productNames.add("Armadura");
        productNames.add("Poción de Vida");
        productNames.add("Zigurat");

        ArrayList<Integer> stocksProductos = new ArrayList<>();
        stocksProductos.add(7);
        stocksProductos.add(12);
        stocksProductos.add(3);
        stocksProductos.add(9);

        ArrayList<Integer> precioProductos = new ArrayList<>();
        precioProductos.add(5000);
        precioProductos.add(15000);
        precioProductos.add(3500);
        precioProductos.add(25000);

        for (int i = 0; i<productNames.size(); i++) {
            Productos prod = new Productos();
            prod.setNombreProducto(productNames.get(i));
            prod.setPrecio(precioProductos.get(i));
            prod.setStock((stocksProductos.get(i)));
            productList.add(prod);
        }
    }

    public static void printSaludo(Tarjeta card, Scanner scanner){
        System.out.printf("Bienvenido %s\n",card.getTitularTarjeta());
        addSaldo(card,scanner);

    }

    public static boolean printOpciones(Tarjeta card, Scanner scanner){
        System.out.println("Selecciona una opción:");
        System.out.println("a) Listar Productos");
        System.out.println("b) Listar Carrito");
        System.out.println("c) Comprar Producto");
        System.out.println("d) Salir");
        char opt = scanner.next().charAt(0);
        return switch (opt) {
            case 'a' -> printOptions(scanner);
            case 'b' -> printCart();
            case 'c' -> {
                buyProduct(card, scanner);
                yield true;
            }
            case 'd' -> false;
            default -> false;
        };
    }

    public static boolean printOptions(Scanner scanner){
        System.out.println("Selecciona una opción para listar productos:");
        System.out.println("a) Lista ordenados por nombre");
        System.out.println("b) Lista ordenados por precio");
        System.out.println("c) Lista ordenados por stock");
        System.out.println("d) Salir");
        char opt = scanner.next().charAt(0);
        sortList(opt);
        return(opt!='d');
    }

    private static void addSaldo(Tarjeta card, Scanner scanner){
        boolean loop = true;
        while(loop){
            System.out.println("Ingresa el saldo de tu tarjeta:");
            int inputSaldo = scanner.nextInt();
            card.setSaldoTarjeta(inputSaldo);
            loop=(inputSaldo<=0);
        }
    }

    private static void sortList(char opt){
        switch(opt){
            case 'a':
                productList.sort(ProdUtil.compareByName());
                printList(productList);
                break;
            case 'b':
                productList.sort(ProdUtil.compareByPrice());
                printList(productList);
                break;
            case 'c':
                productList.sort(ProdUtil.compareByStock());
                printList(productList);
                break;
            case 'd':
                System.out.println("Cerrando... Adios");
            default:
                break;
        }
    }

    private static boolean printCart(){
        if(shoppingList.isEmpty()){
            System.out.println("La lista está vacía\n");
        }else {
            for(Productos prod: shoppingList){
                System.out.printf("%s, $%d\n",prod.getNombreProducto(), prod.getPrecio());
            }
        }
        return true;
    }

    private static void printList(List<?> list){
        for(Object obj: list){
            System.out.println(obj.toString());
        }
    }

    private static boolean validatePinCard(Tarjeta card, Scanner scanner){
        int intentos = 0;
        while(intentos<3){
            System.out.println("Ingrese el Pin de su Tarjeta");
            int pin = scanner.nextInt();
            if(pin!=card.getPinTarjeta()){
                intentos++;
                System.out.printf("Pin Invalido. Intento %d de 3\n",intentos);

            }else{
                System.out.println("Comprando...\n");
                return true;
            }
        }
        System.out.println("Demasiados errores.\n");
        return false;
    }

    private static void buyProduct(Tarjeta card, Scanner scanner){
        Productos prod = null;
        System.out.println("Escriba el nombre del producto");
        String prodName = scanner.next();

        for(Productos product: productList){
            if(product.getNombreProducto().equals(prodName)){
                prod = product;
                break;
            }
        }
        if(prod==null){
            System.out.println("Producto no encontrado");
            return;
        }

        if(validatePinCard(card,scanner)){
            if((card.getSaldoTarjeta()-prod.getPrecio())<0){
                System.out.println("No puedes comprar el producto\n");
                return;
            }
            if((prod.getStock()-1)<0){
                System.out.println("No quedan más productos\n");
                return;
            }
            card.setSaldoTarjeta(card.getSaldoTarjeta()-prod.getPrecio());
            prod.setStock(prod.getStock()-1);
            System.out.printf("Saldo restante: %d\n",card.getSaldoTarjeta());
            shoppingList.add(prod);
        }
    }


}
