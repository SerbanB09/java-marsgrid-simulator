package app;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
import java.text.*;

public class App {
    private Scanner scanner;
    private GridController controller;

    public App(InputStream input) {
        this.scanner = new Scanner(input);
        this.controller = new GridController();
    }

    public void run() {
        // Implementați aici cerințele din enunț
        // Pentru citirea datelor de la tastatura se folosește câmpul scanner.

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();

            if (line.equals("")) {
                break;
            }

            String[] lineSplit = line.split(" ");
            int command;
            try {
                command = Integer.parseInt(lineSplit[0]);
            } catch (NumberFormatException e) {
                System.out.println("EROARE: Comanda necunoscuta.");
                continue;
            }

            if (controller.esteBlackout() && command != 5 && command != 6 && command != 7) {
                System.out.println("EROARE: Reteaua este in BLACKOUT. Simulare oprita.");
                continue;
            }

            switch (command) {

                /// Adaugare producator
                case 0: {
                    /// Verificare format comanda
                    if (lineSplit.length != 4) {
                        System.out.println("EROARE: Format comanda invalid");
                        break;
                    }

                    String tip = lineSplit[1];
                    String id = lineSplit[2];
                    double putere;

                    /// Verificare putere valida (numerica si pozitiva)
                    try {
                        putere = Double.parseDouble(lineSplit[3]);
                    } catch (NumberFormatException e) {
                        System.out.println("EROARE: Putere invalida");
                        break;
                    }
                    if (putere <= 0) {
                        System.out.println("EROARE: Putere invalida");
                        break;
                    }

                    /// Verificare ID duplicat
                    if (existaID(id)) {
                        System.out.println("EROARE: Exista deja o componenta cu id-ul " + id);
                        break;
                    }

                    /// Creare producator in functie de tip
                    ProducatorEnergie producatorEnergie = null;
                    boolean tipInvalid = false;
                    switch (tip) {
                        case "solar": {
                            producatorEnergie = new PanouSolar(id, true, putere);
                            break;
                        }
                        case "reactor": {
                            producatorEnergie = new ReactorNuclear(id, true, putere);
                            break;
                        }
                        case "turbina": {
                            producatorEnergie = new TurbinaEoliana(id, true, putere);
                            break;
                        }
                        default: {
                            System.out.println("EROARE: Tip producator invalid");
                            tipInvalid = true;
                            break;
                        }
                    }

                    if (tipInvalid) {
                        break;
                    }

                    controller.adaugaProducator(producatorEnergie);
                    System.out.println("S-a adaugat producatorul " + id + " de tip " + tip);
                    break;
                }

                /// Adaugare consumator
                case 1: {
                    /// Verificare format comanda
                    if (lineSplit.length != 4) {
                        System.out.println("EROARE: Format comanda invalid");
                        break;
                    }

                    String tip = lineSplit[1];
                    String id = lineSplit[2];
                    double cererePutere;

                    /// Verificare putere valida (numerica si pozitiva)
                    try {
                        cererePutere = Double.parseDouble(lineSplit[3]);
                    } catch (NumberFormatException e) {
                        System.out.println("EROARE: Cerere putere invalida");
                        break;
                    }
                    if (cererePutere <= 0) {
                        System.out.println("EROARE: Cerere putere invalida");
                        break;
                    }

                    /// Verificare ID duplicat
                    if (existaID(id)) {
                        System.out.println("EROARE: Exista deja o componenta cu id-ul " + id);
                        break;
                    }

                    /// Creare consumator in functie de tip
                    ConsumatorEnergie consumatorEnergie = null;
                    switch (tip) {
                        case "suport_viata": {
                            consumatorEnergie = new SistemSuportViata(id, true, cererePutere);
                            break;
                        }
                        case "laborator": {
                            consumatorEnergie = new LaboratorStiintific(id, true, cererePutere);
                            break;
                        }
                        case "iluminat": {
                            consumatorEnergie = new SistemIluminat(id, true, cererePutere);
                            break;
                        }
                        default: {
                            System.out.println("EROARE: Tip consumator invalid");
                            break;
                        }
                    }

                    if (consumatorEnergie == null) {
                        break;
                    }

                    controller.adaugaConsumator(consumatorEnergie);
                    consumatorEnergie.cupleazaLaRetea();
                    System.out.println("S-a adaugat consumatorul " + id + " de tip " + tip);
                    break;
                }

                /// Adaugare baterie
                case 2: {
                    /// Verificare format comanda
                    if (lineSplit.length != 3) {
                        System.out.println("EROARE: Format comanda invalid");
                        break;
                    }

                    String id = lineSplit[1];
                    double capacitateMaxima;

                    /// Verificare capacitate valida
                    try {
                        capacitateMaxima = Double.parseDouble(lineSplit[2]);
                    }  catch (NumberFormatException e) {
                        System.out.println("EROARE: Capacitate invalida");
                        break;
                    }
                    if (capacitateMaxima <= 0) {
                        System.out.println("EROARE: Capacitate invalida");
                        break;
                    }

                    /// Verificare ID duplicat
                    if (existaID(id)) {
                        System.out.println("EROARE: Exista deja o componenta cu id-ul " + id);
                        break;
                    }

                    /// Adaugare baterie
                    Baterie baterie = new Baterie(id, true, capacitateMaxima);
                    controller.adaugaBaterie(baterie);
                    System.out.println("S-a adaugat bateria " + id + " cu capacitatea " + capacitateMaxima);
                    break;
                }

                /// Simulare tick
                case 3: {
                    /// Verificare format comanda
                    if (lineSplit.length != 3) {
                        System.out.println("EROARE: Format comanda invalid");
                        break;
                    }

                    double factorSoare, factorVant;
                    try {
                        factorSoare = Double.parseDouble(lineSplit[1]);
                        factorVant = Double.parseDouble(lineSplit[2]);
                    } catch (NumberFormatException e) {
                        System.out.println("EROARE: Factori invalizi");
                        break;
                    }

                    controller.simuleazaTick(factorSoare, factorVant);
                    break;
                }

                /// Setare defectiune componenta
                case 4: {
                    if (lineSplit.length != 3) {
                        System.out.println("EROARE: Format comanda invalid");
                        break;
                    }

                    String id = lineSplit[1];
                    String status =  lineSplit[2];

                    ComponentaRetea componentaRetea = cautaID(id);
                    if (componentaRetea == null) {
                        System.out.println("EROARE: Nu exista componenta cu id-ul " + id);
                        break;
                    }

                    if (!status.equals("true") && !status.equals("false")) {
                        System.out.println("EROARE: Status invalid");
                        break;
                    }

                    boolean isOperational = Boolean.parseBoolean(status);
                    componentaRetea.setOperational(isOperational);

                    System.out.println("Componenta " + id + " este acum " + (isOperational ? "operationala" : "defecta"));
                    break;
                }

                /// Status Grid
                case 5: {
                    if (controller.getProducatori().isEmpty() &&
                            controller.getConsumatori().isEmpty() &&
                            controller.getBaterii().isEmpty()) {
                        System.out.println("Reteaua este goala");
                        break;
                    }

                    System.out.println("Stare Retea: " + (controller.esteBlackout() ? "BLACKOUT" : "STABILA"));

                    for (ProducatorEnergie p : controller.getProducatori()) {
                        System.out.printf("Producator %s (%s) - PutereBaza: %.2f - Status: %s\n",
                                p.getId(), p.getClass().getSimpleName(), p.getPutereSpecifica(), p.isOperational() ? "Operational" : "Defect");
                    }
                    for (ConsumatorEnergie c : controller.getConsumatori()) {
                        System.out.printf("Consumator %s (%s) - Cerere: %.2f - Prioritate: %d - Status: %s\n",
                                c.getId(), c.getClass().getSimpleName(), c.getCerereEnergie(), c.getPrioritate(), c.getCerereCurenta() > 0 ? "Alimentat" : "Decuplat");
                    }
                    for (Baterie b : controller.getBaterii()) {
                        System.out.printf("Baterie %s - Stocare: %.2f/%.2f - Status: %s\n",
                                b.getId(), b.getEnergieStocata(),b.getCapacitateMaxima(), b.isOperational() ? "Operational" : "Defecta" );
                    }

                    break;
                }

                /// Istoric evenimente
                case 6: {
                    List<String> istoric = controller.getIstoric();

                    if (istoric.isEmpty()) {
                        System.out.println("Istoric evenimente gol");
                    } else {
                        for (String s : istoric) {
                            System.out.println(s);
                        }
                    }

                    break;
                }

                case 7: {
                    System.out.println("Simulatorul se inchide.");
                    return;
                }

                default:
                    System.out.println("EROARE: Comanda nu exista");
            }
        }
    }

    private ComponentaRetea cautaID(String id) {
        for (ProducatorEnergie producator : controller.getProducatori()) {
            if (producator.getId().equals(id)) {
                return producator;
            }
        }
        for (ConsumatorEnergie consumator : controller.getConsumatori()) {
            if (consumator.getId().equals(id)) {
                return consumator;
            }
        }
        for (Baterie baterie : controller.getBaterii()) {
            if (baterie.getId().equals(id)) {
                return baterie;
            }
        }
        return null;
    }

    private boolean existaID(String id) {
        for (ConsumatorEnergie consumator : controller.getConsumatori()) {
            if (consumator.getId().equals(id)) {
                return true;
            }
        }
        for (ProducatorEnergie producator : controller.getProducatori()) {
            if (producator.getId().equals(id)) {
                return true;
            }
        }
        for (Baterie baterie : controller.getBaterii()) {
            if (baterie.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        App app = new App(System.in);
        app.run();
    }
}