package org.example.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.Builder;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Getter
@ToString(exclude = {"departamento", "citas"})
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED, force = true)
@Entity
public class Sala implements Serializable {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private final String numero;

    @Column(nullable = false)
    private final String tipo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "departamento_id", nullable = false)
    private final Departamento departamento;

    @OneToMany(mappedBy = "sala", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Cita> citas = new ArrayList<>();

    @Builder
    private Sala(String numero, String tipo, Departamento departamento) {
        this.numero = validar(numero, "El número de sala");
        this.tipo = validar(tipo, "El tipo de sala");
        this.departamento = Objects.requireNonNull(departamento, "El departamento no puede ser nulo");
    }

    public void addCita(Cita c) {
        if (c == null) return;
        if (!citas.contains(c)) {
            citas.add(c);
            c.setSala(this);
        }
    }

    public List<Cita> getCitas(){ return Collections.unmodifiableList(citas); }

    String validar(String v, String campo){
        Objects.requireNonNull(v, campo + " no puede ser nulo");
        if (v.trim().isEmpty()) throw new IllegalArgumentException(campo + " no puede estar vacío");
        return v;
    }
}
