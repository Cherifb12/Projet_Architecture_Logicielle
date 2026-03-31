package test;

import java.io.FileWriter;
import java.util.List;

import archilog.Machine;
import archilog.NouvelleFactory;
import archilog.Reseau;
import archilog.SwitchReseau;

public class NouvelleFactoryTest {
	public static void main(String[] args) {

        // Nom du fichier JSON à lire
        String fichierJSON = "ma_nouvelle_factory3.json"; // ou chemin complet : "C:/temp/reseaux_test.json"

        // Charger les réseaux depuis le fichier JSON
        List<Reseau> reseaux = NouvelleFactory.chargerReseauxDepuisJSON(fichierJSON);

        // Affichage des réseaux chargés
        if (reseaux.isEmpty()) {
            System.out.println("Aucun réseau valide trouvé dans le fichier.");
        } else {
            for (Reseau r : reseaux) {
                System.out.println("=== Réseau : " + r.getNom() + " ===");
                System.out.println("Adresse : " + r.getAdresse());
                System.out.println("Masque : " + r.getMasqueSousReseau());
                System.out.println("Switchs :");
                for (SwitchReseau sw : r.getLesSwitchs()) {
                    System.out.println(" - Switch IP : " + sw.getNumeroIp() + " | Manageable : " + sw.getEstManage());
                }
                System.out.println("Machines :");
                for (Machine m : r.getLesMachines()) {
                    System.out.print(" - " + m.getNom() + " | IP : " + m.getNumeroIp());
                    if (m.getLeSwitch() != null) {
                        System.out.println(" | Switch IP : " + m.getLeSwitch().getNumeroIp());
                    } else {
                        System.out.println();
                    }
                }
            }
        }
    }
}
