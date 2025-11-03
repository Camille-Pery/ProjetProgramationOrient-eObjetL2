package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class HellHound extends Ennemie{

	private int[] animationFrameTab = {0,1,2,3,4};
	private int frame;
	public HellHound(int ligne,int boostStat) {
		this.Pv=50*boostStat;
		this.speed=2;
		this.vole=false;
		this.damage=10*boostStat;
		this.x=10*TileSize-1;//ont le met au bout à droite du terrain et on enleve 1 pixel pour qu'il soit toujours generé;
		this.y=ligne*TileSize;
		this.vitesseAttaque=15;
		this.defenseMagic=0;//pas de réduction sur les degats Magique
		this.defenseNormal=0;//pas de réduction sur les degats normal
		this.drop=5*boostStat;
		this.nom="Hell Hound";
		
	}
	@Override
public BufferedImage getImage() {
		frame=(frame+1)%25;
		int frameToTake=animationFrameTab[frame/5];
		try {
			return ImageIO.read(getClass().getResourceAsStream("/Ennemies/hellHound"+frameToTake+".png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
	
}