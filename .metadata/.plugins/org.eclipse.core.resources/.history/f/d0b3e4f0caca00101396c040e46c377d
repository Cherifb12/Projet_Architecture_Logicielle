package archilog;

//import java.util.ArrayList;
import java.util.List;

/**
 * Représente un réseau contenant des machines et des switchs.
 * Cette classe peut être visitée par un {@link InterVisiteur}
 * dans le cadre du pattern Visiteur.
 */
public class Reseau implements ElementVisites {
  private String nom;
  private String adresse;
  private Integer passerelle;
  private Integer masqueSousReseau;
  private List<Machine> lesMachines;
  private List<SwitchReseau> lesSwitchs;

  /**
     * Crée un nouveau réseau.
     *
     * @param nom              nom du réseau
     * @param adresse          adresse IP du réseau
     * @param passerelle       adresse de la passerelle
     * @param masqueSousReseau masque de sous-réseau
     */
  public Reseau(String nom, String adresse, Integer passerelle, Integer masqueSousReseau) {
    this.nom = nom;
    this.adresse = adresse;
    this.passerelle = passerelle;
    this.masqueSousReseau = masqueSousReseau;
  }
  
  public String getNom() {
    return nom;
  }

  public void setNom(String nom) {
    this.nom = nom;
  }

  public String getAdresse() {
    return adresse;
  }
  
  public void setAdresse(String adresse) {
    this.adresse = adresse;
  }

  public Integer getPasserelle() {
    return passerelle;
  }
  
  public void setPasserelle(Integer passerelle) {
    this.passerelle = passerelle;
  }

  public Integer getMasqueSousReseau() {
    return masqueSousReseau;
  }
  
  public void setMasqueSousReseau(Integer masqueSousReseau) {
    this.masqueSousReseau = masqueSousReseau;
  }

  public List<Machine> getLesMachines() {
    return lesMachines;
  }
  
  public void setLesMachines(List<Machine> lesMachines) {
    this.lesMachines = lesMachines;
  }

  public List<SwitchReseau> getLesSwitchs() {
    return lesSwitchs;
  }
  
  public void setLesSwitchs(List<SwitchReseau> lesSwitchs) {
    this.lesSwitchs = lesSwitchs;
  }


  @Override
    public void applique(InterVisiteur visiteur) {
    visiteur.agitSur(this);  // identique aux exemples
  }


}