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
@ToString(exclude = {"departamentos", "pacientes"})
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED, force = true)
@Entity
public class Hospital implements Serializable {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private final String nombre;
    private final String direccion;
    private final String telefono;

    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Departamento> departamentos = new ArrayList<>();

    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Paciente> pacientes = new ArrayList<>();

    private Hospital(HospitalBuilder b) {
        this.nombre = validar(b.nombre, "El nombre del hospital");
        this.direccion = validar(b.direccion, "La dirección");
        this.telefono = validar(b.telefono, "El teléfono");
    }

    public static class HospitalBuilder {
        private String nombre, direccion, telefono;
        public HospitalBuilder nombre(String v){this.nombre=v;return this;}
        public HospitalBuilder direccion(String v){this.direccion=v;return this;}
        public HospitalBuilder telefono(String v){this.telefono=v;return this;}
        public Hospital build(){ return new Hospital(this); }
    }

    public void agregarDepartamento(Departamento d) {
        if (d == null || departamentos.contains(d)) return;
        departamentos.add(d);
        d.setHospital(this);
    }

    public void agregarPaciente(Paciente p) {
        if (p == null || pacientes.contains(p)) return;
        pacientes.add(p);
        p.setHospital(this);
    }

    public List<Departamento> getDepartamentos() { return Collections.unmodifiableList(departamentos); }
    public List<Paciente> getPacientes() { return Collections.unmodifiableList(pacientes); }

    String validar(String v, String campo) {
        Objects.requireNonNull(v, campo + " no puede ser nulo");
        if (v.trim().isEmpty()) throw new IllegalArgumentException(campo + " no puede estar vacío");
        return v;
    }
}
