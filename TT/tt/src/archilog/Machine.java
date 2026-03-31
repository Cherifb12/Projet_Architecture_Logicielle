package archilog;
/**
 * Représente une machine dans un réseau, identifiée par un numéro IP,
 * un nom, et reliée à un switch.
 */
public class Machine implements ElementVisites{
	/** Numéro IP de la machine. */
	private Integer numeroIp;
	/** Nom de la machine. */
	private String nom;
	/** Switch auquel la machine est connectée. */
	private SwitchReseau leSwitch;
	/**
     * Constructeur de la machine.
     *
     * @param numeroIp numéro IP de la machine
     * @param nom nom de la machine
     * @param leSwitch switch auquel la machine est connectée
     */
	public Machine(Integer numeroIp, String nom, SwitchReseau leSwitch ) {
		this.numeroIp= numeroIp;
		this.nom=nom;
		this.leSwitch=leSwitch;
	}
	/**
     * Retourne le nom de la machine.
     *
     * @return le nom de la machine
     */
	public String getNom() { return nom; }
	/**
     * Définit le nom de la machine.
     *
     * @param nom nouveau nom
     */
    public void setNom(String nom) { this.nom = nom; }
    /**
     * Retourne le numéro IP de la machine.
     *
     * @return numéro IP
     */
    public Integer getNumeroIp() { return numeroIp; }
    /**
     * Définit le numéro IP de la machine.
     *
     * @param numeroIp nouveau numéro IP
     */
    public void setNumeroIp(Integer numeroIp) { this.numeroIp = numeroIp; }
    /**
     * Retourne le switch auquel la machine est connectée.
     *
     * @return le switch de la machine
     */
    public SwitchReseau getLeSwitch() { return leSwitch; }
    /**
     * Définit le switch auquel la machine est connectée.
     *
     * @param leSwitch nouveau switch
     */
    public void setLeSwitch(SwitchReseau leSwitch) { this.leSwitch = leSwitch; }
    
    /**
     * Applique un visiteur à cette machine.
     *
     * @param visiteur visiteur à appliquer
     */
    @Override
    public void applique(InterVisiteur visiteur) {
        visiteur.agitSur(this);
    }
	
	
}
