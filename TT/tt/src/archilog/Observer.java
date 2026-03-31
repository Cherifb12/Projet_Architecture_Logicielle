package archilog;
/**
 * Interface représentant un observateur dans le patron de conception Observer.
 * Les classes implémentant cette interface doivent réagir lorsqu'une mise
 * à jour est notifiée par un sujet.
 */
public interface Observer {
	/**
     * Méthode appelée lorsqu'un sujet notifie une mise à jour.
     */
	void update();

}
