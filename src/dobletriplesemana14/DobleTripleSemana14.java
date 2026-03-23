/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dobletriplesemana14;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class DobleTripleSemana14 {
// Función que calcula el doble de un número
    // Parámetro: numero (int)
    // Retorna: el doble del número (int)
    public static int calcularDoble(int numero) {
        return numero * 2; // operación y retorno directo
    }

    // Función que calcula el triple de un número
    // Parámetro: numero (int)
    // Retorna: el triple del número (int)
    public static int calcularTriple(int numero) {
        return numero * 3; // operación y retorno directo
    }
   
    public static void main(String[] args) {
         // Solicitar número al usuario
        try (Scanner entrada = new Scanner(System.in)) {
            // Solicitar número al usuario
            System.out.println("=== CÁLCULO DEL DOBLE Y TRIPLE DE UN NÚMERO ===");
            System.out.print("Ingrese un número entero: ");
            int numero = entrada.nextInt();
            // Llamadas a las funciones
            int doble = calcularDoble(numero);
            int triple = calcularTriple(numero);
            // Mostrar resultados en pantalla
            System.out.println("El doble de " + numero + " es: " + doble);
            System.out.println("El triple de " + numero + " es: " + triple);
            // Cerrar el scanner
        }
    }
    
}
