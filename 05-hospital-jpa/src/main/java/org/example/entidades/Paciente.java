package org.example.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@Setter
@ToString(callSuper = true, exclude = {"hospital", "historiaClinica", "citas"})
@SuperBuilder
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
@Entity
public class Paciente extends Persona implements Serializable {

    private String telefono;
    private String direccion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hospital_id")
    private Hospital hospital;

    @OneToOne(mappedBy = "paciente", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private HistoriaClinica historiaClinica;

    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cita> citas;

    protected Paciente(PacienteBuilder<?, ?> b) {
        super(b);
        this.telefono = validar(b.telefono, "El teléfono");
        this.direccion = validar(b.direccion, "La dirección");
        this.historiaClinica = HistoriaClinica.builder().paciente(this).build();
        this.citas = new ArrayList<>();
    }

    public void addCita(Cita c) {
        if (c == null) return;
        if (citas == null) citas = new ArrayList<>();
        if (!citas.contains(c)) {
            citas.add(c);
            c.setPaciente(this);
        }
    }

    String validar(String v, String campo){
        Objects.requireNonNull(v, campo + " no puede ser nulo");
        if (v.trim().isEmpty()) throw new IllegalArgumentException(campo + " no puede estar vacío");
        return v;
    }
}
