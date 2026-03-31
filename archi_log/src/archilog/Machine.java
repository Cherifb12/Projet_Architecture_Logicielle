package archilog;

public class Machine implements ElementVisites{
	private Integer numeroIp;
	private String nom;
	private SwitchReseau leSwitch;
	
	public Machine(Integer numeroIp, String nom, SwitchReseau leSwitch ) {
		this.numeroIp= numeroIp;
		this.nom=nom;
		this.leSwitch=leSwitch;
	}
	public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public Integer getNumeroIp() { return numeroIp; }
    public void setNumeroIp(Integer numeroIp) { this.numeroIp = numeroIp; }

    public SwitchReseau getLeSwitch() { return leSwitch; }
    public void setLeSwitch(SwitchReseau leSwitch) { this.leSwitch = leSwitch; }
    
    
    @Override
    public void applique(InterVisiteur visiteur) {
        visiteur.agitSur(this);
    }
	
	
}
