package archilog;

import java.util.ArrayList;
import java.util.List;
/**
 * Factory permettant de créer des réseaux standards ou multiples
 * avec leurs switchs et leurs machines.
 */
public class FactoryReseau {
	/** Masque réseau utilisé par défaut. */
	public static final int MASQUE_PAR_DEFAUT = 24;
	/** Première adresse IP pouvant être attribuée. */
    public static final int IP_DEBUT = 2;
    /** Nombre total de machines créées par la factory. */
    private int nombreMachinesCreees;
    /** Liste des réseaux créés. */
    private List<Reseau> reseauxCrees;
    /**
     * Constructeur de la factory.
     */
    public FactoryReseau() {
        this.nombreMachinesCreees = 0;
        this.reseauxCrees = new ArrayList<>();
    }
    /**
     * Crée un réseau standard avec un nombre donné de switchs et de machines.
     *
     * @param nom nom du réseau
     * @param adresseReseau adresse IP du réseau
     * @param nbSwitchs nombre de switchs
     * @param nbMachines nombre de machines
     * @param estManage indique si les switchs sont managés
     * @return le réseau créé
     */
    public Reseau creerReseauStandard(String nom, String adresseReseau, int nbSwitchs, int nbMachines, boolean estManage) {
        Reseau reseau = new Reseau(nom, adresseReseau, 1, MASQUE_PAR_DEFAUT);

        List<SwitchReseau> switchs = new ArrayList<>();
        for (int i = 0; i < nbSwitchs; i++) {
            switchs.add(new SwitchReseau(IP_DEBUT + i, estManage));
        }

        List<Machine> machines = new ArrayList<>();
        int ipCourante = IP_DEBUT + nbSwitchs;
        for (int i = 0; i < nbMachines; i++) {
            SwitchReseau sw = switchs.get(i % nbSwitchs);
            machines.add(new Machine(ipCourante++, "Machine" + (i + 1), sw));
            nombreMachinesCreees++;
        }

        reseau.setLesSwitchs(switchs);
        reseau.setLesMachines(machines);

        reseauxCrees.add(reseau); // on garde une trace du réseau créé
        return reseau;
    }

    // ----------------------------
    // Création de plusieurs réseaux
    // ----------------------------
    /**
     * Crée plusieurs réseaux standardisés.
     *
     * @param nbReseaux nombre de réseaux à créer
     * @param nbSwitchs nombre de switchs par réseau
     * @param nbMachines nombre de machines par réseau
     * @param estManage indique si les switchs sont managés
     * @return liste des réseaux créés
     */
    public List<Reseau> creerPlusieursReseaux(int nbReseaux, int nbSwitchs, int nbMachines, boolean estManage) {
        List<Reseau> liste = new ArrayList<>();
        for (int i = 1; i <= nbReseaux; i++) {
            String nom = "Reseau" + i;
            Reseau r = creerReseauStandard(nom, "192.168." + i + ".0", nbSwitchs, nbMachines, estManage);
            liste.add(r);
        }
        return liste;
    }

    /**
     * Renvoie le nombre total de machines créées.
     *
     * @return nombre de machines créées
     */
    public int getNombreMachinesCreees() {
        return nombreMachinesCreees;
    }
    /**
     * Renvoie la liste des réseaux créés.
     *
     * @return liste des réseaux
     */
    public List<Reseau> getReseauxCrees() {
        return reseauxCrees;
    }
}
