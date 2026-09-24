package Model;

public class Multa {

    private int id;
    private int prestamoId;
    private double monto;
    private String motivo;
    private String fechaMulta;
    private String estado;

    public Multa() {
    }

    public Multa(int id, int prestamoId,
      double monto,
      String motivo,
      String fechaMulta,
      String estado) {

        this.id = id;
        this.prestamoId = prestamoId;
        this.monto = monto;
        this.motivo = motivo;
        this.fechaMulta = fechaMulta;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPrestamoId() {
        return prestamoId;
    }

    public void setPrestamoId(int prestamoId) {
        this.prestamoId = prestamoId;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getFechaMulta() {
        return fechaMulta;
    }

    public void setFechaMulta(String fechaMulta) {
        this.fechaMulta = fechaMulta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
