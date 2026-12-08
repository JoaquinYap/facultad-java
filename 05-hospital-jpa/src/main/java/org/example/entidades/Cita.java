package org.example.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;

@Getter
@Setter
@ToString(exclude = {"paciente", "medico", "sala"})
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
@Entity
public class Cita implements Serializable {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "medico_id", nullable = false)
    private Medico medico;

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "sala_id", nullable = false)
    private Sala sala;

    @Column(nullable = false)
    private LocalDateTime fechaHora;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal costo;

    @Enumerated(EnumType.STRING)
    private EstadoCita estado;

    private String observaciones;

    public static class CitaBuilder {
        private Paciente paciente; private Medico medico; private Sala sala;
        private LocalDateTime fechaHora; private BigDecimal costo;
        private EstadoCita estado; private String observaciones;
        public CitaBuilder paciente(Paciente v){this.paciente=v;return this;}
        public CitaBuilder medico(Medico v){this.medico=v;return this;}
        public CitaBuilder sala(Sala v){this.sala=v;return this;}
        public CitaBuilder fechaHora(LocalDateTime v){this.fechaHora=v;return this;}
        public CitaBuilder costo(BigDecimal v){this.costo=v;return this;}
        public CitaBuilder estado(EstadoCita v){this.estado=v;return this;}
        public CitaBuilder observaciones(String v){this.observaciones=v;return this;}
        public Cita build(){ return new Cita(this); }
    }
    public static CitaBuilder builder(){ return new CitaBuilder(); }

    private Cita(CitaBuilder b) {
        this.paciente = Objects.requireNonNull(b.paciente, "El paciente no puede ser nulo");
        this.medico = Objects.requireNonNull(b.medico, "El médico no puede ser nulo");
        this.sala = Objects.requireNonNull(b.sala, "La sala no puede ser nula");
        this.fechaHora = Objects.requireNonNull(b.fechaHora, "La fecha y hora no pueden ser nulas");
        this.costo = Objects.requireNonNull(b.costo, "El costo no puede ser nulo");
        this.estado = b.estado != null ? b.estado : EstadoCita.PROGRAMADA;
        this.observaciones = b.observaciones != null ? b.observaciones : "";

        this.paciente.addCita(this);
        this.medico.addCita(this);
        this.sala.addCita(this);
    }

    public String toCsvString() {
        return String.format("%s,%s,%s,%s,%s,%s,%s",
                paciente.getDni(),
                medico.getDni(),
                sala.getNumero(),
                fechaHora.toString(),
                costo.toString(),
                estado.name(),
                observaciones.replaceAll(",", ";"));
    }

    public static Cita fromCsvString(String csvString,
                                     Map<String, Paciente> pacientes,
                                     Map<String, Medico> medicos,
                                     Map<String, Sala> salas) throws CitaException {
        String[] v = csvString.split(",");
        if (v.length != 7) throw new CitaException("Formato de CSV inválido para Cita: " + csvString);
        var p = pacientes.get(v[0]); var m = medicos.get(v[1]); var s = salas.get(v[2]);
        if (p == null) throw new CitaException("Paciente no encontrado: " + v[0]);
        if (m == null) throw new CitaException("Médico no encontrado: " + v[1]);
        if (s == null) throw new CitaException("Sala no encontrada: " + v[2]);
        return Cita.builder()
                .paciente(p).medico(m).sala(s)
                .fechaHora(LocalDateTime.parse(v[3]))
                .costo(new java.math.BigDecimal(v[4]))
                .estado(EstadoCita.valueOf(v[5]))
                .observaciones(v[6].replaceAll(";", ","))
                .build();
    }
}
