package AgenceLocation;

public class Material {
	String Matricule;
	String Name;
	long QTE;
	String Location;
	
	
	public Material (String M, String N, long QTE) {
		this.Matricule=M;
		this.Name=N;
		this.QTE=QTE;
		
	}


	public String getMatricule() {
		return Matricule;
	}


	public void setMatricule(String matricule) {
		Matricule = matricule;
	}


	public String getName() {
		return Name;
	}


	public void setName(String name) {
		Name = name;
	}


	public long getQTE() {
		return QTE;
	}


	public void setQTE(long qTE) {
		QTE = qTE;
	}
	

	public String getLocation() {
		return Location;
	}


	public void setLocation(String location) {
		Location = location;
	}


	@Override
	public String toString() {
		return "Material [Matricule=" + Matricule + ", Name=" + Name + "]";
	}
	
	
}
