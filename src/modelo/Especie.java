/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Unalman
 */
public class Especie implements Comparable<Especie>{

    private int id;
    private String nombreComun;
    private String nombreCientifico;
    private String rutaFoto;
    private Patologia patologia; // opcional (enfermedad asociada)

    // Constructor vacío
    public Especie() {
    }

    // Constructor con parámetros
    public Especie(int id, String nombreComun, String nombreCientifico,String rutaFoto, Patologia patologia) {
        this.id = id;
        this.nombreComun = nombreComun;
        this.nombreCientifico = nombreCientifico;
        this.rutaFoto = rutaFoto;
        this.patologia = patologia;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreComun() {
        return nombreComun;
    }

    public void setNombreComun(String nombreComun) {
        this.nombreComun = nombreComun;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }

    public String getRutaFoto() {
        return rutaFoto;
    }

    public void setRutaFoto(String rutaFoto) {
        this.rutaFoto = rutaFoto;
    }

    public Patologia getPatologia() {
        return patologia;
    }

    public void setPatologia(Patologia patologia) {
        this.patologia = patologia;
    }

    // toString
    @Override
    public String toString() {
        return "Especie{" +
                "id=" + id +
                ", nombreComun='" + nombreComun + '\'' +
                ", nombreCientifico='" + nombreCientifico + '\'' +
                ", rutaFoto='" + rutaFoto + '\'' +
                ", patologia='" + patologia + '\'' +
                '}';
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 59 * hash + this.id;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Especie other = (Especie) obj;
        return this.id == other.id;
    }

    @Override
    public int compareTo(Especie o) {
        if(this.equals(o))
             return 0;
         else if(this.id > o.id)
             return 1;
         else
             return -1;  
    }
    
}
