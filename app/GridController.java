package app;

import java.util.*;

public class GridController {
    private List<ProducatorEnergie> producatori = new ArrayList<>();
    private List<ConsumatorEnergie> consumatori = new ArrayList<>();
    private List<Baterie> baterii = new ArrayList<>();
    private boolean esteBlackout = false;
    private List<String> istoric = new ArrayList<>();
    private int tickNumber = 0;

    public GridController() {
        this.producatori = new ArrayList<>();
        this.consumatori = new ArrayList<>();
        this.baterii = new ArrayList<>();
    }

    public void adaugaProducator(ProducatorEnergie p) {
        producatori.add(p);
    }
    public List<ProducatorEnergie> getProducatori() {
        return producatori;
    }
    public void adaugaConsumator(ConsumatorEnergie c) {
        consumatori.add(c);
    }
    public List<ConsumatorEnergie> getConsumatori() {
        return consumatori;
    }
    public void adaugaBaterie(Baterie b) {
        baterii.add(b);
    }
    public List<Baterie> getBaterii() {
        return baterii;
    }
    public boolean esteBlackout() {
        return esteBlackout;
    }
    public List<String> getIstoric() {
        return istoric;
    }
    public void simuleazaTick(double factorSoare, double factorVant) {
        List<String> decuplati = new ArrayList<>();

        tickNumber++;

        /// Resetare consumatori (presupunem ca sunt alimentati)
        for (ConsumatorEnergie c : consumatori) {
            c.cupleazaLaRetea();
        }

        /// Calculare productie totala de energie
        double productieTotala = 0;

        for (ProducatorEnergie p : producatori) {
            if (p.isOperational()) {
                productieTotala += p.calculeazaProductie(factorSoare, factorVant);
            }
        }

        /// Calculare cerere totala de energie
        double cerereTotala = 0;

        for (ConsumatorEnergie c : consumatori) {
            if (c.isOperational()) {
                cerereTotala += c.getCerereCurenta();
            }
        }

        /// Balansare
        double delta = productieTotala - cerereTotala;

        /// SCENARIUL 1: Surplus (delta > 0)
        if (delta > 0) {
            double surplus = delta;

            for (Baterie b : baterii) {
                if (b.isOperational()) {
                    surplus = b.incarca(surplus);
                }
            }
        }

        /// SCENARIUL 2: Deficit (delta < 0)
        if (delta < 0) {
            double deficit = -delta;

            for (Baterie b : baterii) {
                if (b.isOperational()) {
                    double energieFurnizata = b.descarca(deficit);
                    deficit -= energieFurnizata;
                }
            }

            /// SCENARIUL 3: Triage (Daca deficit > 0) dupa baterii
            consumatori.sort(Comparator.comparingInt(ConsumatorEnergie::getPrioritate).reversed());

            for (ConsumatorEnergie c : consumatori) {
                if (c.getPrioritate() != 1 && deficit > 0) {
                    double cerere = c.getCerereCurenta();
                    c.decupleazaDeLaRetea();
                    deficit -= cerere;
                    decuplati.add(c.getId());
                }
            }

            /// SCENARIUL 4: BLACKOUT!
            if (deficit > 0) {
                esteBlackout = true;
                istoric.add("Tick " + tickNumber + ": BLACKOUT! SIMULARE OPRITA.");
                System.out.println("BLACKOUT! SIMULARE OPRITA.");
                return;
            }
        }

        double totalBaterii = 0;
        for (Baterie b : baterii) {
            totalBaterii += b.getEnergieStocata();
        }

        String tickOutput = String.format("TICK: Productie %.2f, Cerere %.2f. Baterii: %.2f MW. Decuplati: %s",
                productieTotala, cerereTotala, totalBaterii, decuplati.toString());

        istoric.add("TICK: " + tickNumber + ": " + tickOutput);
        System.out.println(tickOutput);
    }
}
