package org.example.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Getter
@ToString(exclude = {"paciente"})
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
@Entity
public class HistoriaClinica implements Serializable {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 64)
    private String numeroHistoria;

    @OneToOne
    @JoinColumn(name = "paciente_id", nullable = false, unique = true)
    private Paciente paciente;

    @Column(nullable = false)
    private LocalDateTime fechaCreacion;

    @ElementCollection
    @CollectionTable(name = "hc_diagnosticos", joinColumns = @JoinColumn(name = "historia_id"))
    @Column(name = "diagnostico", nullable = false, length = 500)
    private List<String> diagnosticos = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "hc_tratamientos", joinColumns = @JoinColumn(name = "historia_id"))
    @Column(name = "tratamiento", nullable = false, length = 500)
    private List<String> tratamientos = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "hc_alergias", joinColumns = @JoinColumn(name = "historia_id"))
    @Column(name = "alergia", nullable = false, length = 200)
    private List<String> alergias = new ArrayList<>();

    public static class HistoriaClinicaBuilder {
        private Paciente paciente; private LocalDateTime fechaCreacion;
        public HistoriaClinicaBuilder paciente(Paciente p){this.paciente=p;return this;}
        public HistoriaClinicaBuilder fechaCreacion(LocalDateTime f){this.fechaCreacion=f;return this;}
        public HistoriaClinica build(){ return new HistoriaClinica(this); }
    }

    private HistoriaClinica(HistoriaClinicaBuilder b) {
        this.paciente = Objects.requireNonNull(b.paciente, "El paciente no puede ser nulo");
        this.fechaCreacion = b.fechaCreacion != null ? b.fechaCreacion : LocalDateTime.now();
        this.numeroHistoria = generarNumeroHistoria(this.paciente.getDni(), this.fechaCreacion);
    }

    public static HistoriaClinicaBuilder builder(){ return new HistoriaClinicaBuilder(); }

    private String generarNumeroHistoria(String dni, LocalDateTime ts) {
        String stamp = ts.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
        return "HC-" + dni + "-" + stamp;
    }

    public void agregarDiagnostico(String d){ if (valido(d)) diagnosticos.add(d.trim()); }
    public void agregarTratamiento(String t){ if (valido(t)) tratamientos.add(t.trim()); }
    public void agregarAlergia(String a){ if (valido(a)) alergias.add(a.trim()); }

    private boolean valido(String s){ return s != null && !s.trim().isEmpty(); }
}
