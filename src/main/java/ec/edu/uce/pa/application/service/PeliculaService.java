package ec.edu.uce.pa.application.service;

import java.util.List;

import ec.edu.uce.pa.domain.model.Pelicula;
import ec.edu.uce.pa.infrastructure.repository.PeliculaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PeliculaService {
    
    @Inject
    private PeliculaRepositoryImpl repoImpl;
    
    public List<Pelicula> buscarTodos() {
        return (List<Pelicula>) this.repoImpl.listAll();
    }
    
    public void agregarPelicula(Pelicula pelicula) {
        this.repoImpl.persist(pelicula);
    }

    public void eliminarPeliculaPorId(Integer id) {
        this.repoImpl.deleteById(id);
    }

    public void actualizarPelicula(Pelicula pelicula, Integer id) {
        Pelicula peliculaBase = this.buscarPorId(id);
        peliculaBase.setTitulo(pelicula.getTitulo());
        peliculaBase.setGenero(pelicula.getGenero());
        peliculaBase.setAnioLanzamiento(pelicula.getAnioLanzamiento());
    }

    public Pelicula buscarPorId(Integer id) {
        return this.repoImpl.findById(id);
    }
}