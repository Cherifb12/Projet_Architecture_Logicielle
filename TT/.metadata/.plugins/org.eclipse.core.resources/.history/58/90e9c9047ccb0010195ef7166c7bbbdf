package archilog;


public class SwitchReseau implements ElementVisites {
	private Integer numeroIp;
	private Boolean estManage;
	
	public SwitchReseau(Integer numeroIp, Boolean estManage) {
		this.numeroIp=numeroIp;
		this.estManage=estManage;
	}
	
	public Integer getNumeroIp() { return numeroIp; }
    public void setNumeroIp(Integer numeroIp) { this.numeroIp = numeroIp; }
    
    public Boolean getEstManage() { return estManage; }
    public void setEstManage(Boolean estManage) { this.estManage = estManage; }
    
    @Override
    public void applique(InterVisiteur visiteur) {
        visiteur.agitSur(this);
    }

}
