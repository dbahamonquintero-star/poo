package vista;
import java.util.Scanner;
import vista.VistaUsuario;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author Usuario
 */
public class Principal {

    public void menu(){
    System.out.println("Menu Principal");
        System.out.println("1. Gestion Usuarios");
        System.out.println("2. Gestion de Fincas");
        System.out.println("3. Gestion de Especies");
        System.out.println("Digite su opción");
        Scanner leerDatos = new Scanner(System.in);
        int val=leerDatos.nextInt();
        switch (val) {
            case 1:
                VistaUsuario vu = new VistaUsuario();
                vu.menu();
                break;
            case 2:
                System.out.println("No implementado aun");
                break;
            default:
                System.out.println("Opcion no valida aun");
                break;
        }
    }
    public static void main(String[] args) {
        Principal pp = new Principal();
        pp.menu();
    }
    
}
