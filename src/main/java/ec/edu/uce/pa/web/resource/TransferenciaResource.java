package ec.edu.uce.pa.web.resource;

import java.math.BigDecimal;

public class TransferenciaResource {
    private String cuantaOrigen;
    private String cuantaDestino;
    private BigDecimal monto;
    public String getCuantaOrigen() {
        return cuantaOrigen;
    }
    public void setCuantaOrigen(String cuantaOrigen) {
        this.cuantaOrigen = cuantaOrigen;
    }
    public String getCuantaDestino() {
        return cuantaDestino;
    }
    public void setCuantaDestino(String cuantaDestino) {
        this.cuantaDestino = cuantaDestino;
    }
    public BigDecimal getMonto() {
        return monto;
    }
    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
    
}
