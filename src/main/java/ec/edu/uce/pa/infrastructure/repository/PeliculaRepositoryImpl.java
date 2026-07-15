package ec.edu.uce.pa.infrastructure.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import ec.edu.uce.pa.domain.model.Pelicula;

@ApplicationScoped
@Transactional
public class PeliculaRepositoryImpl implements PanacheRepositoryBase<Pelicula, Integer>{
    
}