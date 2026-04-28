package com.asisteplus;

import com.asisteplus.models.*;
import com.asisteplus.interfaces.IPersona;

public class Main {

    public static void main(String[] args) {

        Docente docente1 = new Docente(1, "Carlos Ramirez", "carlos@colegio.com", "3001111111");
        Docente docente2 = new Docente(2, "Ana Torres", "ana@colegio.com", "3001111112");

        System.out.println("===== DOCENTES =====");
        docente1.mostrarInfo();
        docente2.mostrarInfo();

        docente1.setEstado("Inactivo");
        System.out.println("Estado actualizado: " + docente1.getEstado());

        Coordinador coord1 = new Coordinador(1, "Mario Gomez", "mario@colegio.com", "3101111111");
        Coordinador coord2 = new Coordinador(2, "Andrea Luna", "andrea@colegio.com", "3101111112");

        System.out.println("\n===== COORDINADORES =====");
        coord1.mostrarInfo();
        coord2.mostrarInfo();

        Acudiente acudiente1 = new Acudiente(1, "Marta Diaz", "marta@gmail.com", "3201111111");
        Acudiente acudiente2 = new Acudiente(2, "Jose Perez", "jose@gmail.com", "3201111112");

        System.out.println("\n===== ACUDIENTES =====");
        acudiente1.mostrarInfo();
        acudiente2.mostrarInfo();

        Curso curso1 = new Curso(1, "6A", "Manana", docente1.getIdDocente());
        Curso curso2 = new Curso(2, "6B", "Manana", docente2.getIdDocente());

        System.out.println("\n===== CURSOS =====");
        curso1.mostrarInfo();
        curso2.mostrarInfo();

        Estudiante est1 = new Estudiante(1, "Juan Perez", "1001", "juan@gmail.com",
                "2010-01-10", curso1.getIdCurso(), acudiente1.getIdAcudiente());
        Estudiante est2 = new Estudiante(2, "Maria Lopez", "1002", "maria@gmail.com",
                "2010-03-15", curso2.getIdCurso(), acudiente2.getIdAcudiente());

        System.out.println("\n===== ESTUDIANTES =====");
        est1.mostrarInfo();
        est2.mostrarInfo();

        est1.setEstado("Inactivo");
        System.out.println("Estado actualizado: " + est1.getEstado());

        SesionAsistencia sesion1 = new SesionAsistencia(1, "2026-04-01", "07:00", "QR",
                "QR001", "link1", docente1.getIdDocente(), curso1.getIdCurso());
        SesionAsistencia sesion2 = new SesionAsistencia(2, "2026-04-01", "07:10", "LINK",
                "QR002", "link2", docente2.getIdDocente(), curso2.getIdCurso());

        System.out.println("\n===== SESIONES DE ASISTENCIA =====");
        sesion1.mostrarInfo();
        sesion2.mostrarInfo();

        Asistencia asistencia1 = new Asistencia(1, "Asistio", est1.getIdEstudiante(), sesion1.getIdSesion());
        Asistencia asistencia2 = new Asistencia(2, "Falta", est2.getIdEstudiante(), sesion2.getIdSesion());

        System.out.println("\n===== ASISTENCIAS =====");
        asistencia1.mostrarInfo();
        asistencia2.mostrarInfo();

        System.out.println("\n===== POLIMORFISMO (IPersona) =====");
        IPersona[] personas = { docente1, coord1, acudiente1, est1 };
        for (IPersona p : personas) {
            p.mostrarInfo();
        }
    }
}
