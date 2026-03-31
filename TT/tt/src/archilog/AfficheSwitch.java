package archilog;
/**
 * Visiteur qui affiche les informations d'un réseau,
 * de ses switchs et de ses machines.
 */
public class AfficheSwitch implements InterVisiteur {
	/** Texte accumulé contenant l'affichage généré. */
	private String texte = "";
	/**
     * Renvoie le texte généré par le visiteur.
     *
     * @return le texte généré
     */
    public String getTexte() {
        return texte;
    }
    /**
     * Action du visiteur appliquée à un réseau.
     *
     * @param reseau le réseau visité
     */
    @Override
    public void agitSur(Reseau r) {
        texte += "=== Réseau " + r.getNom() + " ===\n";
        for (SwitchReseau sw : r.getLesSwitchs()) {
            sw.applique(this); // visite chaque switch
        }
    }
    /**
     * Action du visiteur appliquée à un switch réseau.
     *
     * @param sw le switch visité
     */
    @Override
    public void agitSur(SwitchReseau s) {
        texte += "\nSwitch IP : " + s.getNumeroIp() + "\n";
        // Les machines reliées seront affichées par le visiteur Machine
    }
    /**
     * Action du visiteur appliquée à une machine.
     *
     * @param machine la machine visitée
     */
    @Override
    public void agitSur(Machine m) {
        texte += " - Machine " + m.getNom() + " (IP : " + m.getNumeroIp() + ")\n";
    }
}
