package ec.edu.uce.pa.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {
    @Inject
    private CuentaBancariaService cuentaBancariaService;
    @Inject
    private AuditoriaService auditoriaService;
    @Inject
    private MailService mailService;
    public String realizarTransferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {
        System.out.println("ID: " + Thread.currentThread().threadId());
        Long inicio = System.currentTimeMillis();
        
        BigDecimal saldoDestino = this.cuentaBancariaService.agregaMonto(cuentaOrigen, monto);
        BigDecimal saldoOrigen = this.cuentaBancariaService.restaMonto(cuentaDestino, monto);
        
        
        this.auditoriaService.guardarAuditoria("Transferencia");
        this.mailService.enviarMail("asdhasd@org.com", "Transferencia", " Realizado");
        
        String msg = "Transferencia realizada con exito, su nuevo saldo destino es: " 
        + saldoDestino + " y su saldo origen es: " + saldoOrigen;
        Long fin = System.currentTimeMillis();
        
        System.out.println("Tiempo de ejecucion: " + (fin - inicio));
        return msg;
    }
     public String realizarTransferenciaReactiva(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {
        System.out.println("ID: " + Thread.currentThread().threadId());
        Long inicio = System.currentTimeMillis();
        
        Uni<BigDecimal> saldoDestino = this.cuentaBancariaService.agregaMontoPromesa(cuentaOrigen, monto);
        Uni<BigDecimal> saldoOrigen = this.cuentaBancariaService.restaMontoPromesa(cuentaDestino, monto);
        
        
        this.auditoriaService.guardarAuditoria("Transferencia");
        this.mailService.enviarMail("asdhasd@org.com", "Transferencia", " Realizado");
        
        Uni.combine().all().unis(saldoDestino, saldoOrigen).asTuple().map(result -> {
            String mensaje = "Transferencia realizada con exito, su nuevo saldo destino es: " 
        + result.getItem1() + " y su saldo origen es: " + result.getItem2();
            System.out.println(mensaje);
            return mensaje;
        }).toString();

        Long fin = System.currentTimeMillis();
        
        System.out.println("Tiempo de ejecucion: " + (fin - inicio));
        return "Finalizado";
    }
}
