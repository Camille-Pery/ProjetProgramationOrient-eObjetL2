package Vision;


import java.io.EOFException;
import java.util.LinkedList;


import Entities.*;
import List.*;
import tile.TileManager;

import java.util.Random;

public class GameModele {
	private int pvJoueur;
	private final int TileSize; //64x64 pixel
	private final int nombreColone;
	private final int nombreLigne;
	final int longueur;
	final int largeur;
	private LinkedList<Tourelle> listTourelleSurTerrain =new LinkedList<Tourelle>(); //on va stocké les tourelle sur le terrain dedans.
	private ListBullet listBullets=new ListBullet(); //on va stocké les tire dedans
	private ListEnnemies[] listEnnemies;
	private Tourelle nextTourelle;
	private TileManager tm;
	private int[] Ressources={15,15,15,0};
	private boolean addTourelle=false;//un boolean qui nous permmettras de savoir si la tourelleStocké dans nextTourelle peux être placé ou non
	private ListEnnemiesAArriver listEnnemiesAArriver;
	private VisionJeu visionJeu;
	private Boolean estInfini;
	private int vague=1;
	private int nombreligneVideBas;
	private int difficulté=1;
	private int boostStat=1;
	private Random rd=new Random();
	private int MaxPvJoueur;
	private boolean[] estDebloquer=new boolean[10];
	private String[] nomTourelle= {"Lapin Archer","buche","chat","chien","taupe","abeille","escargot","grenouille","ecureil","sanglier"};
	private LinkedList<Integer> resteTourelle=new LinkedList<Integer>();
	private int boostDegats;

	public GameModele(int TileSize,int nombreColone,int nombreLigne,Boolean estInfini,int difficulte,VisionJeu visionJeu,int numTile) {
		resteTourelle=new LinkedList<Integer>();
	//on initialise les attributs selon la difficulté	
switch(difficulte) {
case 1:
	listEnnemies=new ListEnnemies[3];
	nombreligneVideBas=3;
	break;
	
case 2:
	listEnnemies=new ListEnnemies[5];
	nombreligneVideBas=2;
	break;
case 3:
	listEnnemies=new ListEnnemies[7];
	nombreligneVideBas=1;
	break;
		}
this.estInfini=estInfini;
if(estInfini) {
	listEnnemiesAArriver=ListEnnemiesAArriver.generation(vague,listEnnemies.length,nombreligneVideBas);
}else {
	listEnnemiesAArriver=ListEnnemiesAArriver.getListeVague(vague);
}
this.difficulté=difficulte;
		
		//les trois premiéres tourelles sont débloquées
		for(int i=0;i<3;i++) {
			estDebloquer[i]=true;
		}
		//les autres tourelles ne sont pas débloquées
		for(int i=3;i<10;i++) {
			resteTourelle.add(i);
		}
		pvJoueur=1000;
		MaxPvJoueur=pvJoueur;
		this.visionJeu=visionJeu;
		Entity.setTileSize(TileSize);
		this.TileSize=TileSize;
		this.nombreColone=nombreColone;
		this.nombreLigne=nombreLigne-1;//on enleve une ligne pour les boutons
		 longueur=TileSize*this.nombreColone;
		 largeur=TileSize*this.nombreLigne;
		 this.tm=new TileManager(this,difficulte,numTile);
		
		
		for(int i=0;i<listEnnemies.length;i++) {
			listEnnemies[i]=new ListEnnemies();
		}
		
	}

	public void deleteTourelle(Tourelle t) {
		listTourelleSurTerrain.remove(t);
		tm.removeTourelle(t.getX(),t.getY());
		System.out.println(t.getX()+" "+t.getY());
	}
	
	public boolean ameliorerTourelle(Tourelle t) {
		int oldRessource4=Ressources[3];
		Ressources[3]=t.améliorer(Ressources[3]);
		visionJeu.actualiseRessouces();
		return !(oldRessource4==Ressources[3]);
	}
	

