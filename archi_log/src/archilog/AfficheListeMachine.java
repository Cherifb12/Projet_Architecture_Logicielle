package archilog;

/**
 * Visiteur permettant d'afficher la liste des machines d'un réseau.
 */
public class AfficheListeMachine implements InterVisiteur {
  /**
     * Texte construit progressivement par le visiteur.
     */
  private String texte = "";
  /**
   * Retourne le texte généré.
   *
   * @return texte généré par le visiteur
   */
  
  public String getTexte() {
    return texte;
  }
  /**
     * Action du visiteur lorsqu'il visite un réseau.
     */
  
  @Override
  public void agitSur(Reseau r) {
    texte += "=== Liste des machines du réseau " + r.getNom() + " ===\n";
    for (Machine m : r.getLesMachines()) {
      m.applique(this);
    }
  }
    
  /**
     * Action du visiteur lorsqu'il visite un switch.
     * Ce visiteur n'affiche pas les switchs.

     */
    
  @Override
  public void agitSur(SwitchReseau s) {
        // Ce visiteur n'affiche pas les switchs
  }
  /**
   * Action du visiteur lorsqu'il visite une machine.
   */
  
  @Override
  public void agitSur(Machine m) {
    texte += "Machine : " + m.getNom() + " | IP : " + m.getNumeroIp();
    if (m.getLeSwitch() != null) {
      texte += " | Switch : " + m.getLeSwitch().getNumeroIp();
    }
    texte += "\n";
  }
}
