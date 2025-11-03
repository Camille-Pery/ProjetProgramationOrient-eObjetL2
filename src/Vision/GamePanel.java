package Vision;


import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;
import java.util.LinkedList;

import Entities.*;
import List.*;
import tile.TileManager;

public class GamePanel extends JPanel implements Runnable,VisionJeu{

	public final int TileSize; //64x64 pixel
	public final int nombreColone;
	public final int nombreLigne;
	final int longueur;
	final int largeur;
	final int FPS=30;
	private ButtonPanel bp;
	private Thread gameThread;
	private PanneauAffichage panneauAffichage;
	private PanneauRessources panneauRessources;
	private GameModele gameModele;
	private boolean pause=false;
	private View vue;
	
	public GamePanel(int TileSize,int nombreColone,int nombreLigne,boolean estInfini,int Difficulté,View vue,int numTile) {
		
		this.gameModele=new GameModele(TileSize,nombreColone,nombreLigne,estInfini,Difficulté,this,numTile);
	    this.vue=vue;
	    Bullet.initialiseTileSize(TileSize); //permet d'initialiser TileSize dans Bullet
		Entity.setTileSize(TileSize);//permet d'initialiser TileSize dans Entities
		this.TileSize=TileSize;
		this.nombreColone=nombreColone;
		this.nombreLigne=nombreLigne-1;//on enleve une ligne pour les boutons
		 longueur=TileSize*this.nombreColone;
		 largeur=TileSize*this.nombreLigne;
		this.setPreferredSize(new Dimension(longueur,largeur));
		this.setBackground(new Color(238,195,154));
		this.setDoubleBuffered(true);
		this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Actions à effectuer lors d'un clic de souris
                actionOnClique(e.getX()/TileSize,e.getY()/TileSize);
            }
        });
		
	}

	
	public void StartGameThread() {
		gameThread=new Thread(this);
		gameThread.start();
	}
	
	@Override
	public void run() {
		double drawInterval=1000000000/FPS; //le temps entre 2 dessins ou update à la fois 
		
		double NextUpdate=drawInterval+System.nanoTime();//le moment ou run serat finit et on enlanceras un autre.
		
	while (gameThread!=null) { //tant que gameThread existe
		
		//On implémente la pause qui quand elle serat activer ne vas pas actualiser les donner
		if(!pause) {
		//UPDATE :position ennemies + perso
		update();
		
		//DRAW : dessine les ennemies,perso et decors à l'endroit ou ils doivent êtres
		
		repaint();//appelle paintComponent
		}
		
		try {
			double attente=NextUpdate -System.nanoTime();//le temps restant à attendre.
			attente=attente/1000000; //pour sleep il faut diviser attente par 1000000
			if(attente<0) {
				attente=0; //si le temps est dépsser on le met à 0
				System.out.println("Probléme FPS"); //petit message d'erreur si il y a trop de calcul à faire en peu de temps;
				NextUpdate=drawInterval+System.nanoTime();//Pour après le kastor car sinon le jeu fesait trop d'update après sa disparition
			}
			Thread.sleep((long) attente);
			NextUpdate+=drawInterval; // on remet un nouveau moment pour finir
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	

		
	}
	
	public void update() {
	gameModele.update();
		
	}
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		Graphics2D g2=(Graphics2D)g;
		//d'abord on affiche les décors deriére
		gameModele.getTileManager().draw(g2);
		//ensuite les tourelles car on veux que les bullets passent au dessus
		//mais aussi les ennemies passent au dessus de la taupe
		afficheTourelle(g2);
		//ensuite les bullet car il passent au dessus des tourelles mais pas des ennemies
		afficheBullet(g2);
		//enfin les ennemies car rien ne passe devant eux;
		afficheEnnemie(g2);
		panneauAffichage.paintComponent(g2);
	
		
	}
	
		
	
	
	public void afficheBullet(Graphics2D g2) {
		ListBullet b=gameModele.getListBullet();
		while(b.getSuivant()!=null) {
			b=b.getSuivant();
			g2.drawImage(b.getBullet().image,b.getBullet().x,b.getBullet().y*TileSize,TileSize,TileSize,null);
		}
	}
	
	public void afficheTourelle(Graphics2D g2) {
		for(Tourelle t : gameModele.getlistTourelleSurTerrain()) {
			g2.drawImage(t.getImage(),t.getX()*TileSize,t.getY()*TileSize,TileSize*t.getLargeur(),TileSize,null);
		}
		
	}
	
	public void afficheEnnemie(Graphics2D g2) {
		ListEnnemies[] listEnnemies=gameModele.getListEnnemies();
		for(int i=0;i<gameModele.getListEnnemies().length;i++) {
		ListEnnemies e=listEnnemies[i];
		while(e.getSuivant()!=null) {
			e=e.getSuivant();
				g2.drawImage(e.getEnnemie().getImage(), e.getEnnemie().getX(), e.getEnnemie().getY(), TileSize, TileSize, null);
			}
		}
	}
	
	
	public void actionOnClique(int x,int y) {
		if(gameModele.getTileManager().estDans(x, y)) {
			gameModele.addTourelle(x,y);
		}
	}
	
	public void actualiseRessouces() {
		panneauRessources.actualiseRessouces();
	}
	
	public void stopThread() {
		gameThread=null;
	}
	
	
	//Getter et setter
	public void setPanneauRessources(PanneauRessources pr) {
		this.panneauRessources=pr;
		panneauRessources.actualiseRessouces();
	}
	public void SetPanneauAffichage(PanneauAffichage pa) {
		this.panneauAffichage=pa;
	}
	public void setBP(ButtonPanel bp) {
		this.bp=bp;
	}
	public GameModele getGameModele() {
		return gameModele;
	}
	public void setPause(boolean b) {
		this.pause=b;
	}


	@Override
	public void actualiseVie() {
		bp.updatePanel();
	}


	@Override
	public void afficheKastor() {
		vue.afficheKastor();
		
	}


	@Override
	public void gameOver() {
		vue.afficherFenetreFinJeu(false);
		
	}


	@Override
	public void win() {
		vue.afficherFenetreFinJeu(true);
		
	}




	
		
		
		
	
	
	
	
	
	

}