	public void update() {
		
		if(pvJoueur<=0) {
			visionJeu.gameOver();;
		}else {

		if(finVague()) {
			vague++;
		    visionJeu.actualiseVie();
			augmenteDifficulté();
			this.listBullets=new ListBullet();
			if(estInfini) {
				listEnnemiesAArriver=ListEnnemiesAArriver.generation(vague,listEnnemies.length,nombreligneVideBas);
			}else {
				if(vague>10) {//si on arrive à 20 vague en mode normal on fini le jeu.
					visionJeu.win();
				}
				listEnnemiesAArriver=ListEnnemiesAArriver.getListeVague(vague);	
			}
			visionJeu.afficheKastor();
		
		}else {

		actionTourelle();
		deplaceBullet();
		deplaceEnnemies();
		touche();
		addEnnemie();
		

	}

		/*if(wavesClear && aucunEnnemis) {
			periode = false;
		}
		if(timeSpendOnDay > 10000) {
			periode = true;
		}
		if(periode) {
			
		}*/
	}}

	//à optimiser
	public boolean addTourelle(int x,int y) {
		if(nextTourelle!=null && addTourelle) {
		if(nextTourellePeuxEtreAcheter()) {
		if(tm.addTourelle(x, y, nextTourelle)) {
			nextTourelle.setXY(x,y);
			listTourelleSurTerrain.add(nextTourelle);
			addTourelle=false;
			return true;
		}
		}}nextTourelle=tm.getTourelle(x, y);
		/*Mainetant la tourelle qui est affiché à droite est désormais posé sur le terrain s'il n'y avait pas de Tourelle 
		  ,sinon la tourelle afficher à droite est celle qui été déjà sur le terrain. Dans les 2 cas on ne veux pas pouvoir 
		  replacer sur le terrain exactement la même tourelle*/
		addTourelle=false;
		return false;
	}
	
	public void actionTourelle() {
		boolean continu=true;
		try {
		for(Tourelle t:listTourelleSurTerrain) {
			if(t instanceof Tireur) {
				Tireur tireur=(Tireur)t;
				if(tireur.ennemieAPorte(listEnnemies[tireur.getY()-nombreligneVideBas])) {
					
				
				if(tireur.peuxTirer()) {
					listBullets.add(tireur.tire(boostDegats));
				}
				
			}}else if(t instanceof CorpsACorps){
				continu=true;
				CorpsACorps corpsACorps=(CorpsACorps)t;
				
					ListEnnemies e=corpsACorps.taper(listEnnemies[corpsACorps.getY()-nombreligneVideBas]);
					if(e!=null) {
						if(corpsACorps.peuxTirer() ) {
							while(e!=null && continu) {
							if(e.getEnnemie().degatSubi(corpsACorps.getPuissanceAttaque()+boostDegats)) {
								EnnemieMort(e,false);//toute les degats des tourelle corpACorp sont physique
							}
							if(e.getSuivant()!=null) {
							if((e.getSuivant().getEnnemie().getX()-corpsACorps.getX()*TileSize)/48< corpsACorps.getPorté() && (e.getSuivant().getEnnemie().getX()-corpsACorps.getX()*TileSize)>0) {
								e=e.getSuivant();
							}else {
								continu=false;
							}
							}else{
								continu=false;}
							}
						}
					}
					
				
			}else if(t instanceof Abeille) {
			if(t.peuxTirer()) {
				tm.healZone(t.getX(),t.getY(), t.getPuissanceAttaque());
			}
			}else if(t instanceof Sanglier) {
				boostDegats=t.getPuissanceAttaque();
			}
			}
		}catch(Exception e){
			/*cette parti est du à une erreur rare mais existante de quand on ajouter une tourelle 
			 * alors que cette liste été regarder qui fesait complement planté jeu.
			 * Mainetant cette erreur devrait juste fermer la fonction*/
		}
	}
	
