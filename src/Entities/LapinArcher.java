package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class LapinArcher extends Tireur{

	
	public LapinArcher(int x,int y) {
		this.nom="Lapin Archer";
		this.Pv=60;
		this.maxPv=Pv;
		this.PuissanceAttaque=30;
		this.vitesseAttaque=40; //comme à 30 FPS == 1 seconde
		this.nextshoot=0;
		this.x=x;
		this.y=y;
		this.portée=15;
		estTouchable=true;
		 this.ligneDescription1="Une tourelle classique à dégats physique.";
		this.rempliInformation();
		
	}
	@Override
	public BufferedImage getImage() {
		
		try {
			int i=nextshoot/5+1;
			String namePicture="/Tourelle/LapinArcher"+i+".png";
			return ImageIO.read(getClass().getResourceAsStream(namePicture));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	@Override
	public Bullet tire(int boostDegats) {
		return new Bullet(this.PuissanceAttaque+boostDegats,this.x,this.y,4,0,"/Bullets/carrot.png",false);
	}
	
	@Override
	
	public int[] getPrice() {
		int[] res={2,2,0};
		return res;
	}
	
	@Override
	public String getInitial() {
		return "L";
	}
	
	@Override
	public Tourelle copieTourelle() {
		return new LapinArcher(0,0);
	}
	

}