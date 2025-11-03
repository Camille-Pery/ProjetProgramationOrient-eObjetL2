package Vision;

import Entities.*;
import List.ListEnnemies;

import java.util.*;
import Entities.Bullet;

public class VisionTerminale implements Runnable,VisionJeu{
	private final String BackgroundGreen="\u001B[42m";
	private final String BackgroundYellow="\u001B[43m";
	private final String BackgroundRed="\u001B[41m";
	private final String BackgroundReset="\u001B[0m";
	private final String carotte="\u001B[33m carotte \u001B[0m";
	private final String tomate="\u001B[31m tomate \u001B[0m";
	private final String salade="\u001B[92m salade \u001B[0m";
	private final String or="\u001B[93m or \u001B[0m";
	private final Tourelle[] tourellePossable= {new LapinArcher(0,0),new Buche(0,0),new Chat(0,0),new Chien(0,0),new Taupe(0,0),new Abeille(0,0),new Escargot(0,0),new Grenouille(0,0),new Ecureuil(0,0),new Sanglier(0,0)};
	private final int nombreColone;
	private final int nombreLigne;
	private final int TileSize;
	private GameModele gameModele;
	private Thread gameThread;
	private String[][] mapColor;
	private Scanner sc = new Scanner(System.in);
	private int Difficulté;
	private boolean estInfini;
	
	
	
	public VisionTerminale (int TileSize,int nombreColone,int nombreLigne) {
		boolean actionSuivante=false;
		while(!actionSuivante) {
		System.out.println("Voulez vous jouer en mode Infini(I) ou normal (N) ?");
		String reponse =sc.next();
		
		switch(reponse) {
		case "I":estInfini=true;
		 actionSuivante=true;
		         break;
		    
		case "N":estInfini=false;
		 actionSuivante=true;
		         break;
		   
		 default :System.out.println("Vous avez mis une lettre qui n'est pas parmis les option.");
		
		
		}}
		actionSuivante=false;
		while(!actionSuivante) {
		System.out.println("Voulez vous jouez en mode facile(1),normal (2) ou Difficile(3) ?");
		Difficulté=getNextInt();
		if(Difficulté>0 && Difficulté<4) {
			actionSuivante=true;
		}else {
			System.out.println("Vous avez mis une difficulté qui n'est pas parmis les option.");
		}
		}
		
	    this.gameModele=new GameModele(TileSize,nombreColone,nombreLigne,estInfini,Difficulté,this,0);
	    Bullet.initialiseTileSize(TileSize); //permet d'initialiser TileSize dans Bullet
		Entity.setTileSize(TileSize);
		this.TileSize=TileSize;
		this.nombreColone=nombreColone;
		this.nombreLigne=nombreLigne-1;
		mapColor=new String[nombreLigne][nombreColone];
		StartGameThread();
	}
	
	@Override
	public void run() {
		
		while (gameThread != null) {
			
			for(int i=0;i<90;i++) {
				gameModele.update();
			}
			
			drawTerminale();
			demandeNextAction();
		}
		}
		
public void newGame() {
	boolean actionSuivante=false;
	while(!actionSuivante) {
	System.out.println("Voulez vous jouer en mode Infini(I) ou normal (N) ?");
	String reponse =sc.next();
	
	switch(reponse) {
	case "I":estInfini=true;
	 actionSuivante=true;
	         break;
	    
	case "N":estInfini=false;
	 actionSuivante=true;
	         break;
	   
	 default :System.out.println("Vous avez mis une lettre qui n'est pas parmis les option.");
	
	
	}}
	actionSuivante=false;
	while(!actionSuivante) {
	System.out.println("Voulez vous jouez en mode facile(1),normal (2) ou Difficile(3) ?");
	Difficulté=getNextInt();
	if(Difficulté>0 && Difficulté<4) {
		actionSuivante=true;
	}else {
		System.out.println("Vous avez mis une difficulté qui n'est pas parmis les option.");
	}
	}
	
    this.gameModele=new GameModele(TileSize,nombreColone,nombreLigne+1,estInfini,Difficulté,this,0);
    Bullet.initialiseTileSize(TileSize); //permet d'initialiser TileSize dans Bullet
	Entity.setTileSize(TileSize);
	mapColor=new String[nombreLigne+1][nombreColone];
}
	
	
	public void StartGameThread() {
		gameThread=new Thread(this);
		gameThread.start();
	}
	
