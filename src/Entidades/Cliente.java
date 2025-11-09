package Entidades;

public class Cliente implements Comparable<Cliente> {

    private int ID;
    private String nombre;
    private String apellido;
    private String cedula;
    private int edad;
    private String tipo;
    private String genero;
    private String estado; 

    public Cliente(int ID, String nombre, String apellido, String cedula, int edad, String genero, String tipo) {
        this.ID = ID;
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.edad = edad;
        this.tipo = tipo;
        this.genero = genero;
        this.estado = "ACTIVO";
    }

    public Cliente() {
        this.estado = "ACTIVO";
    }

    // Getters y Setters
    public int getID() { return ID; }
    public void setID(int ID) { this.ID = ID; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public int compareTo(Cliente otro) {
        return this.nombre.compareToIgnoreCase(otro.getNombre());
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + " (" + estado + ")";
    }
}
