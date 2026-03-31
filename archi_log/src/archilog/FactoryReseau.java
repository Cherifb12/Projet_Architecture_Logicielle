package archilog;

import java.util.ArrayList;
import java.util.List;

public class FactoryReseau {
	public static final int MASQUE_PAR_DEFAUT = 24;
    public static final int IP_DEBUT = 2;
    private int nombreMachinesCreees;
    private List<Reseau> reseauxCrees;
	
    public FactoryReseau() {
        this.nombreMachinesCreees = 0;
        this.reseauxCrees = new ArrayList<>();
    }
    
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
    public List<Reseau> creerPlusieursReseaux(int nbReseaux, int nbSwitchs, int nbMachines, boolean estManage) {
        List<Reseau> liste = new ArrayList<>();
        for (int i = 1; i <= nbReseaux; i++) {
            String nom = "Reseau" + i;
            Reseau r = creerReseauStandard(nom, "192.168." + i + ".0", nbSwitchs, nbMachines, estManage);
            liste.add(r);
        }
        return liste;
    }

    // ----------------------------
    // Getters
    // ----------------------------
    public int getNombreMachinesCreees() {
        return nombreMachinesCreees;
    }

    public List<Reseau> getReseauxCrees() {
        return reseauxCrees;
    }
}
