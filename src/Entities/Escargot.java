package Entities;

	import java.awt.image.BufferedImage;
	import java.io.IOException;

	import javax.imageio.ImageIO;

	public class Escargot extends Tireur{

		
		public Escargot(int x,int y) {
			this.nom="Escargot";
			this.Pv=100;
			this.maxPv=Pv;
			this.PuissanceAttaque=210;
			this.vitesseAttaque=90; //comme à 30 FPS == 1 seconde
			this.nextshoot=0;
			this.x=x;
			this.y=y;
			this.portée=3;
			estTouchable=true;
			this.ligneDescription1="Une tourelle à degats magique.Elle tire";
			this.ligneDescription2="sur un ennemie proche de gros degats.";
			this.rempliInformation();
			
		}
		@Override
		public BufferedImage getImage() {
			
			try {
				int i=nextshoot/40;
				String namePicture="/Tourelle/Escagot"+i+".png";
				return ImageIO.read(getClass().getResourceAsStream(namePicture));
			} catch (IOException e) {
				e.printStackTrace();
			}
			return null;
		}
		
		
		@Override
		public Bullet tire(int boostDegats) {
			return new Bullet(this.PuissanceAttaque+boostDegats*5,this.x,this.y,4,0,"/Bullets/Bulle.png",true);
		}
		
		@Override
		
		public int[] getPrice() {
			int[] res={0,4,2};
			return res;
		}
		
		@Override
		public String getInitial() {
			return "E";
		}
		
		@Override
		public Tourelle copieTourelle() {
			return new Escargot(0,0);
		}
		

	}

