package com.banco.cotizador.web;
import com.banco.cotizador.aplicacion.CalcularCotizacionUseCase; import com.banco.cotizador.dominio.modelo.CotizacionHipotecaria; import jakarta.validation.constraints.*; import org.springframework.validation.annotation.Validated; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/cotizaciones") @Validated
public class CotizacionController {
  private final CalcularCotizacionUseCase useCase; public CotizacionController(CalcularCotizacionUseCase u){ this.useCase=u; }
  @GetMapping("/test") public String test(){ return "OK"; }
  @GetMapping public CotizacionResponse cotizar(@RequestParam @Min(1) Double monto,@RequestParam(name="plazoMeses") @Min(1) Integer plazo,@RequestParam @NotBlank String tipoCliente){
    try {
      CotizacionHipotecaria c=useCase.ejecutar(monto,plazo,tipoCliente); 
      return new CotizacionResponse(c.getMonto(),c.getPlazoMeses(),c.getTasaAnual(),c.getCuotaMensual());
    } catch(Exception e) {
      throw new RuntimeException("Error en cotizar: " + e.getMessage(), e);
    }
  }
  public static class CotizacionResponse {
    private final double monto; private final int plazoMeses; private final double tasaAnual; private final double cuotaMensual;
    public CotizacionResponse(double monto,int plazoMeses,double tasaAnual,double cuotaMensual){ this.monto=monto; this.plazoMeses=plazoMeses; this.tasaAnual=tasaAnual; this.cuotaMensual=cuotaMensual; }
    public double getMonto(){return monto;} public int getPlazoMeses(){return plazoMeses;} public double getTasaAnual(){return tasaAnual;} public double getCuotaMensual(){return cuotaMensual;}
  }
}