	public void deplaceBullet() {
		ListBullet b=listBullets;
		while(b.getSuivant()!=null) {
			b=b.getSuivant();
			b.getBullet().deplacement();
		}
	}
	
	public void deplaceEnnemies() {
		for(int i=0;i<listEnnemies.length;i++) {
		ListEnnemies e=listEnnemies[i];
		while(e.getSuivant()!=null) {
			int oldPvJoueur=pvJoueur;
			e=e.getSuivant();
				int cordCaseX=e.getEnnemie().getX()-e.getEnnemie().getX()%TileSize;
				cordCaseX=(cordCaseX/TileSize);
				int cordCaseY=e.getEnnemie().getY()/TileSize;
				if(tm.tourelleTouchable(cordCaseX,cordCaseY)) {
					Tourelle t=tm.getTourelle(cordCaseX, cordCaseY);
					if(tm.degatsSubi(cordCaseX, cordCaseY, e.getEnnemie().getDamage())) {
						listTourelleSurTerrain.remove(t);
					}
				}else {
					if(e.getEnnemie().avance()) {
	                    pvJoueur-=e.getEnnemie().getDamage(); //on fait ne sorte que l'ennemie Attaque quand même le joueur donc il va utiliser nextAttaque
						if(pvJoueur!=oldPvJoueur) { //Ainsi si l'ennemie a attaqué le joueur il disparait
						EnnemieMort(e,false);
						visionJeu.actualiseVie();
						
					}}
				}
				
			}}
	}
	
	public void addEnnemie(Ennemie e,int y) {
		listEnnemies[y].add(e);
	}
	
	public void addEnnemie() {
		if(listEnnemiesAArriver.doitInvoquerEnnemie()) {
			if(listEnnemiesAArriver.getLigne()-nombreligneVideBas>=0 && listEnnemiesAArriver.getLigne()-nombreligneVideBas<listEnnemies.length) {
			addEnnemie(listEnnemiesAArriver.invoqueEnnemie(boostStat),listEnnemiesAArriver.getLigne()-nombreligneVideBas); 
			}
			listEnnemiesAArriver.augmenterNumeroProchainEnnemie();
			
		}
	}
	
	
	public void touche() {
		ListBullet b=listBullets;
		while(b.getSuivant()!=null) {
			b=b.getSuivant();
			boolean touche=false;
			if( b.getBullet().x>nombreLigne*TileSize) {
				touche=true;
				b.remove();
			}
		ListEnnemies e=listEnnemies[b.getBullet().y-nombreligneVideBas];
			while(e.getSuivant()!=null && !touche) {
				e=e.getSuivant();
			if(b.getBullet().colision(e.getEnnemie().getX())) {
				if(e.getEnnemie().degatSubi(b.getBullet().Damage,b.getBullet().estMagic)) {
					EnnemieMort(e,true);
					touche=true;
				}
				b.remove();
			}
		}}
		
	}
	
	public void EnnemieMort(ListEnnemies e,boolean tuerParTourelle) {
		if(tuerParTourelle) {
		Ressources[3]+=e.getEnnemie().getDrop();
		addRessource();
		visionJeu.actualiseRessouces();
		}
		e.remove();
	}
	
	
	public boolean nextTourellePeuxEtreAcheter() {
		int[] ressourceNecessaire=nextTourelle.getPrice();
		//on verifie que l'on a les ressources nécéssaire pour acheter une tourelle.
		if(ressourceNecessaire[0]<=Ressources[0] && ressourceNecessaire[1]<=Ressources[1] && ressourceNecessaire[2]<=Ressources[2]) {
			//si c'est le cas on supprime les ressources utilisées.
			if(addTourelle) {
			for(int i=0;i<3;i++) {
				Ressources[i]-=ressourceNecessaire[i];
			}
			//on actualise le panneau des ressources.
			visionJeu.actualiseRessouces();
			}
			
			return true;
		}return false;
	}
	
