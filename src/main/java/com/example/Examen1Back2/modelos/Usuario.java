package com.example.Examen1Back2.modelos;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Colum(name = "id_usuario")
    private Integer id;

    @Colum(nullable = false, length = 100)
    private String nombre;

    @Colum(name = "correo_electronico", unique = true)
    private String correoElectronico;
    private String contrasena;
    private String telefono;

    @Enumerated(EnumType.STRING)
    private String tipoUsuario;

    //Estableciendo la relacion uno a uno con la tabla docente
    @OneToOne(mappedBy = "usuario")
    @JsonBackReference(value = "docente-usuario")
    //El tipo no es docente debe ser String
    private String docente;

    public Usuario() {
    }

    //se añade el constructor con los aributos, tambien le faltaba el docente al constructor, se le cambio el nombre
    //a la contraseña por (contrasena).
    public Usuario(Integer id, String nombre, String correoElectronico, String contrasena, String telefono, String tipoUsuario, String docente) {
        this.id = id;
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
        this.contrasena = contrasena;
        this.telefono = telefono;
        this.String = tipoUsuario;
        this.String = docente;
    }
    //se añade get and setter

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getDocente() {
        return docente;
    }

    public void setDocente(String docente) {
        this.docente = docente;
    }
}