	public void actualiseMapColor() {
		for (int i=0;i<nombreLigne;i++) {
			for(int j=0;j<nombreColone;j++) {
				if(gameModele.getTileManager().estPlacable(j, i)) {
					mapColor[i][j]=BackgroundYellow;
				}else {
					mapColor[i][j]=BackgroundGreen;
				}
			}
		}
		ListEnnemies[] listEnnemies=gameModele.getListEnnemies();
		for(int i=0;i<gameModele.getListEnnemies().length;i++) {
		ListEnnemies e=listEnnemies[i];
		while(e.getSuivant()!=null) {
			e=e.getSuivant();
			mapColor[e.getEnnemie().getY()/TileSize][e.getEnnemie().getX()/TileSize]=BackgroundRed;
			}
		}
	}
	
	public void drawTerminale() {
		System.out.println(gameModele.pvRestant());
		actualiseMapColor();
		String name=" ";
		for (int compteurColone=0;compteurColone<nombreColone;compteurColone++) {
			System.out.print( "  "+ compteurColone+" ");
		}System.out.println();
		for (int i=0;i<nombreLigne;i++) {
			for(int u=0;u<nombreColone*4;u++) {
				System.out.print("-");
			}System.out.println();
			for(int j=0;j<nombreColone;j++) {
				
				//regarde la tourelle presente pour si il y en a une la noté sur le terminale grâce à son Initiale en majuscule
				Tourelle actualTourelle=gameModele.getTileManager().getTourelle(j, i);
				if(actualTourelle!=null) {
					name=actualTourelle.getInitial();
				}else {
					name=" ";
				}
				
				
				//affiche la tourelle avec si c'est un endroit placable va mettre le fond en jaune sinon en vert
				System.out.print("|");
				
					System.out.print(mapColor[i][j]+"\u001B[30m "+name+" "+BackgroundReset);
			}
			System.out.println("|"+i);
		}
	}
	
	public void demandeNextAction() {
		System.out.println();
		while(true) {
		System.out.println("Que voulez vous faire (Répondez le chiffre correspondant à votre choix parmis les suivants) ?");
		System.out.println("0) Paser au prochain tour.");
		System.out.println("1) Ajouter une Tourelle.");
		System.out.println("2) Regarder une Tourelle.");
		System.out.println("3) Regarder les ennemies sur une case.");
		int reponse=getNextInt();
		
		switch(reponse) {
		case 0 :
			return;
			
		case 1 :
			ajouterTourelle();
			break;
			
		case 2 :
			voirTourelle();
			break;
		
		case 3:
			voirEnnemie();
			break;
	    default :
	    	System.out.println("Nous n'avons pas compris ce que vous voulez faire.");
	    	demandeNextAction();
		   break;
		
		}
		
	}}
	
