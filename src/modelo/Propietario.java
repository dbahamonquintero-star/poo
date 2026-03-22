/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Marysol
 */
public class Propietario extends Persona {

    private Finca finca;
    private String rol;
    private String password;

    public Propietario() {}

    public Propietario(int id, String nombre, String apellido, String telefono, String correo, String direccion, Finca finca, String rol, String password) {
        super(id, nombre, apellido, telefono, correo, direccion); //super hace que la clase padre se encargue de esos atributos
        this.finca = finca;
        this.rol = rol;
        this.password = password;
    }

    public Finca getFinca() {
        return finca;
    }

    public void setFinca(Finca finca) {
        this.finca = finca;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Propietario{" +
                super.toString() +
                ", finca=" + finca +
                ", rol=" + rol +
                '}';
    }
}
