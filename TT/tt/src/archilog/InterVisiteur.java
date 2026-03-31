package archilog;

/**
 * Interface représentant un visiteur dans le cadre du pattern Visiteur.
 * Chaque méthode définit l'action effectuée par le visiteur lorsqu'il
 * "visite" un type particulier d'élément du réseau.
 */
public interface InterVisiteur {
  /**
     * Action exécutée lorsque le visiteur agit sur un {@link Reseau}.
     *
     * @param r le réseau sur lequel le visiteur doit opérer
     */
  void agitSur(Reseau r);
  /**
     * Action exécutée lorsque le visiteur agit sur un {@link SwitchReseau}.
     *
     * @param s le switch réseau sur lequel le visiteur doit opérer
     */
  
  void agitSur(SwitchReseau s);
  
  /**
     * Action exécutée lorsque le visiteur agit sur une {@link Machine}.
     *
     * @param m la machine sur laquelle le visiteur doit opérer
     */
  
  void agitSur(Machine m);
}
