package archilog;

import java.util.ArrayList;
import java.util.List;
/**
 * Médiateur contenant et gérant la liste des réseaux.
 */
public class ResMediateur {
	/** Liste des réseaux gérés par le médiateur. */
	private List<Reseau> reseaux = new ArrayList<>();
	/**
     * Retourne la liste des réseaux gérés.
     *
     * @return liste des réseaux
     */
    public List<Reseau> getReseaux() {
        return reseaux;
    }

}
