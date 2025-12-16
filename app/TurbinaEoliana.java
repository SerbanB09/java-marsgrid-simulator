package app;

public class TurbinaEoliana extends ProducatorEnergie {
    public TurbinaEoliana() {}
    public TurbinaEoliana(String id, boolean statusOperational, double putereSpecifica) {
        super(id, statusOperational, putereSpecifica);
    }

    @Override
    public double calculeazaProductie(double factorSoare, double factorVant) {
        return isOperational() ? getPutereSpecifica() * factorVant : 0;
    }
}