package Vision;

import java.awt.*;
import java.util.Scanner;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.*;

public class View extends JFrame{
	//Paramétre écran
		final int OriginalTilesSize=16;
		final int scale=4;
		
		private JPanel panneauJeu;
		private JPanel panneauAfficher;
		private PanneauChoixJeu panneauChoixNiveau;
		private PanneauMenu panneauMenu;
		private GamePanel gamePanel;
		private CardLayout cardLayout;
		public final int TileSize=OriginalTilesSize*scale; //64x64 pixel
		public final int nombreColone=10;
		public final int nombreLigne=10;
		private int difficulté=2;
		private boolean estInfini;
		private int numTile=0;

	public View() {
		
		  this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //se ferme bien quand on appuie sur la croix de l'application.
          this.setResizable(false); //ne va pas être agrandi ou retrécit.
          this.setTitle("ProjetPoo");//titre
          this.setSize(new Dimension(TileSize*(nombreColone+5),TileSize*nombreLigne+(TileSize/2)));
          
          
          cardLayout = new CardLayout();
          panneauAfficher = new JPanel(cardLayout);
          panneauJeu=new JPanel(new BorderLayout());
          
          //Configuration du panneau de Menu
          
          panneauMenu=new PanneauMenu(this);
         
          
          
          //Configuration du panneau de choix de Niveau
          
          
          panneauChoixNiveau=new PanneauChoixJeu(this);
          
          JLabel choixMode=new JLabel("A qu'elle mode voulez vous jouez ?");
          
          panneauChoixNiveau.add(choixMode);
          
          
          panneauAfficher.add(panneauJeu,"JEU");
          panneauAfficher.add(panneauMenu,"MENU");
          panneauAfficher.add(panneauChoixNiveau,"CHOIX");
          
          
          this.add(panneauAfficher);
          cardLayout.show(panneauAfficher, "MENU");
          //cardLayout.show(panneauAfficher, "JEU");
          
          
          
          this.setLocationRelativeTo(null);//fenetre au centre de l'écran
          this.setVisible(true);
       
          panneauMenu.StartGameThread();
      
	}
	
	
	public void afficherChoixMenu() {
		cardLayout.show(panneauAfficher, "CHOIX");
		panneauChoixNiveau.StartGameThread();
	}
	public void afficherJeu() {
		panneauJeu=new JPanel(new BorderLayout());
		panneauAfficher.add(panneauJeu,"JEU");
		cardLayout.show(panneauAfficher,"JEU" );
		gamePanel=new GamePanel(TileSize,nombreColone,nombreLigne,estInfini,difficulté,this,numTile);
        GameModele gameModele=gamePanel.getGameModele();
        PanneauAffichage panneauAffichage=new PanneauAffichage(gameModele,TileSize,nombreColone,nombreLigne);
        ButtonPanel boutonPanel=new ButtonPanel(TileSize,nombreColone,gameModele);
        PanneauRessources panneauRessources =new PanneauRessources(TileSize,nombreColone,this,gameModele);
        gamePanel.setPanneauRessources(panneauRessources);
        gamePanel.setBP(boutonPanel);
        gamePanel.SetPanneauAffichage(panneauAffichage);
        
        
        
        
        
        panneauJeu.add(panneauAffichage,BorderLayout.EAST);
        panneauJeu.add(boutonPanel,BorderLayout.SOUTH);
        panneauJeu.add(gamePanel,BorderLayout.CENTER);
        panneauJeu.add(panneauRessources,BorderLayout.NORTH);
		gamePanel.StartGameThread();
	}
	
	
	
	public void afficherFenetreParametre() {
		gamePanel.setPause(true);
		JDialog dialog = new JDialog(this, "Paramétre", true);
        dialog.setUndecorated(true);//permet d'enlever ce qu'il y a autour dpnc la croix pour fermer aussi
        JPanel parametrePanel = new JPanel();
        JLabel text=new JLabel("<html>Que voulez vous faire ?<br><br><br></html>");
        JButton closeButton = new JButton("Revenir au Jeu");

        closeButton.addActionListener(e -> {
            gamePanel.setPause(false);
            dialog.dispose();
        });
        
        JButton revenirMenu= new JButton("Revenir au Menu");
        
        revenirMenu.addActionListener(e -> {
        	gamePanel.stopThread();
        	cardLayout.show(panneauAfficher, "MENU");
            dialog.dispose();
        });
        parametrePanel.add(text);
        parametrePanel.add(closeButton);
        parametrePanel.add(revenirMenu);
         
        dialog.getContentPane().add(parametrePanel);
        dialog.setSize(200, 150);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
	}
	
	public void afficherFenetreFinJeu(boolean b) {
		gamePanel.setPause(true);
		JDialog dialog = new JDialog(this, "FinDeJeu", true);
        dialog.setUndecorated(true);//permet d'enlever ce qu'il y a autour dpnc la croix pour fermer aussi
        JPanel parametrePanel = new JPanel();
        
        
        JLabel text=new JLabel("<html>Félicitation!Vous avez gagné<br><br><br></html>");
        if(b==false) {
        	text=new JLabel("<html>Dommage!Vous avez perdu.<br><br><br></html>");
        }
        
     
        
        JButton revenirMenu= new JButton("Revenir au Menu");
        
        revenirMenu.addActionListener(e -> {
        	gamePanel.stopThread();
        	cardLayout.show(panneauAfficher, "MENU");
            dialog.dispose();
        });
        
        parametrePanel.add(text);
        parametrePanel.add(revenirMenu);
         
        dialog.getContentPane().add(parametrePanel);
        dialog.setSize(200, 150);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
	}
	
	public void afficheKastor() {
		gamePanel.setPause(true);
		FondKastor fondKastor=new FondKastor();
		fondKastor.StartGameThread();
		JDialog dialog = new JDialog(this, "Paramétre", true);
		dialog.setUndecorated(true);//permet d'enlever ce qu'il y a autour dpnc la croix pour fermer aussi
        JPanel kastorPanel = new JPanel(new BorderLayout());
        kastorPanel.setPreferredSize(new Dimension(TileSize*8, TileSize*5));
        choixKastorPanel choixPanel=new choixKastorPanel(TileSize,gamePanel,dialog);
        choixPanel.setPreferredSize(new Dimension(TileSize*8,TileSize));
		kastorPanel.add(choixPanel,BorderLayout.SOUTH);
		kastorPanel.add(fondKastor,BorderLayout.CENTER);
         
        dialog.getContentPane().add(kastorPanel);
        dialog.setSize(TileSize*8, TileSize*6);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
	}
	
	
	
	
	
	
	public void setEstInfini(boolean b) {
		estInfini=b;
	}
	public void setDifficulté(int i) {
		difficulté=i;
	}
	
	public void setNumTile(int i) {
		numTile=i;
	}
	
	}
