package ec.edu.uce.pa.domain.model;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "pelicula")
public class Pelicula extends PanacheEntityBase {

    @Id
    @SequenceGenerator(name = "seq_pelicula_gen", sequenceName = "seq_pelicula", allocationSize = 1)
    @GeneratedValue(generator = "seq_pelicula_gen", strategy = GenerationType.SEQUENCE)
    @Column(name = "pel_id")
    private Integer id;

    @Column(name = "pel_titulo")
    private String titulo;

    @Column(name = "pel_anio_lanzamiento")
    private Integer anioLanzamiento;

    @Column(name = "pel_genero")
    private String genero;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getAnioLanzamiento() {
        return anioLanzamiento;
    }

    public void setAnioLanzamiento(Integer anioLanzamiento) {
        this.anioLanzamiento = anioLanzamiento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Pelicula [id=" + id + ", titulo=" + titulo + 
                ", anioLanzamiento=" + anioLanzamiento + ", genero=" + genero + "]";
    }
}