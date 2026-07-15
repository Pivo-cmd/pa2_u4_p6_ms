package ec.edu.uce.pa.web.resource;

import ec.edu.uce.pa.application.service.PeliculaService;
import ec.edu.uce.pa.domain.model.Pelicula;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;

@Path("/peliculas")
public class PeliculaResource {
    
    @Inject
    private PeliculaService peliculaService;
    
    public Pelicula buscarPorId(Integer id) {
        return this.peliculaService.buscarPorId(id);
    }
}