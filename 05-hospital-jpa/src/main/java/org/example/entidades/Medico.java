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
@ToString(callSuper = true, exclude = {"departamento", "citas"})
@SuperBuilder
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
@Entity
public class Medico extends Persona implements Serializable {

    @Embedded
    private Matricula matricula;

    @Enumerated(EnumType.STRING)
    private EspecialidadMedica especialidad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "departamento_id")
    private Departamento departamento;

    @OneToMany(mappedBy = "medico", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cita> citas;

    protected Medico(MedicoBuilder<?, ?> b) {
        super(b);
        this.matricula = new Matricula(Objects.requireNonNull(b.numeroMatricula, "La matrícula no puede ser nula"));
        this.especialidad = Objects.requireNonNull(b.especialidad, "La especialidad no puede ser nula");
        this.citas = new ArrayList<>();
    }

    public void addCita(Cita c) {
        if (c == null) return;
        if (citas == null) citas = new ArrayList<>();
        if (!citas.contains(c)) {
            citas.add(c);
            c.setMedico(this);
        }
    }

    public static abstract class MedicoBuilder<C extends Medico, B extends MedicoBuilder<C,B>>
            extends PersonaBuilder<C,B> {
        private String numeroMatricula;
        private EspecialidadMedica especialidad;
        public B numeroMatricula(String m){this.numeroMatricula=m;return self();}
        public B especialidad(EspecialidadMedica e){this.especialidad=e;return self();}
    }
}
