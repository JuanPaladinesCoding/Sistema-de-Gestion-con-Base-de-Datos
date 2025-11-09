/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Validaciones;

import Entidades.Cliente;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

/**
 *
 * @author PC TECHNOLOGY
 */
public class vdatoscliente {
    //Encargado de validar que el texto no tenga caracteres especiales 
    public static boolean validarTexto(String texto) {
        String regex = "^[a-zA-Z]+( [a-zA-Z]+)*$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(texto);
        return texto != null && !texto.trim().isEmpty() && matcher.matches();
    }
    //Encargado de Validar una cedula de identidad Ecuatoriana
    public static boolean validarCedula(String cedula) {
    int provincia;
    int tercerDigito;

    try {
        provincia = Integer.parseInt(cedula.substring(0, 2));
        tercerDigito = Character.getNumericValue(cedula.charAt(2));
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Por favor ingrese una cédula ecuatoriana válida");
        return false;
    }

    if (cedula.trim().isEmpty() || cedula.length() != 10 || provincia < 1 || provincia > 24 || tercerDigito >= 6) {
        JOptionPane.showMessageDialog(null, "Por favor ingrese una cédula ecuatoriana válida");
        return false;
    }

    int suma = 0;
    for (int i = 0; i < 9; i++) {
        int digito = Character.getNumericValue(cedula.charAt(i));
        if (i % 2 == 0) {
            digito *= 2;
            if (digito >= 10) {
                digito -= 9;
            }
        }
        suma += digito;
    }

    int modulo = suma % 10;
    int digitoVerificador = (modulo == 0) ? 0 : 10 - modulo;

    boolean valido = digitoVerificador == Character.getNumericValue(cedula.charAt(9));
    if (!valido) {
        JOptionPane.showMessageDialog(null, "Por favor ingrese una cédula ecuatoriana válida");
    }
    return valido;
}
    //Encargado de Validar un Correo electronico
    public static boolean validarCorreo(String correo) {
        String regex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(correo);
        return correo != null && !correo.trim().isEmpty() && matcher.matches();
    }
    //Encargado de Validar un Telefono Ecuatoriano
    public static boolean validarTelefono(String telefono) {
        String regex = "^(09)[0-9]{8}$|^(02)[0-9]{8}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(telefono);
        return telefono != null && !telefono.trim().isEmpty() && matcher.matches();
    }
    //Encargado de Validar una fecha de inicio respecto a la final
    public static boolean esFechaValida(String fechaInicio, String fechaFinal) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
            sdf.setLenient(false);
            Date inicio = sdf.parse(fechaInicio);
            Date fin = sdf.parse(fechaFinal);
            return fin.after(inicio) && fechaFinal != null && !fechaFinal.trim().isEmpty() && fechaFinal.matches("\\d{4}/\\d{2}/\\d{2}");
        } catch (ParseException e) {
            return false;
        }
    }
    //Encargado de Validar una Fecha
    public static boolean validarFecha(String fecha) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        try {
            if (fecha != null && !fecha.trim().isEmpty() && fecha.matches("\\d{4}/\\d{2}/\\d{2}")){
                return true;
            }
            LocalDate.parse(fecha, formatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    //Encargado de Validar un entero
    public static boolean validarEntero(String numero) {
        if (numero == null || numero.trim().isEmpty() || !Pattern.matches("\\d+", numero) || !(Integer.parseInt(numero)>0)) {
            return false;
        }
        int aux = Integer.parseInt(numero);
        return aux > 0; 
    }
    //Encargado de Validar un Decimal
    public static boolean validarDecimal(String numero) {
        if (numero == null || numero.trim().isEmpty() || !(Double.parseDouble(numero)>0)) {
            return false;
        }
        if (Pattern.matches("-?\\d+(\\.\\d+)?", numero) || Pattern.matches("\\d+", numero)){
            return true;
        }
        return true;
    }
    //Encargado de Validar la Edad de un cliente 
    public static boolean validarEdad(int edad) {
    if( edad >= 1 && edad <= 100){
        
    return true;
    
    }
    else{
    JOptionPane.showMessageDialog(null,"La edad ingresada debe de ser un numero entre 1 y 100");
    return false;
    }
    
    }
    //Validacion General de un Cliente
    public static boolean validarCliente(String nombre, String apellido, String cedula, String genero,int edad){
     return validarTexto(nombre) &&
           validarTexto(apellido) &&
           validarCedula(cedula) &&
           validarEdad(edad);
}
}
