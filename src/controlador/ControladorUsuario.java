/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import modelo.Usuario;

/**
 *
 * @author Usuario
 */
public class ControladorUsuario implements ICRUD{
    static ArrayList<Usuario> arreglousu = new ArrayList<Usuario>();

    @Override
    public boolean insertar(Object obj) {
        boolean inserto=false;
        
        Usuario usu = new Usuario();
        usu = (Usuario)obj;
        if(arreglousu.isEmpty())
        {
            arreglousu.add(usu);
            inserto=true;
        }
        else if(!arreglousu.contains(usu))
            arreglousu.add(usu);
            inserto=true;
        
        return inserto;
    }

    @Override
    public Object consultarUno(Object obj) {
        Usuario usu = new Usuario();
        int pos =Collections.binarySearch(arreglousu, usu);
        return arreglousu.get(pos);
    }
    
    @Override
    public void consultarTodos() {
        for (Usuario usuario : arreglousu) {
            System.out.println(usuario.toString());
        }
//        for (int i=0; i< arreglousu.size();i++)
//            System.out.println(arreglousu.get(i).toString());
//                    
    }

    @Override
    public Object modificar(Object obj) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean borrar(Object obj) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void ordenarBurbuja() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void ordenarQuicksort() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void ordenarMersort() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void ordenar() {
         Collections.sort(arreglousu);
    }
    
}
