package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Sanglier extends Tourelle{
int numeroFrame;
String ligneDescription3="Un seul auras son effet activé.";
	public Sanglier(int x,int y) {
		numeroFrame=0;
		this.nom="Sanglier";
		this.PuissanceAttaque=40; //içi selà seras utiliser pour calculer le bonus de dégat
		this.Pv=200;
		this.vitesseAttaque=70;
		this.x=x;
		this.y=y;
		this.portée=0;
		estTouchable=true;
		this.ligneDescription1="Une tourelle qui n'attaque pas mais qui";
		this.ligneDescription2=" augmante l'attaque des alliés selon la sienne.";
		
		this.rempliInformation();
	}
	@Override
	public int[] getPrice() {
		int[] res={6,0,0};
		return res;
	}

	@Override
	public String getInitial() {
		return "S";
	}

	@Override
	public Tourelle copieTourelle() {
		return new Sanglier(0,0);
	}

	@Override
	public BufferedImage getImage() {
		numeroFrame++;
		numeroFrame=numeroFrame%70;

		try {
			int i=(numeroFrame/10)+1;
			String namePicture="/Tourelle/Sanglier"+i+".png";
			return ImageIO.read(getClass().getResourceAsStream(namePicture));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public void rempliInformation() {
		int[] price=this.getPrice();
		String[] info= {
				"PV : "+this.Pv,
				"Porté : "+this.portée,
				"Augmentation de degats :"+this.PuissanceAttaque,
				"Cout :"+price[0]+" "+price[1]+" "+price[2]+" ",
				this.ligneDescription1,
				this.ligneDescription2,
				this.ligneDescription3,
		};
		this.information=info;
	}

}
