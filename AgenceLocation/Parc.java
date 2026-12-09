package AgenceLocation;

import java.util.ArrayList;

public class Parc {
	
	ArrayList<Vehicule> Parc;
	
	public void EngisterMat(Vehicule M) {
		Parc.add(M);
		
	}
	
	public void DeleteVEH(String MS) {
		for(int i=0; i<Parc.size();i++) {
			if(Parc.get(i).Matricule.equals(MS)) {
				Parc.remove(i);
			}
		}
		
		
	}
	public Vehicule Recherche(String MS) {
		for(int i=0; i<Parc.size();i++) {
			if(Parc.get(i).Matricule.equals(MS)) {
				return Parc.get(i);
			
			}
		
		}
		return null;
	}
	public void Location(String MS,String Location) {
		Vehicule M = Recherche(MS);
		
		M.setLocation(Location);
		
		if(Location.equals("Entreprise")) {
			System.out.println("RETOUR");
		}
		
	}

	@Override
	public String toString() {
		return "Parc [Parc=" + Parc + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}
	
	
}
