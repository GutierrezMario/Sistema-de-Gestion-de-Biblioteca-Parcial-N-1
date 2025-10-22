import java.util.Arrays;
import java.util.Comparator;

public class Biblioteca {

    public void ordenarPorAño(Publicacion[] lista) {
        if (lista == null) return;
        Arrays.sort(lista, new Comparator<Publicacion>() {
            @Override
            public int compare(Publicacion p1, Publicacion p2) {
               
                return Integer.compare(p2.getAñoPublicacion(), p1.getAñoPublicacion());
            }
        });
    }

    public Publicacion buscarPorTitulo(Publicacion[] lista, String titulo) throws PublicacionNoEncontradaException {
        if (lista == null || titulo == null) {
            throw new PublicacionNoEncontradaException("Título no válido o lista nula");
        }
        for (Publicacion p : lista) {
            if (p != null && titulo.equalsIgnoreCase(p.getTitulo())) {
                return p;
            }
        }
        throw new PublicacionNoEncontradaException("Publicación con título '" + titulo + "' no encontrada.");
    }
 }    
   
