package Partie1;

/*
1- classes: Playlist, Test
2- Attribut: titre, durre
	methode: getTitre setDuree toString
	constructeur: Playlist()
3- Playlist(String titre, int durre)
Le role c'est de saisir le titre de ce playlist et du saisir son dure

4- "Voyage musical 45 minutes"
	"Relaxation"
	"Voyage musical 60 minutes"
	
5-	Methode setDuree
6-	oui, on peut afficher directement pl1 grace a "toString"



7-class mere:	Trajet
class fille: TajetGuide

8- role de extends c'est de herite la class mere de ses attribut et de ses methode

9- super(destination,distance) permet de manipuler les attribut herite de la class mere

10- "El Jem - 42 km - Guide: Sami"
	"El Jem"
	"42"
	
11-	Non, les attribut destination et distance ne sont pas directement accessible dans trajetguide car il sont 
des attribut qui sont prive au niveau de class mere

12- la methode toString() de trajetGuide a utilise super.toString() pour avoir leString du 
Trajet et l avoir de son toString

13-
"El Jem - 42 km - Guide: " <- Erreur il ya justement un constructure qui besoin les 3 attribut
"El Jem - 42 km - Guide: Sami"
"Mahdia - 10 km - Guide: Amine"
"Monastir - 55 km - Guide: Nour"

	
 */
