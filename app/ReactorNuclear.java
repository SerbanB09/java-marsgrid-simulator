package app;

public class ReactorNuclear extends ProducatorEnergie {
    public ReactorNuclear() {}
    public ReactorNuclear(String id, boolean statusOperational, double putereSpecifica) {
        super(id, statusOperational, putereSpecifica);
    }

    @Override
    public double calculeazaProductie(double factorSoare, double factorVant) {
        return isOperational() ? getPutereSpecifica() : 0;
    }
}