	public void voirEnnemie() {
		int x=0;
		int y=0;
		LinkedList<Ennemie> listEnnemiesStocké=new LinkedList<>();
		System.out.println("Dans qu'elle colone est la case que vous voulez voire ?");
		x=sc.nextInt();
		System.out.println("Dans qu'elle ligne est la case que vous voulez voire ?");
		y=sc.nextInt();
		ListEnnemies listEnnemieDelaLigneCiblee=gameModele.getListEnnemies()[y-3];//changé nom
		while(listEnnemieDelaLigneCiblee.getSuivant()!=null) {
			listEnnemieDelaLigneCiblee=listEnnemieDelaLigneCiblee.getSuivant();
			System.out.println(639/64);
			if(listEnnemieDelaLigneCiblee.getEnnemie().getX()/TileSize==x) {
				listEnnemiesStocké.add(listEnnemieDelaLigneCiblee.getEnnemie());
				
			}
		}
	   if(listEnnemiesStocké.size()==0) {
		   System.out.println("Il n'y a pas d'ennemies dans cette case");
	   }else {
		   System.out.println("Il y a "+listEnnemiesStocké.size()+" dans cette ligne");
		   while(true) {
			   System.out.println("Qu'elle ennemie voulez vous voir ?");
			   int i=1;
			   System.out.println("0) Aucun et revenir au menu.");
			   for(Ennemie e:listEnnemiesStocké) {
				   System.out.println(i+") "+e.getNom());
			   }
			   int reponse =sc.nextInt();
			   if(reponse==0) {
				   return;
			   }
			   
			   if(reponse-1<listEnnemiesStocké.size()) {
				  listEnnemiesStocké.get(reponse-1).DescriptionEntity();
			   }
			   
		   }
	   }
	}
	
	public void ajouterTourelle() {
		while(true) {
		gameModele.setAddTourelle(false);
		System.out.println("Qu'elle type de tourelle voulez vous ?");
		boolean[] estDebloquer=gameModele.getEstDebloquer();
		for(int i=0;i< estDebloquer.length;i++) {
			if(estDebloquer[i]) {
				int[] prix=tourellePossable[i].getPrice();
			System.out.println((i+1)+") "+gameModele.getNomTourelle()[i]+" pour "+prix[0]+" "+carotte+", "+prix[1]+" "+tomate+" et "+prix[2]+" "+salade);
		}
		}
		System.out.println("0) Annulé");
		int reponse=getNextInt();
		if(reponse==0) {
			return;
		}
		if(reponse-1 < tourellePossable.length && reponse >=0) {
			gameModele.setAddTourelle(true);
			gameModele.setNextTourelle(tourellePossable[reponse-1].copieTourelle());
			int x=0;
			int y=0;
			System.out.println("Dans qu'elle colone voulez placer votre Tourelle ?");
			x=sc.nextInt();
			System.out.println("Dans qu'elle ligne voulez placer votre Tourelle ?");
			y=sc.nextInt();
			if(gameModele.getTileManager().estDans(x, y)) {
				if(gameModele.getTileManager().estPlacable(x, y)) {
					if(gameModele.addTourelle(x, y)) {
						return;
					}else {
					 System.out.println("il y a déjà une tourelle içi");
					}
				}else {
					System.out.println("Cette endroit n'est pas un endroit ou l'on peux placer une tourelle.");
				}
			}else {
				System.out.println("Les coordoné que vous avez donné ne sont pas valide.");
			}
		}else {
			System.out.println("Ce n'est pas un numéro valide.");
		}
	}
	}
	
	public void voirTourelle() {
		int x=0;
		int y=0;
		boolean stop=false;
		System.out.println("Dans qu'elle colone est la tourelle que vous voulez voire ?");
		x=sc.nextInt();
		System.out.println("Dans qu'elle est la tourelle que vous voulez voire ?");
		y=sc.nextInt();
		if(gameModele.getTileManager().getTourelle(x, y)!=null) {
		gameModele.getTileManager().getTourelle(x, y).DescriptionEntity();
		
		while (!stop){
		System.out.println("Que voulez vous faire avec cette Tourelle ?");
		System.out.println("0)retourner aux choix.");
		System.out.println("1)Supprimer la Tourelle.");
		if(gameModele.getTileManager().getTourelle(x, y).peuxEtreAméliorer()) {
		System.out.println("2)Améliorer la tourelle pour "+gameModele.getTileManager().getTourelle(x, y).getCoutLevelUp()+" "+or);
		}
		int res=getNextInt();
		switch(res) {
		case 0:stop=true;
		       break;
		case 1:gameModele.deleteTourelle(gameModele.getTileManager().getTourelle(x, y));
		System.out.println("La tourelle à été suprimer.");
		       stop=true;
		       break;
		case 2:if(gameModele.getTileManager().getTourelle(x, y).peuxEtreAméliorer()) {
			if(gameModele.ameliorerTourelle(gameModele.getTileManager().getTourelle(x, y))) {
			System.out.println("La tourelle à été améliorer.");
			}else {
				System.out.println("Vous n'avez pas l'argent pour améliorer cette tourelle");
			}
		}else {
			System.out.println("Vous ne pouvez plus améliorer cette tourelle.");
		}
		break;
		
		default:System.out.println("Vous avez fait une action non disponible");break;
		}
		}
		}else {
			System.out.println("Il n'y a pas de tourelle içi");
		}
	}

