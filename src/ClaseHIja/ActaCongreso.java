package ClaseHIja;

import ClasePadre.PublicacionAcademica;

import java.time.LocalDate;
import java.util.List;

public class ActaCongreso extends PublicacionAcademica {
    private static final int MIN_PAGINAS_TRABAJO_COMPLETO = 4; // menos de eso es solo un resumen

    private String nombreSimposio;
    private String ciudadSede;

    public ActaCongreso(String titulo, LocalDate fechaPublicacion, List<String> autores,
                        int numeroPaginas, String nombreSimposio, String ciudadSede) {
        super(titulo, fechaPublicacion, autores, numeroPaginas);
        this.nombreSimposio = nombreSimposio;
        this.ciudadSede = ciudadSede;
    }

    public String getNombreSimposio() { return nombreSimposio; }
    public String getCiudadSede() { return ciudadSede; }

    @Override
    public String getTipo() { return "ACTA DE CONGRESO"; }

    @Override
    public String getFormatoCita() { return "IEEE"; }

    // Solo se indexan los trabajos completos, no los resúmenes
    @Override
    public boolean validarIndexacion() {
        return tieneMetadatosCompletos() && numeroPaginas >= MIN_PAGINAS_TRABAJO_COMPLETO;
    }

    // IEEE: A. Autor, B. Autor, "Título," in Proc. Simposio, Ciudad, año.
    @Override
    public String generarCita() {
        return formatearAutoresIeee() + ", \"" + titulo + ",\" in Proc. " +
                nombreSimposio + ", " + ciudadSede + ", " + getAnio() + ".";
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Simposio: " + nombreSimposio + " | Sede: " + ciudadSede);
    }
}