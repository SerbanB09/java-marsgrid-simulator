package app;

public class SistemSuportViata  extends ConsumatorEnergie {
    public SistemSuportViata(String id, boolean statusOperational, double cerereEnergie) {
        super(id, statusOperational, cerereEnergie, 1, false);
    }
}