	@Override
	public void actualiseRessouces() {
		int[] ressources =gameModele.getRessources();
		System.out.println("Vous avez "+ressources[0]+" "+carotte+", "+ressources[1]+" "+tomate+" , "+ressources[2]+" "+salade+" et "+ressources[3]+" "+or);
		
	}

	@Override
	public void actualiseVie() {
		System.out.println(gameModele.pvRestant());
		
	}

	@Override
	public void afficheKastor() {
		System.out.println("Un Castor nommée Kastor s'approche de vous l'air très séduisant et vous propose de choisir entre différentes option.");
		int[] ressourcesAPlacer=gameModele.generateRessourceKastor();
		while (true){
		System.out.println("1)"+ressourcesAPlacer[0]+" "+carotte);
		System.out.println("2)"+ressourcesAPlacer[1]+" "+tomate);
		System.out.println("3)"+ressourcesAPlacer[2]+" "+salade);
		if(gameModele.getVague()%5==0) {
		System.out.println("4)Augmenter vos Pv ");
		}else {
		System.out.println("4) Debloquer "+gameModele.getNomTourelle()[ressourcesAPlacer[3]]);
		}
		
		int action=getNextInt();
		
		switch(action) {
		case 1:
			gameModele.addRessourceCompteur(ressourcesAPlacer[0], 0);
			return;
		case 2:
			gameModele.addRessourceCompteur(ressourcesAPlacer[1], 1);
			return;
		case 3:
			gameModele.addRessourceCompteur(ressourcesAPlacer[2], 2);
			return;
		case 4:
			if(gameModele.getVague()%5==0) {
			gameModele.updatePv();
			}else {
			gameModele.debloque(ressourcesAPlacer[3]);
			}
			return;
		default:
			System.out.println("Vous avez fait une mauvaise option recommencer");
		}}
		
	}
	/*la fonction suivante permet de ne pas un probléme lorsqu'on met un charactére 
	autre qu'un chiffre quand celà est demander ce qui ferme le programme*/
	public int getNextInt() {
		try{
			return sc.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("Il faux mettre un chiffre");
			// Réinitialiser le scanner pour éviter une boucle infinie
            sc.nextLine(); // Lire la nouvelle ligne pour consommer l'entrée incorrecte
			return -1;
		}
	}

	@Override
	public void gameOver() {
		System.out.println("Dommage vous avez perdu");
		recommencerJeuOuQuitter();
		
	}

	@Override
	public void win() {
		System.out.println("Félicitation vous avez gagné");
		recommencerJeuOuQuitter();
		
	}
	
	public void recommencerJeuOuQuitter(){
		System.out.println("1) Voulez vous recommencer une partie ?");
		System.out.println("2) Voulez vous quitter le jeu ?");
		int action=getNextInt();
		switch(action) {
		case 1:newGame();
		      break;
			
		case 2:System.exit(0);
		
		default:System.out.println("Vous avez fait une mauvaise option recommencer");
		        recommencerJeuOuQuitter();
		}
	}

	

}
