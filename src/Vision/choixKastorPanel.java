package Vision;

import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;

public class choixKastorPanel extends JPanel{
	private GamePanel gamePanel;
public choixKastorPanel(int TileSize ,GamePanel gamePanel,JDialog JDialog) {
	int[] ressourcesAPlacer=gamePanel.getGameModele().generateRessourceKastor();
	this.gamePanel=gamePanel;
	this.setLayout(new GridLayout(1,4));
	this.setPreferredSize(new Dimension(TileSize*8,TileSize));

	//génération de l'interieur des boutons
	String textB1=ressourcesAPlacer[0]+" carottes";
	String textB2=ressourcesAPlacer[1]+" tomates";
	String textB3=ressourcesAPlacer[2]+" salades";
	String textB4="";
	if(gamePanel.getGameModele().getVague()%5==0) {
	textB4="Ameliorer Pv";
	}else if(gamePanel.getGameModele().toutDebloquer()){
		textB4=gamePanel.getGameModele().getVague()*100+"d'or";	
	}else {
	textB4="<html>Debloquer<br>"+gamePanel.getGameModele().getNomTourelle()[ressourcesAPlacer[3]]+"</html>";
	}
	JButton bouton1=new JButton(textB1);
	JButton bouton2=new JButton(textB2);
	JButton bouton3=new JButton(textB3);
	JButton bouton4=new JButton(textB4);
    bouton1.addActionListener(e -> {
    	gamePanel.getGameModele().addRessourceCompteur(ressourcesAPlacer[0], 0);
    	JDialog.dispose();
    	gamePanel.setPause(false);
    });
    bouton2.addActionListener(e -> {
    	gamePanel.getGameModele().addRessourceCompteur(ressourcesAPlacer[1], 1);
    	JDialog.dispose();
    	gamePanel.setPause(false);
    });
    bouton3.addActionListener(e -> {
    	gamePanel.getGameModele().addRessourceCompteur(ressourcesAPlacer[2], 2);
    	JDialog.dispose();
    	gamePanel.setPause(false);
    });
    
    if(gamePanel.getGameModele().getVague()%5==0) {
    	 bouton4.addActionListener(e -> {
    		    gamePanel.getGameModele().updatePv();
    	    	JDialog.dispose();
    	    	gamePanel.setPause(false);
    	    });
    }else {
    bouton4.addActionListener(e -> {
    	gamePanel.getGameModele().debloque(ressourcesAPlacer[3]);
    	gamePanel.actualiseVie();
    	JDialog.dispose();
    	gamePanel.setPause(false);
    });
    }
	this.add(bouton1);
	this.add(bouton2);
	this.add(bouton3);
	this.add(bouton4);

}
	
	
}
