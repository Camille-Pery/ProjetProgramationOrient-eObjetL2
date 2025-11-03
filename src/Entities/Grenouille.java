package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Grenouille extends Tireur{

	int[] numeroFrame={1,2,3,3,2};
	
	public Grenouille(int x,int y) {
		this.nom="Grenouille";
		this.Pv=60;
		this.maxPv=Pv;
		this.PuissanceAttaque=150;
		this.vitesseAttaque=40; //comme à 30 FPS == 1 seconde
		this.nextshoot=0;
		this.x=x;
		this.y=y;
		this.portée=6;
		estTouchable=true;
		 this.ligneDescription1="Une tourelle à dégat magique.Plus sa";
		 this.ligneDescription2="bulle va loin, moins elle est puissante";
		this.rempliInformation();
		
	}
	@Override
	public BufferedImage getImage() {
		
		try {
			int i=numeroFrame[nextshoot/8];
			String namePicture="/Tourelle/Grenouille"+i+".png";
			return ImageIO.read(getClass().getResourceAsStream(namePicture));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	@Override
	public Bullet tire(int boostDegats) {
		return new BulletGrenouille(this.PuissanceAttaque+boostDegats,this.x,this.y,4,0,"/Bullets/BulleGrenouille.png",true,niveau);
	}
	
	@Override
	
	public int[] getPrice() {
		int[] res={2,0,4};
		return res;
	}
	
	@Override
	public String getInitial() {
		return "G";
	}
	
	@Override
	public Tourelle copieTourelle() {
		return new Grenouille(0,0);
	}
	

}