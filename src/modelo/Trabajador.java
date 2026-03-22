/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Marysol
 */
public class Trabajador extends Persona {

    private String cargo;
    private double salario;
    private Finca finca;

    public Trabajador() {}

    public Trabajador(int id, String nombre, String apellido, String telefono, String correo, String direccion, String cargo, double salario, Finca finca) {

        super(id, nombre, apellido, telefono, correo, direccion);
        this.cargo = cargo;
        this.salario = salario;
        this.finca = finca;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public Finca getFinca() {
        return finca;
    }

    public void setFinca(Finca finca) {
        this.finca = finca;
    }

    @Override
    public String toString() {
        return "Trabajador{" +
                super.toString() +
                ", cargo=" + cargo +
                ", salario=" + salario +
                ", finca=" + finca +
                '}';
    }
}
