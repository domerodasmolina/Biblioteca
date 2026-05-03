/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.biblio.clases;
import java.time.LocalDate;
/**
 *
 * @author USER
 */
public class prestamo {
    private int codigo;
    private LocalDate fechaIni;
    private LocalDate fechaFin;
    private usuario usuario; // El préstamo conoce al Usuario
    private Libro libro;
    
    public prestamo(int codigo, LocalDate fechaIni, LocalDate fechaFin) {
        this.codigo = codigo;
        this.fechaIni = fechaIni;
        this.fechaFin = fechaFin;
    }
    public void registrarUsuario(Usuario usuario) {
        this.usuario = usuario;
        System.out.println(" " + usuario.getNombreUsuario() + " registrado en el préstamo.");
    }
    public void registrarLibro(Libro libro) {
        this.libro = libro;
        System.out.println("" + libro.getTitulo() + " registrado en el préstamo.");
    }
    public void cerrarPrestamo() {
        System.out.println("Préstamo con código " + codigo + " cerrado exitosamente.");
    }
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public LocalDate getFechaIni() {
        return fechaIni;
    }

    public void setFechaIni(LocalDate fechaIni) {
        this.fechaIni = fechaIni;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(usuario usuario) {
        this.usuario = usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

}
