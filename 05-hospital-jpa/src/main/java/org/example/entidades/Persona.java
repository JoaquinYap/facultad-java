package org.example.entidades;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Getter
@Setter
@ToString
@SuperBuilder
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
@MappedSuperclass
public abstract class Persona implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    protected String nombre;
    protected String apellido;
    protected String dni;
    protected LocalDate fechaNacimiento;
    protected TipoSangre tipoSangre;

    protected Persona(PersonaBuilder<?, ?> b) {
        this.nombre = validarNoVacio(b.nombre, "El nombre");
        this.apellido = validarNoVacio(b.apellido, "El apellido");
        this.dni = validarDni(b.dni);
        this.fechaNacimiento = Objects.requireNonNull(b.fechaNacimiento, "La fecha de nacimiento no puede ser nula");
        this.tipoSangre = Objects.requireNonNull(b.tipoSangre, "El tipo de sangre no puede ser nulo");
    }

    protected String validarDni(String dni) {
        Objects.requireNonNull(dni, "DNI no puede ser null");
        if (!dni.matches("\\d{7,8}")) {
            throw new IllegalArgumentException("DNI inválido");
        }
        return dni;
    }

    protected String validarNoVacio(String v, String campo) {
        Objects.requireNonNull(v, campo + " no puede ser null");
        if (v.trim().isEmpty()) throw new IllegalArgumentException(campo + " no puede estar vacío");
        return v;
    }
}
