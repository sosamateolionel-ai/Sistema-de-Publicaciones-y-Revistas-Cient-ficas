package ClaseHIja;

import ClasePadre.PublicacionAcademica;

import java.time.LocalDate;
import java.util.List;

public class ArticuloIndexado extends PublicacionAcademica {
    private String revista;
    private String volumen;        // por ejemplo "18(2)"
    private double factorImpacto;
    private String cuartil;        // "Q1" a "Q4"

    public ArticuloIndexado(String titulo, LocalDate fechaPublicacion, List<String> autores,
                            int numeroPaginas, String revista, String volumen,
                            double factorImpacto, String cuartil) {
        super(titulo, fechaPublicacion, autores, numeroPaginas);
        this.revista = revista;
        this.volumen = volumen;
        this.factorImpacto = factorImpacto;
        this.cuartil = cuartil;
    }

    public String getRevista() { return revista; }
    public double getFactorImpacto() { return factorImpacto; }
    public String getCuartil() { return cuartil; }

    @Override
    public String getTipo() { return "ARTÍCULO INDEXADO"; }

    @Override
    public String getFormatoCita() { return "APA"; }

    // Metadatos completos, factor de impacto positivo y cuartil válido
    @Override
    public boolean validarIndexacion() {
        return tieneMetadatosCompletos() && factorImpacto > 0 && cuartil.matches("Q[1-4]");
    }

    // APA: Autores (año). Título. Revista, volumen(número).
    @Override
    public String generarCita() {
        return formatearAutoresApa() + " (" + getAnio() + "). " + titulo + ". " +
                revista + ", " + volumen + ".";
    }

    @Override
    public void mostrarFicha() {
        super.mostrarFicha();
        System.out.println("Revista: " + revista + " | Factor de impacto: " +
                String.format("%.2f", factorImpacto) + " | Cuartil: " + cuartil);
    }
}