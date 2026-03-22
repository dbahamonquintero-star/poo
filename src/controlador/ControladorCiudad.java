 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import java.util.Collections;
import modelo.Ciudad;

/**
 *
 * @author Marysol
 */
public class ControladorCiudad implements ICRUD{

    private ArrayList<Ciudad> lista = new ArrayList<>();

    // ================= INSERTAR =================
    @Override
    public boolean insertar(Object obj) {

        Ciudad ciudad = (Ciudad) obj;

        if (!lista.contains(ciudad)) {
            lista.add(ciudad);
            ordenarBurbuja();
            return true;
        }

        return false;
    }

    // ================= BUSCAR (BINARIA) =================
    @Override
    public Object consultarUno(Object obj) {

        Ciudad ciudad = (Ciudad) obj;

        ordenarBurbuja();

        int pos = Collections.binarySearch(lista, ciudad);

        if (pos >= 0) {
            return lista.get(pos);
        }

        return null;
    }

    // ================= MOSTRAR TODOS =================
    @Override
    public void consultarTodos() {

        for (Ciudad c : lista) {
            System.out.println(c.toString());
        }
    }

    // ================= MODIFICAR =================
    @Override
    public Object modificar(Object obj) {

        Ciudad ciudad = (Ciudad) obj;

        Ciudad encontrada = (Ciudad) consultarUno(ciudad);

        if (encontrada != null) {

            encontrada.setNombre(ciudad.getNombre());
            encontrada.setPais(ciudad.getPais());

            return encontrada;
        }

        return null;
    }

    // ================= BORRAR =================
    @Override
    public boolean borrar(Object obj) {

        Ciudad ciudad = (Ciudad) obj;

        Ciudad encontrada = (Ciudad) consultarUno(ciudad);

        if (encontrada != null) {
            lista.remove(encontrada);
            return true;
        }

        return false;
    }

    // ================= ORDENAR =================
    @Override
    public void ordenar() {
        ordenarBurbuja();
    }

    // ================= BURBUJA =================
    @Override
    public void ordenarBurbuja() {

        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - i - 1; j++) {

                if (lista.get(j).getId() > lista.get(j + 1).getId()) {

                    Ciudad aux = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, aux);
                }
            }
        }
    }

    // No se usan en este corte
    @Override
    public void ordenarQuicksort() {}

    @Override
    public void ordenarMersort() {}
}