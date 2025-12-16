package app;

public abstract class ConsumatorEnergie extends ComponentaRetea {
    private double cerereEnergie;
    private int prioritate;
    private boolean esteAlimentat;

    public ConsumatorEnergie() {}
    public ConsumatorEnergie(String id, boolean statusOperational, double cerereEnergie, int prioritate, boolean esteAlimentat) {
        super(id, statusOperational);
        this.cerereEnergie = cerereEnergie;
        this.prioritate = prioritate;
        this.esteAlimentat = esteAlimentat;
    }

    public int getPrioritate() {
        return prioritate;
    }
    public double getCerereCurenta() {
        return esteAlimentat == true ? cerereEnergie : 0;
    }
    public double getCerereEnergie() {
        return cerereEnergie;
    }
    public void cupleazaLaRetea() {
        this.esteAlimentat = true;
    }
    public void decupleazaDeLaRetea() {
        this.esteAlimentat = false;
    }
}