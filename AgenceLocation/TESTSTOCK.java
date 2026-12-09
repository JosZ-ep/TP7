package AgenceLocation;

public class TESTSTOCK {

	public static void main(String[] args) {
		Stock s = new Stock();

		Material m1 = new Material("MAT01", "Marteau", 10);
		Material m2 = new Material("MAT02", "Perceuse", 5);
		Material m3 = new Material("MAT03", "Echelle", 3);

		
		s.EngisterMat(m1);
		s.EngisterMat(m2);
		s.EngisterMat(m3);

		System.out.println("--- Stock initial ---");
		s.AfficherEquipement();

		
		System.out.println("\n--- Recherche ---");
		System.out.println(s.Recherche("MAT02"));
		System.out.println(s.Recherche("XXX"));

		
		System.out.println("\n--- Modification ---");
		s.ChangeMat("MAT01", 20, "Gros marteau");
		Material m = s.Recherche("MAT01");
		System.out.println(m + " qte: " + m.getQTE());

		
		System.out.println("\n--- Location ---");
		s.Location("MAT03", "Chantier");
		System.out.println("Location: " + s.Recherche("MAT03").getLocation());
		s.Location("MAT03", "Entreprise");
		System.out.println("Location: " + s.Recherche("MAT03").getLocation());
		
		
		System.out.println(m1);
		
		System.out.println("\n--- Suppression ---");
		s.DeleteMat("MAT02");
		s.AfficherEquipement();
		
		
		
		System.out.println(s);
	}
}