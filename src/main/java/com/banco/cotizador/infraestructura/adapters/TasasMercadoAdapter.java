package com.banco.cotizador.infraestructura.adapters;
import com.banco.cotizador.dominio.puertos.TasasMercadoPort; import org.springframework.stereotype.Component;
@Component public class TasasMercadoAdapter implements TasasMercadoPort {
  public double obtenerTasaAnual(String tipo){ 
    if(tipo==null||tipo.isEmpty()) return 7.2;
    String t=tipo.toUpperCase();
    if("PREMIUM".equals(t)) return 6.5;
    if("NUEVO".equals(t)) return 7.8;
    return 7.2;
  }
}
