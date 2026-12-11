
public class CalzadoDeMujer {
    
    private String tipoDeCalzado;
    private double tallaDePie;
    private boolean tieneTacon;
    
    public CalzadoDeMujer(String elTipo, double laTalla) {
        tipoDeCalzado = elTipo;
        tallaDePie = laTalla;
        tieneTacon = false;
    }
    
    public String getTipoDeCalzado() {
        return tipoDeCalzado;
    }
    
    public double getTallaDePie() {
        return tallaDePie;
    }
    
    public boolean hashTacon() {
        return tieneTacon;
    }
    
    public void setTipoDeCalzado(String nuevoTipo) {
        tipoDeCalzado = nuevoTipo;
    }
    
    public void aumentarTallaDePie(double incremento) {
        tallaDePie = tallaDePie + incremento;
    }
    
    public void cambiarTacon() {
        if(tieneTacon == true) {
            tieneTacon = false;
        }
        else {
            tieneTacon = true;
        }
    }
    
    public void imprimirEstado() {
        System.out.print("Tipo: " + tipoDeCalzado + " | Talla: " + tallaDePie + " EU");
        
        if(tieneTacon) {
            System.out.print(" | Tacon: Sí");
        }
        else {
            System.out.print(" | Tacon: No");
        }
    }
    
    public String obtenerEstado() {
        String tacon = "No";
        
        if(tieneTacon) {
            tacon = "Sí";
        }
        
        return "Tipo: " + tipoDeCalzado + " | Talla: " + tallaDePie + " EU | Tacon: " + tacon;
    }
}