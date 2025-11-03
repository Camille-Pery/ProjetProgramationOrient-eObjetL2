package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Buche extends Tourelle{

	
	
	public Buche(int x,int y) {
		this.nom="buche";
		this.Pv=500;
		this.maxPv=Pv;
		this.x=x;
		this.y=y;
		this.portée=0;
		estTouchable=true;
		this.ligneDescription1="Une tourelle avec beaucoup de vie";
		this.ligneDescription2="mais qui n'attaque pas.";
		this.rempliInformation();

	}
	
	
	
	@Override
	public BufferedImage getImage() {

		try {
			
			String namePicture="/Tourelle/Buche.png";
			return ImageIO.read(getClass().getResourceAsStream(namePicture));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}

	public void rempliInformation() {
		int[] price=this.getPrice();
		String[] info= {
				"PV : "+this.Pv+"/"+this.maxPv,
				"Porté : "+this.portée,
				"Cout :"+price[0]+" "+price[1]+" "+price[2]+" ",
				this.ligneDescription1,
				this.ligneDescription2,
		};
		this.information=info;
		
		
	} 


	@Override
	public int[] getPrice() {
		int[] res={0,2,2};
		return res;
	}
	
	@Override
	public String getInitial() {
		return "B";
	}
	
	@Override
	public Tourelle copieTourelle() {
		return new Buche(0,0);
	}



	
}