	/*on fait une fonction qui va se lancer à la mort d'un ennemie et qui va 
	nous donner un nombre entre 0 et 4 et si c'est 0 alors on va rajouter une pierre dans les ressources*/
	
	public void addRessource
	() {
		int i=rd.nextInt(5); //nous donne une nombre entre 0 et 4 compris pour simuler 20% de chance
		if(i==0) {
			int numéroRessourceGagné=rd.nextInt(3);
			Ressources[numéroRessourceGagné]++;
		}
	}
	
	public String pvRestant() {
		return pvJoueur+"/"+MaxPvJoueur+"Pv restant";
	}
	
	public void addRessourceCompteur(int nombreRessources,int numeroRessource) {
		Ressources[numeroRessource]+=nombreRessources;
		visionJeu.actualiseRessouces();
	}
	
	public int[] generateRessourceKastor() {
		Random rd=new Random();
		//au total on veux que le kastor propose un total de 11 ressources avec au moins une dans chaque
		int[] res=new int[4];
		res[0]=rd.nextInt(5)+1; // on en auras entre 1 et 5
		res[1]=rd.nextInt(5)+1;// on en auras entre 1 et 5
		if(res[1]>res[0]) {
			res[1]-=res[0];// on en auras entre 1 et 8 mais souvent moins de 5
		}
		res[2]=11-res[0]-res[1];
		if(!toutDebloquer()) {
		res[3]=resteTourelle.get(rd.nextInt(resteTourelle.size()));
		}else {
			res[3]=-1;
		}
		
		return res;
	}
	
	public void updatePv() {
		this.MaxPvJoueur=this.MaxPvJoueur*2;
		this.pvJoueur=this.MaxPvJoueur;
		visionJeu.actualiseVie();
	}
	
	public void debloque(int numéroDébloqué) {
		if(numéroDébloqué==-1) {
			addRessourceCompteur(vague*100,3);
		}else {
		estDebloquer[numéroDébloqué]=true;
		resteTourelle.remove((Object)numéroDébloqué); //on le met en objet comme ça sa va enleve l'objet avec le numéro poas le numéro d'index
		}
	}
	
	public boolean finVague() {
		if(listEnnemiesAArriver.estFini()) {
			for(int i=0;i<listEnnemies.length;i++)
			if(listEnnemies[i].getSuivant()!=null) {
				return false;
			}return true;
		}return false;
	}
	
	public void augmenteDifficulté() {
		boostStat+=((5+vague)/5)+difficulté-1;
	}
	
	//Getter et setter
	
	public void setNextTourelle(Tourelle t) {
		this.nextTourelle=t;
	}
	
	public Tourelle getNextTourelle() {
		return  nextTourelle;
	}
	
	public void setAddTourelle(boolean b) {
		this.addTourelle=b;
	}
	public int[] getRessources() {
		return Ressources;
	}
	public TileManager getTileManager() {
		return tm;
	}
	
	public ListBullet getListBullet() {
		return listBullets;
	}
	
	public ListEnnemies[] getListEnnemies() {
		return listEnnemies;
	}
	public boolean getAddTourelle() {
		return addTourelle;
	}
	public void setRessource4(int i) {
		Ressources[3]=i;
	}
	
	public VisionJeu getVsionJeu() {
		return this.visionJeu;
	}

	/*public void UpdateDay() { //la fonction doit passer du jour à la nuit si besoin.
		if(day) {}
		else{}
	}*/

	public int getNombreLigne() {
		return nombreLigne;
	}
	public int getNombreColone() {
		return nombreColone;
	}
	public int getTileSize() {
		return TileSize;
	}
	
	public int getVague() {
		return vague;
	}
	
	public String[] getNomTourelle() {
		return nomTourelle;
	}
	public boolean[] getEstDebloquer() {
		return estDebloquer;
	}
	
	public boolean toutDebloquer() {
		return resteTourelle.isEmpty();
	}
	public LinkedList<Tourelle> getlistTourelleSurTerrain(){
		return this.listTourelleSurTerrain;
	}
}


