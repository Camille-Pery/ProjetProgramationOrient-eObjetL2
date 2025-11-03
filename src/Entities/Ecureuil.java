package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Ecureuil extends Tireur{

	int[]attaque= {80,10,10,10,10};
	int numBullet=0;
	
	public Ecureuil(int x,int y) {
		this.nom="Ecureuil";
		this.Pv=60;
		this.maxPv=Pv;
		this.PuissanceAttaque=10;
		this.vitesseAttaque=80; //comme à 30 FPS == 1 seconde
		this.nextshoot=0;
		this.x=x;
		this.y=y;
		this.portée=10;
		estTouchable=true;
		this.ligneDescription1="Une tourelle à dégats physique. Elle";
		this.ligneDescription2="tire 5 missiles d'un coup.";
		this.rempliInformation();
		
	}
	@Override
	public BufferedImage getImage() {
		
		try {
			int i=nextshoot/10+1;
			String namePicture="/Tourelle/Ecureuil"+i+".png";
			return ImageIO.read(getClass().getResourceAsStream(namePicture));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	@Override
	public Bullet tire(int boostDegats) {
		numBullet=(numBullet+1)%5;
		vitesseAttaque=attaque[numBullet];
		return new Bullet(this.PuissanceAttaque+boostDegats/5,this.x,this.y,4,0,"/Bullets/Gland.png",false);
		
	}
	
	@Override
	
	public int[] getPrice() {
		int[] res={2,2,2};
		return res;
	}
	
	@Override
	public String getInitial() {
		return "E";
	}
	
	@Override
	public Tourelle copieTourelle() {
		return new Ecureuil(0,0);
	}
	

}

