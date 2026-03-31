package archilog;
/**
 * Représente un élément pouvant être visité par un visiteur
 * selon le pattern de conception Visiteur.
 */
public interface ElementVisites {
        void applique(InterVisiteur visiteur);
}
