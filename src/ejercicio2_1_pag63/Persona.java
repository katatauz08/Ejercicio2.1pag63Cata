/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2_1_pag63;

public class Persona {
    //Atributos de la clase Persona - datos a capturar
    String nombre;
    String apellido;
    String númeroDocumentoIdentidad;
    int añoNacimiento;
    
    //constructor de objetos de la clase Persona
    Persona(String nombre, String apellido, String númeroDocumentoIdentidad, int añoNacimiento) {
        this.nombre = nombre; //se clasifica cada cosa a la instancia que se está creando
        this.apellido = apellido;
        this.númeroDocumentoIdentidad = númeroDocumentoIdentidad;
        this.añoNacimiento = añoNacimiento;
    }
   //método para mostrar características de los objetos
    void mostrar_datos_personales(){
        System.out.println("Nombre = " + nombre);
        System.out.println("Apellido = " + apellido);
        System.out.println("Número de documento de identidad = " + númeroDocumentoIdentidad);
        System.out.println("Año de nacimiento = " + añoNacimiento); 
        System.out.println();
        
    } 
}
       
