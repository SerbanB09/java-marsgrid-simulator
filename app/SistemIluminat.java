package app;

public class SistemIluminat extends ConsumatorEnergie {
    public SistemIluminat(String id, boolean statusOperational, double cerereEnergie) {
        super(id, statusOperational, cerereEnergie, 3, false);
    }
}