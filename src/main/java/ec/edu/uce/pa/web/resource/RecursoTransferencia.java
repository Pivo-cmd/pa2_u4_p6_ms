package ec.edu.uce.pa.web.resource;

import ec.edu.uce.pa.application.service.TransferenciaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/transferencia")
public class RecursoTransferencia {
    @Inject
    private TransferenciaService transferenciaService;
    @Path("/realizar")
    @POST
    public String realizarTransferencia(TransferenciaResource transferencia) {
        return this.transferenciaService.realizarTransferencia(transferencia.getCuantaOrigen(),
         transferencia.getCuantaDestino(), transferencia.getMonto());
    }

    @Path("/realizarReactiva")
    @POST
    public String realizarTransferenciareactiva(TransferenciaResource transferencia) {
        return this.transferenciaService.realizarTransferenciaReactiva(transferencia.getCuantaOrigen(),
         transferencia.getCuantaDestino(), transferencia.getMonto());
    }

}
