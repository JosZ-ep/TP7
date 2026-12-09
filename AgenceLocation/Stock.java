package AgenceLocation;
import java.util.ArrayList;


public class Stock{
	
	ArrayList<Material> Stock;
	
	
	
	public Stock() {
		Stock = new ArrayList<Material>();
		
	}
	
	public void EngisterMat(Material M) {
		Stock.add(M);
		
	}
	
	public void AfficherEquipement() {
		int i;
		for(i=0;i<Stock.size();i++) {
			System.out.println(Stock.get(i));
			
		}
	}
	
	public Material Recherche(String MS) {
		for(int i=0; i<Stock.size();i++) {
			if(Stock.get(i).Matricule.equals(MS)) {
				return Stock.get(i);
			
			}
		
		}
		return null;
	}
	
	public void ChangeMat(String MS, long qte, String Na) {
		Material M1 = Recherche(MS);
		M1.setQTE(qte);
		M1.setName(Na);
		
	}
	
	public void DeleteMat(String MS) {
		for(int i=0; i<Stock.size();i++) {
			if(Stock.get(i).Matricule.equals(MS)) {
				Stock.remove(i);
			}
		}
	}
	
	public void Location(String MS,String Location) {
		Material M = Recherche(MS);
		
		M.setLocation(Location);
		
		if(Location.equals("Entreprise")) {
			System.out.println("RETOUR");
		}
		
	}

	@Override
	public String toString() {
		return "Stock [Stock=" + Stock + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}
	
	
}
