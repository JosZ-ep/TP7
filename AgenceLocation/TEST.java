package AgenceLocation;

public class TEST {

	public static void main(String[] args) {
		Branche1 b1 = new Branche1("123 TUN 4567", "Camion", 8000, null);
		Branche1 b2 = new Branche1("456 TUN 8910", "Camion-grue", 12000, null);
		Branche2 b3 = new Branche2("VELO-01", "Velo", null);
		Branche2 b4 = new Branche2("TROT-01", "Trottinette", null);
		Branche2 b5 = new Branche2("SKT-01", "Skateboard-ELEC", null);
		Branche2 b6 = new Branche2("PRCH-01","Porshe-911",null);
		b1.setDisponibilite(true);
		b2.setDisponibilite(true);
		b3.setDisponibilite(true);
		b4.setDisponibilite(true);
		b5.setDisponibilite(true);
		System.out.println(b6);
		System.out.println("- Parc -");
		System.out.println(b1 + " dispo: " + b1.getDisponibilite());
		System.out.println(b2 + " dispo: " + b2.getDisponibilite());
		System.out.println(b3 + " dispo: " + b3.getDisponibilite());
		System.out.println(b4 + " dispo: " + b4.getDisponibilite());

	
		System.out.println("\n--- Location ---");
		b3.Used("Ali");
		System.out.println(b3 + " client: " + b3.getClient() + " dispo: " + b3.getDisponibilite());

		System.out.println("\n--- Retour ---");
		b3.setClient(null);
		b3.setDisponibilite(true);
		System.out.println(b3 + " client: " + b3.getClient() + " dispo: " + b3.getDisponibilite());

		
		b1.setLocation("CHANTIER");
		System.out.println("\n" + b1 + " location: " + b1.getLocation());
		
		
		
		
		
	}
}