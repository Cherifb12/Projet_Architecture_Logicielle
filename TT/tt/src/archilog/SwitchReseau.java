package archilog;

/**
 * Représente un switch réseau identifié par une adresse IP
 * et pouvant être managé ou non.
 */
public class SwitchReseau implements ElementVisites {
	/** Numéro IP du switch. */
	private Integer numeroIp;
	/** Indique si le switch est managé. */
	private Boolean estManage;
	/**
     * Constructeur du switch réseau.
     *
     * @param numeroIp numéro IP du switch
     * @param estManage indique si le switch est managé
     */
	public SwitchReseau(Integer numeroIp, Boolean estManage) {
		this.numeroIp=numeroIp;
		this.estManage=estManage;
	}
	/**
     * Retourne le numéro IP du switch.
     *
     * @return numéro IP
     */
	public Integer getNumeroIp() { return numeroIp; }
	/**
     * Définit le numéro IP du switch.
     *
     * @param numeroIp nouveau numéro IP
     */
    public void setNumeroIp(Integer numeroIp) { this.numeroIp = numeroIp; }
    /**
     * Retourne vrai si le switch est managé.
     *
     * @return true si managé, sinon false
     */
    public Boolean getEstManage() { return estManage; }
    /**
     * Définit si le switch est managé.
     *
     * @param estManage nouvelle valeur du statut managé
     */
    public void setEstManage(Boolean estManage) { this.estManage = estManage; }
    /**
     * Applique un visiteur à ce switch.
     *
     * @param visiteur visiteur à appliquer
     */
    @Override
    public void applique(InterVisiteur visiteur) {
        visiteur.agitSur(this);
    }

}
