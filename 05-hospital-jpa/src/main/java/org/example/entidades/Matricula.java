package org.example.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.util.Objects;

@Getter
@ToString
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Matricula implements Serializable {

    @Column(name = "matricula", nullable = false, unique = true, length = 9)
    private String numero;

    public Matricula(String numero) {
        this.numero = validarMatricula(numero);
    }

    private String validarMatricula(String n) {
        Objects.requireNonNull(n, "El número de matrícula no puede ser nulo");
        if (!n.matches("MP-\\d{4,6}")) {
            throw new IllegalArgumentException("Formato de matrícula inválido. Debe ser MP-1234..MP-123456");
        }
        return n;
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Matricula)) return false;
        Matricula that = (Matricula) o;
        return Objects.equals(numero, that.numero);
    }
    @Override public int hashCode() { return Objects.hash(numero); }
}
