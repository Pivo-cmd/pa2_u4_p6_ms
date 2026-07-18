package ec.edu.uce.pa.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaService {
    public void guardarAuditoria(String auditoria) {
        System.out.println("ID: " + Thread.currentThread().threadId());
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Se guarda auditoria");
    }
}
