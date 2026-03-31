package archilog;

import java.util.ArrayList;
import java.util.List;
/**
 * Représente la façade
 */
public class Systeme {
	/** Liste des observateurs enregistrés. */
    private List<Observer> observers = new ArrayList<>();
    /**
     * Ajoute un observateur si non déjà présent.
     *
     * @param observer observateur à ajouter
     */
    public void attach(Observer o) {
        if (!observers.contains(o)) observers.add(o);
    }
    /**
     * Retire un observateur.
     *
     * @param observer observateur à retirer
     */
    public void detach(Observer o) {
        observers.remove(o);
    }
    /**
     * Notifie tous les observateurs.
     */
    public void notifyObs() {
        for (Observer o : observers) {
            o.update();
        }
    }
    
    
    /** Médiateur gérant les réseaux. */
	private ResMediateur mediateur;
	/** Factory permettant de créer des réseaux. */
	private FactoryReseau factory;
	
	/**
     * Constructeur du système.
     */
	public Systeme() {
		this.mediateur = new ResMediateur();
        this.factory = new FactoryReseau(); // instance pour créer des réseaux
    }

	/**
     * Ajoute un réseau standard avec vérification automatique.
     *
     * @param nom nom du réseau
     * @param adresse adresse IP du réseau
     * @param nbSwitchs nombre de switchs
     * @param nbMachines nombre de machines
     * @param estManage si les switchs sont managés
     * @return true si le réseau est valide et ajouté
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

     // Vérifie si le réseau existe déjà
        if (!valide || existeDeja(adresse, ipsSwitchs, ipsMachines)) {
            if (existeDeja(adresse, ipsSwitchs, ipsMachines)) {
                System.out.println("Erreur : un réseau identique existe déjà !");
            }
            return false;
        }

        mediateur.getReseaux().add(r);
        notifyObs();
        return true;
    }

	/**
     * Supprime un réseau par nom.
     *
     * @param nom nom du réseau
     * @return true si supprimé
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
   *
   * @param nom nom du réseau à modifier
   * @param nouvelleAdresse nouvelle adresse IP
   * @param nbSwitchs nouveau nombre de switchs
   * @param nbMachines nouveau nombre de machines
   * @param estManage si les switchs sont managés
   * @return true si modification validée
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
   * Retourne un réseau par son nom.
   *
   * @param nom nom du réseau
   * @return réseau ou null si absent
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
     * Affiche un réseau regroupé par switch.
     *
     * @param nomReseau nom du réseau
     * @return texte généré
     */
	public String afficherParSwitch(String nomReseau) {
        Reseau r = getReseau(nomReseau);
        if (r == null) return "Réseau introuvable";

        AfficheSwitch visiteur = new AfficheSwitch();
        r.applique(visiteur);
        return visiteur.getTexte();
    }

	/**
     * Affiche la liste de toutes les machines d'un réseau.
     *
     * @param nomReseau nom du réseau
     * @return texte généré
     */
    public String afficherToutesMachines(String nomReseau) {
        Reseau r = getReseau(nomReseau);
        if (r == null) return "Réseau introuvable";

        AfficheListeMachine visiteur = new AfficheListeMachine();
        r.applique(visiteur);
        return visiteur.getTexte();
    }

    /**
     * Retourne le nombre de réseaux.
     *
     * @return nombre de réseaux gérés
     */
    public int getNombreReseaux() {
        return mediateur.getReseaux().size();
    }

    /**
     * Importe des réseaux depuis un fichier JSON.
     *
     * @param chemin chemin du fichier JSON
     * @return nombre de réseaux importés
     */
    public int importerReseauxDepuisJSON(String chemin) {
        List<Reseau> reseauxImportes = NouvelleFactory.chargerReseauxDepuisJSON(chemin);
        mediateur.getReseaux().addAll(reseauxImportes);
        return reseauxImportes.size();
    }

    /**
     * Retourne la liste complète des réseaux (copie défensive).
     *
     * @return liste de réseaux
     */
    public List<Reseau> getTousLesReseaux() {
        return new ArrayList<>(mediateur.getReseaux());
    }
    
    private boolean existeDeja(String adresse, List<Integer> ipsSwitchs, List<Integer> ipsMachines) {
        for (Reseau r : mediateur.getReseaux()) {
            List<Integer> existingSwitches = r.getLesSwitchs().stream()
                                            .map(SwitchReseau::getNumeroIp)
                                            .toList();
            List<Integer> existingMachines = r.getLesMachines().stream()
                                            .map(Machine::getNumeroIp)
                                            .toList();
            if (r.getAdresse().equals(adresse) &&
                existingSwitches.equals(ipsSwitchs) &&
                existingMachines.equals(ipsMachines)) {
                return true;
            }
        }
        return false;
    }
}
