package ec.edu.uce.pa.web.resource;

import java.util.List;

import ec.edu.uce.pa.application.service.PeliculaService;
import ec.edu.uce.pa.domain.model.Pelicula;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/peliculas")
public class PeliculaResource {
    
    @Inject
    private PeliculaService peliculaService;
    
    @Path("/buscarTodos")
    @GET
    public List<Pelicula> buscarTodos() {
        return this.peliculaService.buscarTodos();
    }

    @Path("/buscar/{id}")
    @GET
    public Pelicula buscarPorId(@PathParam("id") Integer id) {
        return this.peliculaService.buscarPorId(id);
    }

    @Path("/agregar")
    @POST
    public void agregarPelicula(Pelicula pelicula) {
        this.peliculaService.agregarPelicula(pelicula);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizarPelicula(@PathParam("id") Integer id, Pelicula pelicula) {
        this.peliculaService.actualizarPelicula(pelicula, id);
    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminarPelicula(@PathParam("id") Integer id) {
        this.peliculaService.eliminarPeliculaPorId(id);
    }
}