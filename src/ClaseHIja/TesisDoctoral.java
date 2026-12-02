package ClaseHIja;

import ClasePadre.PublicacionAcademica;

import java.time.LocalDate;
import java.util.List;

public class TesisDoctoral extends PublicacionAcademica {
    private String director;
    private String universidad;

    public TesisDoctoral(String titulo, LocalDate fechaPublicacion, List<String> autores,
                         int numeroPaginas, String director, String universidad) {
        super(titulo, fechaPublicacion, autores, numeroPaginas);
        this.director = director;
        this.universidad = universidad;
    }

    public String getDirector() { return director; }
    public String getUniversidad() { return universidad; }

    @Override
    public String getTipo() { return "TESIS DOCTORAL"; }

    @Override
    public String getFormatoCita() { return "APA"; }

    // Se indexa en el repositorio si tiene director y universidad otorgante
    @Override
    public boolean validarIndexacion() {
        return tieneMetadatosCompletos() && !director.isBlank() && !universidad.isBlank();
    }

    // APA: Autor (año). Título [Tesis doctoral, Universidad].
    @Override
    public String generarCita() {
        return formatearAutoresApa() + " (" + getAnio() + "). " + titulo +
                " [Tesis doctoral, " + universidad + "].";
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Director: " + director + " | Universidad: " + universidad);
    }
}