package Vision;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class PanneauRessources extends JPanel{
	private View vue;
	private GameModele gameModele;
	private JLabel ressource1=new JLabel("0");
	private JLabel ressource2=new JLabel("0");
	private JLabel ressource3=new JLabel("0");
	private JLabel ressource4=new JLabel("0");
	private ImageIcon iconeCarotte = new ImageIcon("res/iconeRessources/Carotte.png");
	private ImageIcon iconeTomate = new ImageIcon("res/iconeRessources/Tomate.png");
	private ImageIcon iconeSalade = new ImageIcon("res/iconeRessources/Salade.png");
	private ImageIcon iconeGold = new ImageIcon("res/iconeRessources/Gold.png");
	public PanneauRessources(int TileSize,int nombreColone,View vue,GameModele gm) {
	this.setBackground(new Color(204, 102, 0));
	this.vue=vue;
	this.gameModele=gm;
	this.setPreferredSize(new Dimension((nombreColone+4)*TileSize,TileSize/2));
	this.setLayout(new GridLayout(1,9));
	this.add(new JLabel(iconeCarotte));
	this.add(ressource1);
	this.add(new JLabel(iconeTomate));
	this.add(ressource2);
	this.add(new JLabel(iconeSalade));
	this.add(ressource3);
	this.add(new JLabel(iconeGold));
	this.add(ressource4);
	
	JButton paramétre = new JButton("Paramétre");
	paramétre.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            vue.afficherFenetreParametre();
        }
    });
    
   
   this.add(paramétre);
	
	}
	
	public void actualiseRessouces() {
		int[] ressources=gameModele.getRessources();
		ressource1.setText(Integer.toString(ressources[0]));
		ressource2.setText(Integer.toString(ressources[1]));
		ressource3.setText(Integer.toString(ressources[2]));
		ressource4.setText(Integer.toString(ressources[3]));
	}
	
}
