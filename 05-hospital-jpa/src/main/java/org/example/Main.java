package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.example.config.JPAUtil;
import org.example.entidades.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        var emf = JPAUtil.getEmf();
        var em  = JPAUtil.getEntityManager();

        try {
            Hospital hospital = new Hospital.HospitalBuilder()
                    .nombre("Hospital Diego Paroissien")
                    .direccion("Av. San Martín 1234, Mendoza")
                    .telefono("+54 261 555-1234")
                    .build();

            Departamento cardio = new Departamento.DepartamentoBuilder()
                    .nombre("Cardiología").especialidad(EspecialidadMedica.CARDIOLOGIA).build();
            Departamento pedia  = new Departamento.DepartamentoBuilder()
                    .nombre("Pediatría").especialidad(EspecialidadMedica.PEDIATRIA).build();
            Departamento trauma = new Departamento.DepartamentoBuilder()
                    .nombre("Traumatología").especialidad(EspecialidadMedica.TRAUMATOLOGIA).build();

            hospital.agregarDepartamento(cardio);
            hospital.agregarDepartamento(pedia);
            hospital.agregarDepartamento(trauma);

            Sala s101 = cardio.crearSala("101", "Consultorio");
            Sala s201 = pedia.crearSala("201", "Consultorio");
            Sala s301 = trauma.crearSala("301", "Consultorio");

            Medico m1 = Medico.builder()
                    .nombre("Juan").apellido("Pérez").dni("12345678")
                    .fechaNacimiento(LocalDate.of(1980,1,1)).tipoSangre(TipoSangre.O_POS)
                    .numeroMatricula("MP-12345")
                    .especialidad(EspecialidadMedica.CARDIOLOGIA)
                    .build();
            Medico m2 = Medico.builder()
                    .nombre("Ana").apellido("Gómez").dni("23456789")
                    .fechaNacimiento(LocalDate.of(1985,2,2)).tipoSangre(TipoSangre.A_POS)
                    .numeroMatricula("MP-23456")
                    .especialidad(EspecialidadMedica.PEDIATRIA)
                    .build();
            Medico m3 = Medico.builder()
                    .nombre("Luis").apellido("Suárez").dni("34567890")
                    .fechaNacimiento(LocalDate.of(1975,3,3)).tipoSangre(TipoSangre.B_POS)
                    .numeroMatricula("MP-34567")
                    .especialidad(EspecialidadMedica.TRAUMATOLOGIA)
                    .build();

            cardio.agregarMedico(m1);
            pedia.agregarMedico(m2);
            trauma.agregarMedico(m3);

            Paciente p1 = Paciente.builder()
                    .nombre("Cecilia").apellido("Ríos").dni("40111222")
                    .fechaNacimiento(LocalDate.of(1995,4,4)).tipoSangre(TipoSangre.AB_POS)
                    .telefono("2614000001").direccion("Calle A 123")
                    .build();
            Paciente p2 = Paciente.builder()
                    .nombre("Marcos").apellido("Luna").dni("40222333")
                    .fechaNacimiento(LocalDate.of(1993,5,5)).tipoSangre(TipoSangre.O_NEG)
                    .telefono("2614000002").direccion("Calle B 456")
                    .build();
            Paciente p3 = Paciente.builder()
                    .nombre("Julia").apellido("Nievas").dni("40333444")
                    .fechaNacimiento(LocalDate.of(1990,6,6)).tipoSangre(TipoSangre.A_NEG)
                    .telefono("2614000003").direccion("Calle C 789")
                    .build();

            hospital.agregarPaciente(p1);
            hospital.agregarPaciente(p2);
            hospital.agregarPaciente(p3);

            em.getTransaction().begin();
            em.persist(hospital);
            em.getTransaction().commit();

            Cita c1 = Cita.builder().paciente(p1).medico(m1).sala(s101)
                    .fechaHora(LocalDateTime.now().plusDays(1))
                    .costo(new BigDecimal("15000.00"))
                    .estado(EstadoCita.PROGRAMADA)
                    .observaciones("Control general")
                    .build();

            Cita c2 = Cita.builder().paciente(p2).medico(m2).sala(s201)
                    .fechaHora(LocalDateTime.now().plusDays(2))
                    .costo(new BigDecimal("12000.00"))
                    .estado(EstadoCita.PROGRAMADA)
                    .observaciones("Chequeo pediátrico")
                    .build();

            Cita c3 = Cita.builder().paciente(p3).medico(m3).sala(s301)
                    .fechaHora(LocalDateTime.now().plusDays(3))
                    .costo(new BigDecimal("18000.00"))
                    .estado(EstadoCita.PROGRAMADA)
                    .observaciones("Dolor de rodilla")
                    .build();

            em.getTransaction().begin();
            em.persist(c1); em.persist(c2); em.persist(c3);
            em.getTransaction().commit();

            Hospital hFound = em.find(Hospital.class, hospital.getId());
            System.out.println("Hospital encontrado: " + hFound.getNombre());

            TypedQuery<Hospital> qHosp = em.createQuery("SELECT h FROM Hospital h", Hospital.class);
            List<Hospital> hospitales = qHosp.getResultList();
            System.out.println("Hospitales: " + hospitales.size());

            TypedQuery<Medico> qMedEsp = em.createQuery(
                    "SELECT m FROM Medico m WHERE m.especialidad = :esp", Medico.class);
            qMedEsp.setParameter("esp", EspecialidadMedica.CARDIOLOGIA);
            System.out.println("Cardiólogos: " + qMedEsp.getResultList().size());

            TypedQuery<Cita> qCitasOrder = em.createQuery(
                    "SELECT c FROM Cita c ORDER BY c.fechaHora", Cita.class);
            System.out.println("Citas (ordenadas): " + qCitasOrder.getResultList().size());

            TypedQuery<Long> qCountProgramadas = em.createQuery(
                    "SELECT COUNT(c) FROM Cita c WHERE c.estado = :e", Long.class);
            qCountProgramadas.setParameter("e", EstadoCita.PROGRAMADA);
            System.out.println("Citas PROGRAMADAS: " + qCountProgramadas.getSingleResult());

            em.getTransaction().begin();
            c1.setEstado(EstadoCita.COMPLETADA);
            em.merge(c1);
            em.getTransaction().commit();

            long totalPacientes = em.createQuery("SELECT COUNT(p) FROM Paciente p", Long.class).getSingleResult();
            long totalSalas = em.createQuery("SELECT COUNT(s) FROM Sala s", Long.class).getSingleResult();
            long medicosTrauma = em.createQuery(
                            "SELECT COUNT(m) FROM Medico m WHERE m.especialidad = :e", Long.class)
                    .setParameter("e", EspecialidadMedica.TRAUMATOLOGIA).getSingleResult();
            long citasCompletadas = em.createQuery(
                            "SELECT COUNT(c) FROM Cita c WHERE c.estado = :e", Long.class)
                    .setParameter("e", EstadoCita.COMPLETADA).getSingleResult();

            System.out.printf("Pacientes: %d | Salas: %d | Médicos Trauma: %d | Citas COMPLETADAS: %d%n",
                    totalPacientes, totalSalas, medicosTrauma, citasCompletadas);

            System.out.println("SISTEMA EJECUTADO EXITOSAMENTE");

        } catch (Exception ex) {
            ex.printStackTrace();
            System.err.println("ERROR EN EJECUCIÓN: " + ex.getMessage());
        } finally {
            em.close();
            emf.close();
            JPAUtil.close();
        }
    }
}
