package ni.edu.uam.servicio;

import ni.edu.uam.model.Libro;

public interface IServicioTransacciones {

    Libro insertarLibro(Libro libro);
    Libro actualizarLibro(Libro libro);
    void eliminarLibro(Libro libro);
}
