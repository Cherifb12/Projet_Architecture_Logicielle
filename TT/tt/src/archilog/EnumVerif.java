package archilog;

/**
 * Enumération représentant les différents codes de vérification possibles
 * lors de la validation d'une adresse IP, d'un masque ou d'un switch.
 */
public enum EnumVerif {
    /**
     * L'adresse est absente.
     */

    ADRESSE_ABSENTE,
    /**
     * Le format de l'adresse est invalide.
     */
    ADRESSE_INVALIDE_FORMAT,
    /**
     * Un des octets de l'adresse est invalide.
     */
    ADRESSE_INVALIDE_OCTET,
    /**
     * L'adresse est valide.
     */
    ADRESSE_VALIDE,
    /**
     * Le masque est absent.
     */
    
    MASQUE_ABSENT,
    /**
     * Le masque est invalide.
     */
    MASQUE_INVALIDE,
    /**
     * Le masque est valide.
     */
    MASQUE_VALIDE,
    /**
     * L'adresse IP est absente.
     */
    IP_ABSENTE,
    /**
     * L'adresse IP est en dehors du masque réseau.
     */
    IP_HORS_MASQUE,
    /**
     * Les adresses IP sont valides.
     */
    IPS_VALIDES,
    /**
     * Un switch possède déjà cette adresse IP (doublon).
     */
    DOUBLON_SWITCH,
    /**
     * Une machine possède déjà cette adresse IP (doublon).
     */
    DOUBLON_MACHINE,
    /**
     * Toutes les adresses IP sont uniques.
     */
    IP_UNIQUES
}
