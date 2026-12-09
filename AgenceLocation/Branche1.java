package AgenceLocation;

public class Branche1 extends Vehicule {
	
	int	poids;
	String client;
	public Branche1(String Marticule, String Type,int poids,String Client) {
		super(Marticule,Type);
		this.poids = poids;
		this.client=Client;
	}
	
	public void setDisponibilite(boolean D) {
		this.Disponibilite=D;
		
	}
	
	public Boolean getDisponibilite() {
		return this.Disponibilite;
	}
	
	
	
	public void setLocation(String L) {
		this.Location=L;
	}
	
	public String getLocation() {
		return this.Location;
	}
	
	
	
	

}
