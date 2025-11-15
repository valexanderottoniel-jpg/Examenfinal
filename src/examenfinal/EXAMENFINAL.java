/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenfinal;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author valex
 */
public class EXAMENFINAL {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        List<Comida> listaComida = new ArrayList<>();
        Scanner lector = new Scanner(System.in);
        String alimento, pregunta;
        Integer codigo, cantidad, precio, total;
        do {
            System.out.println("Ingrese código: ");
            codigo = lector.nextInt();
            System.out.println("Nombre del Alimento: ");
            alimento = lector.next();
            System.out.println("Ingrese la cantidad: ");
            cantidad = lector.nextInt();
            System.out.println("Ingrese el precio: ");
            precio = lector.nextInt();
            listaComida.add(new Comida(codigo, alimento, cantidad, precio));
            System.out.println("¿Desea continuar?");
            pregunta = lector.next().toUpperCase();
        } while (pregunta.equals("SI"));
        for (Comida comidaVer : listaComida) {
            System.out.println("ID: " + comidaVer.getCodigo());
            System.out.println("ALIMENTO: " + comidaVer.getComida());
            System.out.println("CANTIDAD: " + comidaVer.getCantidad());
            System.out.println("PRECIO: " + comidaVer.getPrecio());
            total=comidaVer.getCantidad()*comidaVer.getPrecio();
            System.out.println("TOTAL: " + total);
        }
    }
    
}