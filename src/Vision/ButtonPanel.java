package Vision;

import javax.swing.*;

import Entities.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.LinkedList;

public class ButtonPanel extends JPanel{

	private final int TileSize; //64x64 pixel
	private final int nombreColone;
	private final GameModele gameModele;
	private JLabel vie;
	//permet de conserver les boutons
	JButton[] tabButton;
	public ButtonPanel(int TileSize,int nombreColone,GameModele gm) {
		this.setBackground(new Color(204, 102, 0));
		this.tabButton=new JButton[nombreColone];
		this.TileSize=TileSize;
		this.nombreColone=nombreColone;
		this.gameModele=gm;
		this.setPreferredSize(new Dimension(nombreColone*TileSize,TileSize));
		//on met en FlowLAyout pour que les boutons soit les uns à coté des autres
		setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
            // Charger une image
		ImageIcon icone = new ImageIcon("res/Bouton/cadre.png");
            ImageIcon iconeLapin = new ImageIcon("res/Bouton/cadreLapin.png");
            ImageIcon iconeBuche = new ImageIcon("res/Bouton/cadreBuche.png");
            ImageIcon iconeTaupe = new ImageIcon("res/Bouton/cadreTaupe.png");
            ImageIcon iconeAbeille = new ImageIcon("res/Bouton/cadreAbeille.png");
            ImageIcon iconeEscargot = new ImageIcon("res/Bouton/cadreEscargot.png");
            ImageIcon iconeEcureil = new ImageIcon("res/Bouton/cadreEcureil.png");
            ImageIcon iconeGrenouille = new ImageIcon("res/Bouton/cadreGrenouille.png");
            ImageIcon iconeChat = new ImageIcon("res/Bouton/cadreChat.png");
            ImageIcon iconeSanglier = new ImageIcon("res/Bouton/cadreSanglier.png");
            ImageIcon iconeChien = new ImageIcon("res/Bouton/cadreChien.png");
            
       

            
        //bouton pour le Lapin Archer
            // Créer un bouton avec l'icône
            tabButton[0] = new JButton(iconeLapin);
            tabButton[0].setPreferredSize(new Dimension(TileSize, TileSize));
            
            // Ajouter un écouteur d'événements au bouton
            tabButton[0].addActionListener((event)-> {
                    // Code à exécuter lorsque le bouton est cliqué
            	
                    gm.setNextTourelle(new LapinArcher(0,0));
                    gm.setAddTourelle(true);
                }
            );

            // Ajouter le bouton au panel
            this.add(tabButton[0]);
            
            
          //bouton pour la bûche
            // Créer un bouton avec l'icône
            tabButton[1] = new JButton(iconeBuche);
            tabButton[1].setPreferredSize(new Dimension(TileSize, TileSize));
            
            // Ajouter un écouteur d'événements au bouton
            tabButton[1].addActionListener((event)-> {
                    // Code à exécuter lorsque le bouton est cliqué
            	
                    gm.setNextTourelle(new Buche(0,0));
                    gm.setAddTourelle(true);
                }
            );

            // Ajouter le bouton au panel
            this.add(tabButton[1]);
            
            
            
            
            // Créer un bouton avec l'icône
            tabButton[2] = new JButton(iconeChat);
            tabButton[2].setPreferredSize(new Dimension(TileSize, TileSize));
            
            // Ajouter un écouteur d'événements au bouton
            tabButton[2].addActionListener((event)-> {
                    // Code à exécuter lorsque le bouton est cliqué
            	
                    gm.setNextTourelle(new Chat(0,0));
                    gm.setAddTourelle(true);
                }
            );

            // Ajouter le bouton au panel
            this.add(tabButton[2]);
            
            
            // Créer un bouton avec l'icône
            tabButton[3] = new JButton(iconeChien);
            tabButton[3].setPreferredSize(new Dimension(TileSize, TileSize));
            
            // Ajouter un écouteur d'événements au bouton
            tabButton[3].addActionListener((event)-> {
                    // Code à exécuter lorsque le bouton est cliqué
            	
                    gm.setNextTourelle(new Chien(0,0));
                    gm.setAddTourelle(true);
                }
            );

            // Ajouter le bouton au panel
            this.add(tabButton[3]);
            
            
            
            
            
            // Créer un bouton avec l'icône
            tabButton[4] = new JButton(iconeTaupe);
            tabButton[4].setPreferredSize(new Dimension(TileSize, TileSize));
            
            // Ajouter un écouteur d'événements au bouton
            tabButton[4].addActionListener((event)-> {
                    // Code à exécuter lorsque le bouton est cliqué
            	
                    gm.setNextTourelle(new Taupe(0,0));
                    gm.setAddTourelle(true);
                }
            );

            // Ajouter le bouton au panel
            this.add(tabButton[4]);
            
            
            
            // Créer un bouton avec l'icône
            tabButton[5] = new JButton(iconeAbeille);
            tabButton[5].setPreferredSize(new Dimension(TileSize, TileSize));
            
            // Ajouter un écouteur d'événements au bouton
            tabButton[5].addActionListener((event)-> {
                    // Code à exécuter lorsque le bouton est cliqué
            	
                    gm.setNextTourelle(new Abeille(0,0));
                    gm.setAddTourelle(true);
                }
            );

            // Ajouter le bouton au panel
            this.add(tabButton[5]);
            
            
            
            
            // Créer un bouton avec l'icône
            tabButton[6] = new JButton(iconeEscargot);
            tabButton[6].setPreferredSize(new Dimension(TileSize, TileSize));
            
            // Ajouter un écouteur d'événements au bouton
            tabButton[6].addActionListener((event)-> {
                    // Code à exécuter lorsque le bouton est cliqué
            	
                    gm.setNextTourelle(new Escargot(0,0));
                    gm.setAddTourelle(true);
                }
            );

            // Ajouter le bouton au panel
            this.add(tabButton[6]);
            
            
            
            // Créer un bouton avec l'icône
            tabButton[7] = new JButton(iconeGrenouille);
            tabButton[7].setPreferredSize(new Dimension(TileSize, TileSize));
            
            // Ajouter un écouteur d'événements au bouton
            tabButton[7].addActionListener((event)-> {
                    // Code à exécuter lorsque le bouton est cliqué
            	
                    gm.setNextTourelle(new Grenouille(0,0));
                    gm.setAddTourelle(true);
                }
            );

            // Ajouter le bouton au panel
            this.add(tabButton[7]);
            
            
            // Créer un bouton avec l'icône
            tabButton[8] = new JButton(iconeEcureil);
            tabButton[8].setPreferredSize(new Dimension(TileSize, TileSize));
            
            // Ajouter un écouteur d'événements au bouton
            tabButton[8].addActionListener((event)-> {
                    // Code à exécuter lorsque le bouton est cliqué
            	
                    gm.setNextTourelle(new Ecureuil(0,0));
                    gm.setAddTourelle(true);
                }
            );

            // Ajouter le bouton au panel
            this.add(tabButton[8]);
        
         // Créer un bouton avec l'icône
            tabButton[9] = new JButton(iconeSanglier);
            tabButton[9].setPreferredSize(new Dimension(TileSize, TileSize));
            
            // Ajouter un écouteur d'événements au bouton
            tabButton[9].addActionListener((event)-> {
                    // Code à exécuter lorsque le bouton est cliqué
            	
                    gm.setNextTourelle(new Sanglier(0,0));
                    gm.setAddTourelle(true);
                }
            );

            // Ajouter le bouton au panel
            this.add(tabButton[9]);
            
            for(int i=3;i<tabButton.length;i++) {
            	tabButton[i].setEnabled(false);
            }
	

            vie=new JLabel(gameModele.pvRestant()+" Vague Numéro "+gameModele.getVague());
            this.add(vie);
	// en dehors des 3 premier tourelle les autres ne sont pas plaçable dés le début.
	/*for(int i=3;i<tabButton.length;i++) {
		tabButton[i].setEnabled(false);
	
}*/
	}
	
	public void updatePanel() {
		vie.setText(gameModele.pvRestant()+" Vague Numéro "+gameModele.getVague());
		boolean[] tourelleDebloquer=gameModele.getEstDebloquer();
		for(int i=0;i<10;i++) {
			if(tourelleDebloquer[i]) {
				tabButton[i].setEnabled(true);
			}
		}
	}
}
