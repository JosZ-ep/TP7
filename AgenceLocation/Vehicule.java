package AgenceLocation;

public class Vehicule {
	String Matricule;
	String Type;
	String Location;
	Boolean Disponibilite;
	
	
	
	
	public Vehicule(String M, String Type) {
		this.Matricule=M;
		this.Type=Type;
		this.Disponibilite = false;
		this.Location="ICI";
		
		
	}

	public String getLocation() {
		return Location;
	}

	public void setLocation(String location) {
		Location = location;
	}

	public Boolean getDisponibilite() {
		return Disponibilite;
	}

	public void setDisponibilite(Boolean disponibilite) {
		Disponibilite = disponibilite;
	}

	public String getMatricule() {
		return Matricule;
	}

	public void setMatricule(String matricule) {
		Matricule = matricule;
	}

	public String getType() {
		return Type;
	}

	public void setType(String type) {
		Type = type;
	}

	@Override
	public String toString() {
		return "Vehicule [Matricule=" + Matricule + ", Type=" + Type + "]";
	}
	
	
}
