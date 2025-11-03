package Vision;

import java.awt.*;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;

import javax.swing.*;

import Entities.Tourelle;


public class PanneauAffichage extends JPanel{
	private int TileSize;
	private JLabel imageNextTourelle;
	private JLabel nomTourelle;
	private JLabel descriptionTourelle;
	private JButton remove=new JButton("supprimer");
	private JButton ameliorer=new JButton("améliorer");

	
    private GameModele gameModele;
public PanneauAffichage(GameModele gm,int TileSize,int nombreColone,int nombreLigne) {
	 setLayout(new FlowLayout());
	this.TileSize=TileSize;
	this.gameModele=gm;
	int longueur=(int)(4.75*TileSize);
	int largeur =nombreLigne*TileSize;
	this.setPreferredSize(new Dimension(longueur,largeur));
	this.setBackground(new Color(244, 102, 27));
	this.setDoubleBuffered(true);
	imageNextTourelle = new JLabel();
	nomTourelle = new JLabel();
	descriptionTourelle = new JLabel();
	remove.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        	gameModele.deleteTourelle(gameModele.getNextTourelle());
        	gameModele.setNextTourelle(null);
        }
    });
	ameliorer.addActionListener(new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent e) {
			gameModele.ameliorerTourelle(gameModele.getNextTourelle());
		}
	});
	add(nomTourelle,BorderLayout.NORTH);
    add(imageNextTourelle,BorderLayout.CENTER);
    add(descriptionTourelle,BorderLayout.SOUTH);
    add(remove,BorderLayout.SOUTH);
    add(ameliorer,BorderLayout.SOUTH);
}

public void paintComponent(Graphics2D g2) {

	if(gameModele.getNextTourelle()!=null) {
		Image imageTourelleResized=gameModele.getNextTourelle().getImage().getScaledInstance(4*TileSize, 4*TileSize/gameModele.getNextTourelle().getLargeur(), Image.SCALE_SMOOTH);
		ImageIcon imagenextTourelle=new ImageIcon(imageTourelleResized);
		imageNextTourelle.setIcon(imagenextTourelle);
		nomTourelle.setText("<html><font size='5'>"+gameModele.getNextTourelle().getNom()+"<br></font></html>");
		descriptionTourelle.setText(gameModele.getNextTourelle().DescriptionImage());
		if(!gameModele.getAddTourelle()) {
		remove.setVisible(true);
		if(gameModele.getNextTourelle().peuxEtreAméliorer()) {
			ameliorer.setVisible(true);
			String textAmeliorer="améliorer pour "+gameModele.getNextTourelle().getCoutLevelUp()+" gold";
			ameliorer.setText(textAmeliorer);
		}else {
			ameliorer.setVisible(false);
		}
		}else {
			ameliorer.setVisible(false);
			remove.setVisible(false);
		}
		
	}else {
		imageNextTourelle.setIcon(null);
		nomTourelle.setText(null);
		descriptionTourelle.setText(null);
		remove.setVisible(false);
		ameliorer.setVisible(false);
	}
}
}

