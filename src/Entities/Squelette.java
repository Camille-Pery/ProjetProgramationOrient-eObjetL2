package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Squelette extends Ennemie{

	private int[] animationFrameTab = {0,1,2,3};
	private int frame;
	public Squelette(int ligne,int boostStat) {
		this.Pv=50*boostStat;
		this.speed=1;
		this.vole=false;
		this.damage=20*boostStat;
		this.x=10*TileSize-1;//ont le met au bout à droite du terrain et on enleve 1 pixel pour qu'il soit toujours generé;
		this.y=ligne*TileSize;
		this.vitesseAttaque=15;
		this.defenseMagic=0;//pas de réduction sur les degats Magique
		this.defenseNormal=0;//pas de réduction sur les degats normal
		this.drop=5*boostStat;
		this.nom="Squelette";
		
	}
	@Override
public BufferedImage getImage() {
		frame=(frame+1)%20;
		int frameToTake=animationFrameTab[frame/5];
		try {
			return ImageIO.read(getClass().getResourceAsStream("/Ennemies/squelette"+frameToTake+".png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
	
}
