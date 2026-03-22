/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.util.ArrayList;
/**
 *
 * @author Unalman
 */
public class Finca implements Comparable<Finca>{
    private int idFinca;
    private String nombreFinca;
    private Usuario propietario; 
    private String direccionFinca; 
    private String  ciudad;
    ArrayList<Especie> arregloespecies;

    public Finca() {
    }

    public Finca(int idFinca, String nombreFinca, Usuario propietario, String direccionFinca, String ciudad, ArrayList<Especie> arregloespecies) {
        this.idFinca = idFinca;
        this.nombreFinca = nombreFinca;
        this.propietario = propietario;
        this.direccionFinca = direccionFinca;
        this.ciudad = ciudad;
        this.arregloespecies = arregloespecies;
    }

    public int getIdFinca() {
        return idFinca;
    }

    public void setIdFinca(int idFinca) {
        this.idFinca = idFinca;
    }

    public String getNombreFinca() {
        return nombreFinca;
    }

    public void setNombreFinca(String nombreFinca) {
        this.nombreFinca = nombreFinca;
    }

    public Usuario getPropietario() {
        return propietario;
    }

    public void setPropietario(Usuario propietario) {
        this.propietario = propietario;
    }

    public String getDireccionFinca() {
        return direccionFinca;
    }

    public void setDireccionFinca(String direccionFinca) {
        this.direccionFinca = direccionFinca;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public ArrayList<Especie> getArregloespecies() {
        return arregloespecies;
    }

    public void setArregloespecies(ArrayList<Especie> arregloespecies) {
        this.arregloespecies = arregloespecies;
    }

    @Override
    public String toString() {
        return "Finca{" + "idFinca=" + idFinca + ", nombreFinca=" + nombreFinca + ", propietario=" + propietario + ", direccionFinca=" + direccionFinca + ", ciudad=" + ciudad + ", arregloespecies=" + arregloespecies + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 41 * hash + this.idFinca;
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
        final Finca other = (Finca) obj;
        return this.idFinca == other.idFinca;
    }

    @Override
    public int compareTo(Finca o) {
        if(this.equals(o))
             return 0;
         else if(this.idFinca > o.idFinca)
             return 1;
         else
             return -1;  
    }

}
