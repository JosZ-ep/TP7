package GestionParcour;

public class ParcoursGuide extends Parcours {
	String NomGuide;
	
	public ParcoursGuide(String i, String vd, int d, String NG) {
		super(i,vd,d);
		this.NomGuide=NG;
		}
	public ParcoursGuide(Parcours P,String NG) {
		super(P.intitule,P.villgeDepart,P.duree);
		this.NomGuide=NG;
		}

	public String getNomGuide() {
		return NomGuide;
	}

	@Override
	public String toString() {
		return "ParcoursGuide [NomGuide=" + NomGuide + ", intitule=" + intitule + ", villgeDepart=" + villgeDepart
				+ ", duree=" + duree + "]";
	}

	
	
}
