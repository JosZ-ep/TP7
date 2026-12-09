package GestionParcour;

public class Parcours {
	String intitule;
	String villgeDepart;
	int duree;
	public Parcours(String i,String vd, int d) {
		this.intitule=i;
		this.villgeDepart=vd;
		this.duree=d;
		
	}
	public String getIntitule() {
		return intitule;
	}
	public String getVillgeDepart() {
		return villgeDepart;
	}

	public int getDuree() {
		return duree;
	}
	public void setDuree(int duree) {
		this.duree = duree;
	}
	
	
	@Override
	public String toString() {
		return "Parcours [intitule=" + intitule + ", villgeDepart=" + villgeDepart + ", duree=" + duree + "]";
	}
	
	
	

}
