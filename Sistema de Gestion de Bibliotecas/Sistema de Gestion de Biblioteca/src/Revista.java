public class Revista extends Publicacion implements Prestamo {
    private int numeroEdicion;

    public Revista(String codigo, String titulo, int añoPublicacion, int numeroEdicion) {
        super(codigo, titulo, añoPublicacion);
        this.numeroEdicion = numeroEdicion;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public String mostrarDatos() {
        return "Revista: " + getTitulo() + " – Edición N° " + numeroEdicion + " – Año: " + getAñoPublicacion();
    }

    @Override
    public String tipoPrestamo() {
        return "Préstamo por 7 días";
    }
}
