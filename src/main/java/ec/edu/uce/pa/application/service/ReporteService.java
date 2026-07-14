package ec.edu.uce.pa.application.service;

import java.util.List;

import ec.edu.uce.pa.domain.model.Reporte;
import ec.edu.uce.pa.infrastructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {
    @Inject
    private ReporteRepositoryImpl repoImpl;
    public List<Reporte> buscarTodos() {
        return (List<Reporte>) this.repoImpl.listAll();
    }
    public void agregarReporte(Reporte reporte) {
        this.repoImpl.persist(reporte);
    }

    public void eliminarReportePorId(Integer id) {
        this.repoImpl.deleteById(id);
    }

    public void actualizarReporte(Reporte reporte, Integer id) {
        Reporte reporteBase = this.buscarPorId(id);
        reporteBase.setDescripcion(reporteBase.getDescripcion());
        reporteBase.setFecha(reporteBase.getFecha());
        reporteBase.setTitulo(reporteBase.getTitulo());
        reporteBase.setTipo(reporteBase.getTipo());
        //No hace falta realizar explícitamente un update
    }

    // public void actualizarReporte2(Reporte reporte, Integer id) {
    //     Reporte reporteBase = this.buscarPorId(reporte.getId());
    // }

    public Reporte buscarPorId(Integer id) {
        return this.repoImpl.findById(id);
    }
}
