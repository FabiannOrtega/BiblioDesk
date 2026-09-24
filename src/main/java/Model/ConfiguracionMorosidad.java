package Model;

public class ConfiguracionMorosidad {

    private int id;
    private double montoBase;
    private double montoPorDia;
    private int diasGracia;
    private boolean acumulativa;

    public ConfiguracionMorosidad() {
    }

    public ConfiguracionMorosidad(
        double montoBase,
        double montoPorDia,
        int diasGracia,
        boolean acumulativa
    ) {
        this.montoBase = montoBase;
        this.montoPorDia = montoPorDia;
        this.diasGracia = diasGracia;
        this.acumulativa = acumulativa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getMontoBase() {
        return montoBase;
    }

    public void setMontoBase(double montoBase) {
        this.montoBase = montoBase;
    }

    public double getMontoPorDia() {
        return montoPorDia;
    }

    public void setMontoPorDia(double montoPorDia) {
        this.montoPorDia = montoPorDia;
    }

    public int getDiasGracia() {
        return diasGracia;
    }

    public void setDiasGracia(int diasGracia) {
        this.diasGracia = diasGracia;
    }

    public boolean isAcumulativa() {
        return acumulativa;
    }

    public void setAcumulativa(boolean acumulativa) {
        this.acumulativa = acumulativa;
    }
}