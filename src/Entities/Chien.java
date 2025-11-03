package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Chien extends CorpsACorps{

	
	public Chien(int x,int y) {
		this.nom="Chien";
		this.Pv=60;
		largeur=2;/*le chien est fait pour taper loin.Ainsi il est le seul dont 
		le dessin à été pensé pour faire une largeur de 2*TileSize*/
		this.PuissanceAttaque=50;
		this.vitesseAttaque=35;
		this.nextshoot=0;
		this.x=x;
		this.y=y;
		this.portée=3;
		this.ligneDescription1="Une tourelle qui frappe les ennemies proche";
		this.ligneDescription1=" pour d'importants dégâts physique.";
		this.rempliInformation();
		
	}
	@Override
	public BufferedImage getImage() {
		
		try {
			int i=nextshoot/5+1;
			String namePicture="/Tourelle/Chien"+i+".png";
			return ImageIO.read(getClass().getResourceAsStream(namePicture));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	
	public int[] getPrice() {
		int[] res={4,2,0};
		return res;
	}
	
	@Override
	public String getInitial() {
		return "D";//on à mis D pour Dog car C était déjà utilisé par Chat
	}
	
	@Override
	public Tourelle copieTourelle() {
		return new Chien(0,0);
	}
	

}