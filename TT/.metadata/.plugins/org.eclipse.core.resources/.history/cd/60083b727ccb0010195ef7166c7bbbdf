package archilog;

import java.util.ArrayList;
import java.util.List;

public class Systeme {

    private List<Observer> observers = new ArrayList<>();

    public void attach(Observer o) {
        if (!observers.contains(o)) observers.add(o);
    }

    public void detach(Observer o) {
        observers.remove(o);
    }

    public void notifyObs() {
        for (Observer o : observers) {
            o.update();
        }
    }
    
    
    
	private ResMediateur mediateur;
	private FactoryReseau factory;
	

	public Systeme() {
		this.mediateur = new ResMediateur();
        this.factory = new FactoryReseau(); // instance pour créer des réseaux
    }

	/**
     * Ajoute un réseau standard avec vérification automatique
     */
	public boolean ajouterReseau(String nom, String adresse, int nbSwitchs, int nbMachines, boolean estManage) {
		notifyObs();
        Reseau r = factory.creerReseauStandard(nom, adresse, nbSwitchs, nbMachines, estManage);

        List<Integer> ipsSwitchs = new ArrayList<>();
        List<Integer> ipsMachines = new ArrayList<>();
        r.getLesSwitchs().forEach(sw -> ipsSwitchs.add(sw.getNumeroIp()));
        r.getLesMachines().forEach(m -> ipsMachines.add(m.getNumeroIp()));

        List<String> rapport = VerifRes.verifierReseau(adresse, r.getMasqueSousReseau(), ipsSwitchs, ipsMachines);
        rapport.forEach(System.out::println);

        boolean valide = rapport.stream().noneMatch(msg ->
                msg.startsWith(EnumVerif.ADRESSE_INVALIDE_FORMAT.name())
                        || msg.startsWith(EnumVerif.ADRESSE_INVALIDE_OCTET.name())
                        || msg.startsWith(EnumVerif.ADRESSE_ABSENTE.name())
                        || msg.startsWith(EnumVerif.MASQUE_INVALIDE.name())
                        || msg.startsWith(EnumVerif.MASQUE_ABSENT.name())
                        || msg.startsWith(EnumVerif.IP_HORS_MASQUE.name())
                        || msg.startsWith(EnumVerif.IP_ABSENTE.name())
                        || msg.startsWith(EnumVerif.DOUBLON_SWITCH.name())
                        || msg.startsWith(EnumVerif.DOUBLON_MACHINE.name())
        );

        if (valide) {
            mediateur.getReseaux().add(r);
            notifyObs();
            return true;
        } else {
            return false;
        }
    }

  /**
     * Supprime un réseau par nom.
     */
  public boolean supprimerReseau(String nom) {
    for (Reseau r : mediateur.getReseaux()) {
      if (r.getNom().equalsIgnoreCase(nom)) {
        mediateur.getReseaux().remove(r);
        notify();
        return true;
      }
    }
    return false;
  }

  /**
     * Modifie un réseau existant.
     */
  public boolean modifierReseau(String nom, String nouvelleAdresse, int nbSwitchs, 
      int nbMachines, boolean estManage) {
	  notifyObs();
    List<Reseau> liste = mediateur.getReseaux();
    for (int i = 0; i < liste.size(); i++) {
      Reseau courant = liste.get(i);
      if (courant.getNom().equalsIgnoreCase(nom)) {
        Reseau nouveau = factory.creerReseauStandard(nom, nouvelleAdresse, nbSwitchs, 
            nbMachines, estManage);

        List<Integer> ipsSwitchs = new ArrayList<>();
        List<Integer> ipsMachines = new ArrayList<>();
        nouveau.getLesSwitchs().forEach(sw -> ipsSwitchs.add(sw.getNumeroIp()));
        nouveau.getLesMachines().forEach(m -> ipsMachines.add(m.getNumeroIp()));

        List<String> rapport = VerifRes.verifierReseau(nouvelleAdresse, 
            nouveau.getMasqueSousReseau(), ipsSwitchs, ipsMachines);
        rapport.forEach(System.out::println);

        boolean valide = rapport.stream().noneMatch(msg ->
                        msg.startsWith(EnumVerif.ADRESSE_INVALIDE_FORMAT.name())
                                || msg.startsWith(EnumVerif.ADRESSE_INVALIDE_OCTET.name())
                                || msg.startsWith(EnumVerif.ADRESSE_ABSENTE.name())
                                || msg.startsWith(EnumVerif.MASQUE_INVALIDE.name())
                                || msg.startsWith(EnumVerif.MASQUE_ABSENT.name())
                                || msg.startsWith(EnumVerif.IP_HORS_MASQUE.name())
                                || msg.startsWith(EnumVerif.IP_ABSENTE.name())
                                || msg.startsWith(EnumVerif.DOUBLON_SWITCH.name())
                                || msg.startsWith(EnumVerif.DOUBLON_MACHINE.name())
                );
        if (valide) {
          liste.set(i, nouveau);
          notifyObs();
          return true;
        } else {
          return false;
        }
      }
    }
    return false;
  }

 /**
     * Récupère un réseau par nom.
     */
	private Reseau getReseau(String nom) {
	    for (Reseau r : mediateur.getReseaux()) {
	        if (r.getNom().equalsIgnoreCase(nom)) {
	            return r;
	        }
	    }
	    return null;
	}

    /**
     * Affichage par switch.
     */
	public String afficherParSwitch(String nomReseau) {
        Reseau r = getReseau(nomReseau);
        if (r == null) return "Réseau introuvable";

        AfficheSwitch visiteur = new AfficheSwitch();
        r.applique(visiteur);
        return visiteur.getTexte();
    }

    /**
     * Affichage de toutes les machines
     */
    public String afficherToutesMachines(String nomReseau) {
        Reseau r = getReseau(nomReseau);
        if (r == null) return "Réseau introuvable";

        AfficheListeMachine visiteur = new AfficheListeMachine();
        r.applique(visiteur);
        return visiteur.getTexte();
    }

    /**
     * Nombre de réseaux
     */
    public int getNombreReseaux() {
        return mediateur.getReseaux().size();
    }

    /**
     * Importation depuis JSON
     */
    public int importerReseauxDepuisJSON(String chemin) {
        List<Reseau> reseauxImportes = NouvelleFactory.chargerReseauxDepuisJSON(chemin);
        mediateur.getReseaux().addAll(reseauxImportes);
        return reseauxImportes.size();
    }

    /**
     * Liste des réseaux (lecture seule)
     */
    public List<Reseau> getTousLesReseaux() {
        return new ArrayList<>(mediateur.getReseaux());
    }
}
