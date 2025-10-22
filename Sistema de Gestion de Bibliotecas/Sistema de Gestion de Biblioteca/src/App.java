public class App {

    public static void main(String[] args) throws Exception {
        Publicacion publicacion = new Publicacion("P001", "Historia de Java", 2020);
        Libro libro = new Libro("L001", "Programación en Java", 2018, "Juan Pérez");
        Revista revista = new Revista("R001", "Revista Tecnológica", 2021, 5);
        Publicacion[] lista = new Publicacion[] { publicacion, libro, revista };

        System.out.println("Antes de ordenar:");
        for (Publicacion publi : lista) {
            System.out.println(publi.mostrarDatos());
        }

        Biblioteca biblioteca = new Biblioteca();
        biblioteca.ordenarPorAño(lista);

        System.out.println("\nDespués de ordenar (más reciente a más antiguo):");
        for (Publicacion publi : lista) {
            System.out.println(publi.mostrarDatos());
            if (publi instanceof Prestamo) {
                System.out.println(((Prestamo) publi).tipoPrestamo());
            }
        }

        System.out.println("\nBúsqueda de título existente:");
        try {
            Publicacion encontrada = biblioteca.buscarPorTitulo(lista, "Programación en Java");
            System.out.println("Encontrada: " + encontrada.mostrarDatos());
        } catch (PublicacionNoEncontradaException ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println("\nBúsqueda de título inexistente:");
        try {
            Publicacion encontrada = biblioteca.buscarPorTitulo(lista, "Título que no existe");
            System.out.println("Encontrada: " + encontrada.mostrarDatos());
        } catch (PublicacionNoEncontradaException ex) {
            System.out.println(ex.getMessage());
        }

        Usuario usuario = new Usuario("María López", new Publicacion[] { libro, revista });
        System.out.println("\nDemostrando composición (Usuario -> lista de publicaciones):");
        usuario.mostrarPrestamos();
    }


}

