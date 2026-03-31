package test;

import java.util.List;

import archilog.FactoryReseau;
import archilog.Machine;
import archilog.Reseau;
import archilog.SwitchReseau;
/**
 * Classe de test pour la FactoryReseau.
 * Crée un réseau avec des switchs et machines et affiche les informations.
 */
public class FactoryTest {
	/**
     * Point d'entrée pour le test.
     *
     * @param args arguments en ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        // Paramètres de création
        String adresseReseau = "192.168.0.0";
        int nbSwitchs = 2;
        int nbMachines = 5;
        boolean estManage = true; // on peut créer des switchs manageables ou non

        // Création de la Factory (objet)
        FactoryReseau factory = new FactoryReseau();

        // Création du réseau via la Factory
        Reseau reseau = factory.creerReseauStandard("MonReseauTest", adresseReseau, nbSwitchs, nbMachines, estManage);

        // Affichage du réseau
        System.out.println("=== Réseau : " + reseau.getNom() + " ===");
        System.out.println("Adresse réseau : " + reseau.getAdresse());
        System.out.println("Masque : " + reseau.getMasqueSousReseau());
        System.out.println("\nSwitchs :");
        List<SwitchReseau> switchs = reseau.getLesSwitchs();
        for (SwitchReseau sw : switchs) {
            System.out.println(" - Switch IP : " + sw.getNumeroIp() + " | Manageable : " + sw.getEstManage());
        }

        System.out.println("\nMachines :");
        List<Machine> machines = reseau.getLesMachines();
        for (Machine m : machines) {
            System.out.print(" - " + m.getNom() + " | IP : " + m.getNumeroIp());
            if (m.getLeSwitch() != null) {
                System.out.println(" | Switch IP : " + m.getLeSwitch().getNumeroIp());
            } else {
                System.out.println();
            }
        }

        // Nombre de machines créées via la Factory (via méthode d'instance)
        System.out.println("\nNombre total de machines créées : " + factory.getNombreMachinesCreees());
    }
}