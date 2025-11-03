package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Abeille extends Tourelle{
int numeroFrame;
	public Abeille(int x,int y) {
		numeroFrame=0;
		this.nom="Abeille";
		this.PuissanceAttaque=5; //içi selà seras utiliser pour calculer le heal
		this.Pv=200;
		this.vitesseAttaque=60;
		this.x=x;
		this.y=y;
		this.portée=0;
		estTouchable=true;
		this.ligneDescription1="Une tourelle qui n'attaque pas mais";
		this.ligneDescription2="soigne les alliés autour de son attaque.";
		this.rempliInformation();
	}
	@Override
	public int[] getPrice() {
		int[] res={0,0,6};
		return res;
	}

	@Override
	public String getInitial() {
		return "A";
	}

	@Override
	public Tourelle copieTourelle() {
		return new Abeille(0,0);
	}

	@Override
	public BufferedImage getImage() {
		numeroFrame++;
		numeroFrame=numeroFrame%35;

		try {
			int i=numeroFrame/5+1;
			String namePicture="/Tourelle/abeille-"+i+".png.png";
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
				"Heal :"+this.PuissanceAttaque,
				"Cout :"+price[0]+" "+price[1]+" "+price[2]+" ",
				this.ligneDescription1,
				this.ligneDescription2,
		};
		this.information=info;
	}

}
