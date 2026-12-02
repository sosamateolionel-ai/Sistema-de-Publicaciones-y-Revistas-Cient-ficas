import ClaseHIja.ActaCongreso;
import ClaseHIja.ArticuloIndexado;
import ClaseHIja.TesisDoctoral;
import ClasePadre.PublicacionAcademica;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PublicacionAcademica[] catalogo = {
                new ArticuloIndexado("Optimización de redes neuronales en sistemas embebidos",
                        LocalDate.of(2024, 3, 15), List.of("Gómez, Laura", "Pérez, Carlos"), 12,
                        "Revista de Ingeniería Aplicada", "18(2)", 3.4, "Q1"),
                new ActaCongreso("Modelos de predicción de demanda energética",
                        LocalDate.of(2023, 9, 20),
                        List.of("Díaz, Marta", "Ruiz, Elena", "Torres, Julián"), 8,
                        "Simposio Internacional de Energía y Sociedad", "Lima"),
                new TesisDoctoral("Aprendizaje automático aplicado al diagnóstico por imágenes",
                        LocalDate.of(2021, 12, 10), List.of("Sosa, Ricardo"), 245,
                        "Dra. Valeria Núñez", "Universidad Nacional del Sur Andino"),
                new ActaCongreso("Resumen preliminar de resultados",
                        LocalDate.of(2022, 5, 5), List.of("Ríos, Camila"), 3,
                        "Jornadas de Jóvenes Investigadores", "Córdoba")
        };

        System.out.println("=== CATÁLOGO DE PUBLICACIONES ===\n");
        int indexables = 0;
        for (PublicacionAcademica p : catalogo) {
            p.mostrarFicha();
            System.out.println();
            if (p.validarIndexacion()) indexables++;
        }

        System.out.println("=== REFERENCIAS BIBLIOGRÁFICAS ===");
        for (PublicacionAcademica p : catalogo) {
            System.out.println("[" + p.getFormatoCita() + "] " + p.generarCita());
        }

        System.out.println("\nPublicaciones indexables: " + indexables + " de " + catalogo.length);
    }
}