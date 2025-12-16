package app;

public class PanouSolar extends ProducatorEnergie {
    public PanouSolar() {}
    public PanouSolar(String id, boolean statusOperational, double putereSpecifica) {
        super(id, statusOperational, putereSpecifica);
    }

    @Override
    public double calculeazaProductie(double factorSoare, double factorVant) {
        return isOperational() ? getPutereSpecifica() * factorSoare : 0;
    }
}