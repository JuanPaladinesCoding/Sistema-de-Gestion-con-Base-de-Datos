package Entidades;

public class Empleado implements Comparable<Empleado> {

    private int id;
    private String nombre;
    private String apellido;
    private String cedula;
    private String cargo;
    private String estado; // ACTIVO o INACTIVO

    // --- Constructores ---
    public Empleado(int id, String nombre, String apellido, String cedula, String cargo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.cargo = cargo;
        this.estado = "ACTIVO";
    }

    public Empleado() {
        this.estado = "ACTIVO";
    }

    // --- Getters y Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    // --- Métodos auxiliares ---
    @Override
    public int compareTo(Empleado otro) {
        return this.apellido.compareToIgnoreCase(otro.getApellido());
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + " - " + cargo + " [" + estado + "]";
    }
}
