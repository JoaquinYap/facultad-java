package org.example.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Getter
@ToString(exclude = {"hospital", "medicos", "salas"})
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED, force = true)
@Entity
public class Departamento implements Serializable {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private final String nombre;

    @Enumerated(EnumType.STRING)
    private final EspecialidadMedica especialidad;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hospital_id", nullable = false)
    private Hospital hospital;

    @OneToMany(mappedBy = "departamento", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Medico> medicos = new ArrayList<>();

    @OneToMany(mappedBy = "departamento", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Sala> salas = new ArrayList<>();

    private Departamento(DepartamentoBuilder b) {
        this.nombre = validar(b.nombre, "El nombre del departamento");
        this.especialidad = Objects.requireNonNull(b.especialidad, "La especialidad no puede ser nula");
    }

    public static class DepartamentoBuilder {
        private String nombre; private EspecialidadMedica especialidad;
        public DepartamentoBuilder nombre(String v){this.nombre=v;return this;}
        public DepartamentoBuilder especialidad(EspecialidadMedica v){this.especialidad=v;return this;}
        public Departamento build(){ return new Departamento(this); }
    }

    public void setHospital(Hospital h) {
        if (this.hospital == h) return;
        if (this.hospital != null) { this.hospital.getDepartamentos().remove(this); }
        this.hospital = h;
        if (h != null && !h.getDepartamentos().contains(this)) { h.agregarDepartamento(this); }
    }

    public void agregarMedico(Medico m) {
        if (m == null) return;
        if (m.getEspecialidad() != this.especialidad)
            throw new IllegalArgumentException("Especialidad incompatible");
        if (!medicos.contains(m)) {
            medicos.add(m);
            m.setDepartamento(this);
        }
    }

    public Sala crearSala(String numero, String tipo) {
        Sala s = Sala.builder().numero(numero).tipo(tipo).departamento(this).build();
        salas.add(s);
        return s;
    }

    public List<Medico> getMedicos(){ return Collections.unmodifiableList(medicos); }
    public List<Sala> getSalas(){ return Collections.unmodifiableList(salas); }

    String validar(String v, String campo) {
        Objects.requireNonNull(v, campo + " no puede ser nulo");
        if (v.trim().isEmpty()) throw new IllegalArgumentException(campo + " no puede estar vacío");
        return v;
    }
}
