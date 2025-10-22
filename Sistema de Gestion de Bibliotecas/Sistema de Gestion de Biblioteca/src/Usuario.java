public class Usuario {
    private String nombre;
    private Publicacion[] lista; 

    public Usuario(String nombre, Publicacion[] lista) {
        this.nombre = nombre;
        this.lista = lista;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Publicacion[] getLista() {
        return lista;
    }

    public void setLista(Publicacion[] lista) {
        this.lista = lista;
    }

    public void mostrarPrestamos() {
        System.out.println("Préstamos activos de " + nombre + ":");
        if (lista == null || lista.length == 0) {
            System.out.println("(sin préstamos)");
            return;
        }
        for (Publicacion p : lista) {
            if (p != null) {
                System.out.println("- " + p.getTitulo());
            }
        }
    }
}
