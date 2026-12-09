package GestionParcour;

public class Test {
	
	
	public static void main(String[] args) {
	Parcours P1 = new Parcours("SIGMA","BARCA",120);
	Parcours P2 = new Parcours("GARNA","MADRID",153);
	
	ParcoursGuide G1 = new ParcoursGuide(P1,"Mbappe");
	
	System.out.println(P1);
	System.out.println(P2);
	System.out.println(G1);
	P1.setDuree(900);
	System.out.println(P1);
	
	String ville="Mahdia";
	String activite="Visite guidee";
	System.out.println("4- Manipulation");
	
	System.out.println(ville.length());
	
	System.out.println(ville.charAt(1));
	System.out.println(ville.substring(1,3));
	System.out.println(ville.concat(activite));
	System.out.println(ville.equals(activite));
	
	}

}
