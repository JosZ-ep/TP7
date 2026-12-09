package AgenceLocation;

public class Branche2 extends Vehicule {
	
	String Client;
	
	public Branche2(String Marticule, String Type,String C) {
		super(Marticule,Type);
		this.Client = null;
		
		
	}

	public void Used(String C) {
		this.Client=C;
		this.Disponibilite=false;
	}

	public String getClient() {
		return Client;
	}

	public void setClient(String client) {
		Client = client;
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