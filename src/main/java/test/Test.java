package test;

import entities.Machine;
import entities.Salle;
import services.MachineService;
import services.SalleService;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        try {
            SalleService salleService = new SalleService();
            MachineService machineService = new MachineService();

            // 🔹 1. Créer des salles
            Salle s1 = new Salle("Informatique");
            Salle s2 = new Salle("Électronique");
            salleService.create(s1);
            salleService.create(s2);

            // 🔹 2. Créer des machines
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            Machine m1 = new Machine("REF-100", 3500, sdf.parse("2023-01-15"), s1);
            Machine m2 = new Machine("REF-200", 4200, sdf.parse("2023-03-10"), s1);
            Machine m3 = new Machine("REF-300", 5000, sdf.parse("2023-06-01"), s2);
            Machine m4 = new Machine("REF-400", 6200, sdf.parse("2023-10-01"), s2);


            machineService.create(m1);
            machineService.create(m2);
            machineService.create(m3);
            machineService.create(m4);

            System.out.println("✅ Salles et machines enregistrées avec succès !");

            // 🔹 3. Afficher toutes les machines
            List<Machine> machines = machineService.findAll();
            System.out.println("\n📋 Liste des machines :");
            for (Machine m : machines) {
                System.out.println(m);
            }

            // 🔹 4. Tester la recherche entre deux dates
            Date d1 = sdf.parse("2023-01-01");
            Date d2 = sdf.parse("2023-04-30");

            List<Machine> result = machineService.findBetweenDate(d1, d2);
            System.out.println("\n🔍 Machines achetées entre " + d1 + " et " + d2 + " :");
            for (Machine m : result) {
                System.out.println(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
