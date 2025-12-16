package app;

public abstract class ProducatorEnergie extends ComponentaRetea {
    private double putereSpecifica;

    public ProducatorEnergie() {}
    public ProducatorEnergie(String id, boolean statusOperational, double putereSpecifica) {
        super(id, statusOperational);
        this.putereSpecifica = putereSpecifica;
    }

    public double getPutereSpecifica() {
        return putereSpecifica;
    }
    public void setPutereSpecifica(double putereSpecifica) {
        this.putereSpecifica = putereSpecifica;
    }

    public abstract double calculeazaProductie(double factorSoare, double factorVant);
}