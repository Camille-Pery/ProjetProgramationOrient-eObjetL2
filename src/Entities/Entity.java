package Entities;

import java.awt.image.BufferedImage;

public abstract class Entity {
	protected int Pv,maxPv;
	protected int x,y;
	protected String nom;
	protected String ligneDescription1="";
	protected String ligneDescription2="";
    protected static int TileSize;
    protected String[] information=new String[0];
    //important il faux setTileSize le plus tôt possible dans le programme
    public static void setTileSize(int i) {
    	TileSize=i;
    }
	
	public boolean degatSubi(int nbDegats) {
		Pv-=nbDegats;
		return Pv<=0;
	}
	public int getX() {
		return x;
	}
	public int getY() {
		return y;
	}
	
	public String getNom() {
		return this.nom;
	}

	public abstract BufferedImage getImage();
	
	public abstract void rempliInformation();
	
	public  String DescriptionImage() {
		rempliInformation();
		String res="<html>";
		for(int i=0;i<information.length;i++) {
			res+=information[i]+"<br>";
		}
		return res+"</html>";
	}
	
	public int getPv() {
		return Pv;
	}
	
	public void DescriptionEntity() {
		rempliInformation();
		System.out.println(this.nom);
		for(int i=0;i<information.length;i++) {
			System.out.println(information[i]);
		}
	}
	

}
