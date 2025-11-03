package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Taupe extends CorpsACorps{

	
	public Taupe(int x,int y) {
		this.nom="Taupe";
		this.Pv=10;
		this.maxPv=Pv;
		this.PuissanceAttaque=5;
		this.vitesseAttaque=20; //comme à 30 FPS == 1 seconde
		this.nextshoot=0;
		this.x=x;
		this.y=y;
		this.portée=1;
		estTouchable=false;
		this.ligneDescription1="Une tourelle qui inflige des dégats physique";
		this.ligneDescription2="sur les ennemies au dessus de lui";
	this.rempliInformation();
		
	}
	@Override
	public int[] getPrice() {
		int[] res={0,6,0};
		return res;
	}

	@Override
	public String getInitial() {
		return "T";
	}

	@Override
	public Tourelle copieTourelle() {
		return new Taupe(0,0);
	}

	@Override
	public BufferedImage getImage() {
		try {
			int i=nextshoot/5;
			String namePicture="/Tourelle/Taupe"+i+".png";
			return ImageIO.read(getClass().getResourceAsStream(namePicture));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}


}
