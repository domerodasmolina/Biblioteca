/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.biblio.clases;

/**
 *
 * @author USER
 */
public class usuario {
    private persona datosPersonales;
    private String nombreUsuario;
    private String correo;
    private String contrasena;  
    
    public usuario() {
    }
    public usuario(String nombre, String apellido, String cedula, int edad, String nombreUsuario, String correo, String contrasena){
        this.datosPersonales = new persona(nombre, apellido, cedula, edad);
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
        this.contrasena = contrasena;
    }
     public void solicitarPrestamo(){
         System.out.println("Solicito un prestamo el Usuario: " + nombreUsuario + "");
     }
      public void devolverLibro(){
          System.out.println("Ha devuelto el libro el Usuario: " +nombreUsuario + "");
      }

    public persona getDatosPersonales() {
        return datosPersonales;
    }

    public void setDatosPersonales(persona datosPersonales) {
        this.datosPersonales = datosPersonales;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
