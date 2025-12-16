package app;

public class Baterie extends ComponentaRetea {
    private double capacitateMaxima;
    private double energieStocata;

    public Baterie(String id, boolean statusOperational, double capacitateMaxima) {
        super(id, statusOperational);
        this.capacitateMaxima = capacitateMaxima;
        this.energieStocata = 0;
    }

    public double getCapacitateMaxima() {
        return capacitateMaxima;
    }
    public double getEnergieStocata() {
        return energieStocata;
    }

    public double incarca(double energieDisponibila) {
        double spatiuRamas = capacitateMaxima - energieStocata;

        if (energieDisponibila <= spatiuRamas) {
            energieStocata += energieDisponibila;
            return 0;
        }

        energieStocata = capacitateMaxima;
        return energieDisponibila - spatiuRamas;
    }
    public double descarca(double energieCeruta) {
        if (energieCeruta <= energieStocata) {
            energieStocata -= energieCeruta;
            return energieCeruta;
        }

        double energieOferita = energieStocata;
        energieStocata = 0;
        return energieOferita;
    }
}
