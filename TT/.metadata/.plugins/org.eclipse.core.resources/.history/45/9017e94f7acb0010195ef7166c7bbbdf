package archilog;

public class AfficheSwitch implements InterVisiteur {
	private String texte = "";

    public String getTexte() {
        return texte;
    }

    @Override
    public void agitSur(Reseau r) {
        texte += "=== Réseau " + r.getNom() + " ===\n";
        for (SwitchReseau sw : r.getLesSwitchs()) {
            sw.applique(this); // visite chaque switch
        }
    }

    @Override
    public void agitSur(SwitchReseau s) {
        texte += "\nSwitch IP : " + s.getNumeroIp() + "\n";
        // Les machines reliées seront affichées par le visiteur Machine
    }

    @Override
    public void agitSur(Machine m) {
        texte += " - Machine " + m.getNom() + " (IP : " + m.getNumeroIp() + ")\n";
    }
}
