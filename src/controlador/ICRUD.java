/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package controlador;

/**
 *
 * @author Usuario
 */
/*
Una interface todos sus metodos son abstractos
Un méto abstracto no tiene comportamiento
los modificadores que puede tener los métodos de una interface
privado = NO
protegido = NO
Sin Modificador= SI
publico =SI
*/
public interface ICRUD {
    public boolean insertar(Object obj);//Create
    public Object consultarUno(Object obj);//Read
    public void consultarTodos();//Read
    public Object modificar(Object obj);//Update
    public boolean borrar(Object obj);//Update
    public void ordenar();
    public void ordenarBurbuja();//Sort
    public void ordenarQuicksort();//Sort
    public void ordenarMersort();//Sort
    
    
    
    
    
}
