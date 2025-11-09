package com.banco.cotizador.dominio.modelo;
public class CotizacionHipotecaria {
  private final double monto; private final int plazoMeses; private final double tasaAnual; private final double cuotaMensual;
  public CotizacionHipotecaria(double monto,int plazoMeses,double tasaAnual){
    if(monto<=0||plazoMeses<=0||tasaAnual<=0) throw new IllegalArgumentException("Datos inválidos");
    this.monto=monto; this.plazoMeses=plazoMeses; this.tasaAnual=tasaAnual; this.cuotaMensual=calcular();
  }
  private double calcular(){ 
    double tm=(tasaAnual/100.0)/12.0; 
    if(tm==0) throw new IllegalArgumentException("Tasa mensual no puede ser cero");
    double denominador=1-Math.pow(1+tm,-plazoMeses);
    if(denominador==0) throw new IllegalArgumentException("Error en cálculo: denominador es cero");
    double resultado=monto*tm/denominador;
    if(Double.isNaN(resultado)||Double.isInfinite(resultado)) throw new IllegalArgumentException("Error en cálculo: resultado inválido");
    return resultado;
  }
  public double getMonto(){return monto;} public int getPlazoMeses(){return plazoMeses;} public double getTasaAnual(){return tasaAnual;} public double getCuotaMensual(){return cuotaMensual;}
}
