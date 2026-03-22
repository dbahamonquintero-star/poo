/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import controlador.ControladorUsuario;
import java.util.Scanner;
import modelo.Usuario;

/**
 *
 * @author Usuario
 */
public class VistaUsuario {
    Scanner leerDatos = new Scanner(System.in);
    ControladorUsuario contusu;
    
    public VistaUsuario() {
        
        contusu = new ControladorUsuario();
        insertarDefault();
    }
    
    
    private void insertarDefault(){
        Usuario usu = new Usuario(5, "Lorena", "Uribe", 1110, "lore@gmail.com", "Carrera", 0, "lore123");
        contusu.insertar(usu);
        usu = new Usuario(1, "Ana", "Hurtado", 1110, "ana@gmail.com", "Carrera", 0, "ana123");
        contusu.insertar(usu);
        Usuario usu1 = new Usuario(3, "Pedro", "Montoya", 1110, "pedro@gmail.com", "Carrera", 0, "pedro123");
        contusu.insertar(usu1);
    
    }
    private void insertar(){
        Usuario usu = new Usuario();
        System.out.println("Digite el nombre del Usuario");
        usu.setNombre(leerDatos.next());
        System.out.println("Digite la cedula del Usuario");
        usu.setIdCedula(leerDatos.nextInt());
        System.out.println("Digite el telefono del Usuario");
        usu.setTelefono(leerDatos.nextFloat());
        if(contusu.insertar(usu))
            System.out.println("Usuario Insertado");
        else
            System.out.println("Usuario/No Insertado - Repetido o cédula repetida ");
        contusu.consultarTodos();
      
    }
    
    public void menu(){
        boolean salir=true;
        while(salir)
        {
            System.out.println("Menu Usuarios");
            System.out.println("1. Insertar");
            System.out.println("2. Consultar todos");
             System.out.println("3. Ordenar");
            System.out.println("Digite su opción");
            int val=leerDatos.nextInt();
            switch (val) {
                case 1:
                    insertar();        
                    break;
                case 2:
                    contusu.consultarTodos();
                    break;
                case 3:
                    contusu.ordenar();
                    break;    
                default:
                    System.out.println("Opcion no valida aun");
                    break;
            }
        System.out.println("Desea gestionar mas usaurios S/N");
        String masusu = leerDatos.next();
        if(masusu.equalsIgnoreCase("N")){
            salir = false;
        }   
        Principal pp = new Principal();
        }//Fin del While
        
    }//Fin del Menu
}//Fin de la clase
