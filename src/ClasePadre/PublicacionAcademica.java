package ClasePadre;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class PublicacionAcademica {
    protected String titulo;
    protected LocalDate fechaPublicacion;
    protected List<String> autores; // formato "Apellido, Nombre"
    protected int numeroPaginas;

    public PublicacionAcademica(String titulo, LocalDate fechaPublicacion,
                                List<String> autores, int numeroPaginas) {
        this.titulo = titulo;
        this.fechaPublicacion = fechaPublicacion;
        this.autores = new ArrayList<>(autores);
        this.numeroPaginas = numeroPaginas;
    }

    public String getTitulo() { return titulo; }
    public LocalDate getFechaPublicacion() { return fechaPublicacion; }
    public List<String> getAutores() { return new ArrayList<>(autores); }
    public int getNumeroPaginas() { return numeroPaginas; }
    public int getAnio() { return fechaPublicacion.getYear(); }

    public String getTipo() { return "PUBLICACIÓN ACADÉMICA"; }
    public String getFormatoCita() { return "genérico"; }

    // Una publicación genérica no está indexada. Las subclases definen sus requisitos.
    public boolean validarIndexacion() {
        return false;
    }

    // Requisitos mínimos de metadatos que comparten todas las variantes
    protected boolean tieneMetadatosCompletos() {
        return titulo != null && !titulo.isBlank() && !autores.isEmpty() && numeroPaginas > 0;
    }

    // Cita genérica: autores, año y título
    public String generarCita() {
        return formatearAutoresApa() + " (" + getAnio() + "). " + titulo + ".";
    }

    // "Gómez, Laura" -> "Gómez, L."
    private String autorApa(String autor) {
        String[] partes = autor.split(",", 2);
        if (partes.length < 2 || partes[1].isBlank()) return autor.trim();
        return partes[0].trim() + ", " + partes[1].trim().charAt(0) + ".";
    }

    // "Gómez, Laura" -> "L. Gómez"
    private String autorIeee(String autor) {
        String[] partes = autor.split(",", 2);
        if (partes.length < 2 || partes[1].isBlank()) return autor.trim();
        return partes[1].trim().charAt(0) + ". " + partes[0].trim();
    }

    protected String formatearAutoresApa() {
        List<String> f = new ArrayList<>();
        for (String a : autores) f.add(autorApa(a));
        int n = f.size();
        if (n == 1) return f.get(0);
        if (n == 2) return f.get(0) + ", & " + f.get(1);
        return String.join(", ", f.subList(0, n - 1)) + ", & " + f.get(n - 1);
    }

    protected String formatearAutoresIeee() {
        List<String> f = new ArrayList<>();
        for (String a : autores) f.add(autorIeee(a));
        int n = f.size();
        if (n == 1) return f.get(0);
        if (n == 2) return f.get(0) + " and " + f.get(1);
        if (n > 6) return f.get(0) + " et al.";
        return String.join(", ", f.subList(0, n - 1)) + ", and " + f.get(n - 1);
    }

    public void mostrarFicha() {
        System.out.println("--- [" + getTipo() + "] ---");
        System.out.println("Título: " + titulo);
        System.out.println("Autores: " + String.join("; ", autores));
        System.out.println("Fecha de publicación: " +
                fechaPublicacion.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) +
                " | Páginas: " + numeroPaginas);
        System.out.println("Indexación: " + (validarIndexacion() ? "Válida" : "No válida"));
        System.out.println("Cita (" + getFormatoCita() + "): " + generarCita());
    }
}