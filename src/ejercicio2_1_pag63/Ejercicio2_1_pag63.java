/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2_1_pag63;

import java.util.Scanner; 

public class Ejercicio2_1_pag63 {
//lista de atributos 
//lista de constructores - new Clase (); así se crea un objeto. - this 
//título es nombre Clase (), los atributos son lo que va dentro del paréntesis y su método es el constructor dnd defino todo lo anterior.
//Siempre debo aclarar el tipo de variable
//lista de métodos
    public static void main(String[] args) {
            String nombre;
            String apellido;
            String númeroDocumentoIdentidad;
            int añoNacimiento;
            
            Scanner datos_entrada_teclado = new Scanner (System.in);  //lectura por teclado - lo que en python es input
            //programa de consola
            
            System.out.println("Ingrese el nombre: ");
            nombre= datos_entrada_teclado.next();
            
            System.out.println("Ingrese el apellido: ");
            apellido= datos_entrada_teclado.next();
            
            System.out.println("Ingrese el documento de identidad: ");
            númeroDocumentoIdentidad= datos_entrada_teclado.next();
            
            System.out.println("Ingrese el año de nacimiento: ");
            añoNacimiento= datos_entrada_teclado.nextInt(); //porque es un número entero
        
            Persona persona1= new Persona (nombre, apellido, númeroDocumentoIdentidad, añoNacimiento);
            persona1.mostrar_datos_personales();
    }

}
