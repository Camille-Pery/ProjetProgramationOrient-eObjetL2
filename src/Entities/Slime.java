package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Slime extends Ennemie{

	private int[] animationFrameTab = {0,1,2,3};
	private int frame;
	public Slime(int ligne,int boostStat) {
		this.Pv=150*boostStat;
		this.speed=1;
		this.vole=false;
		this.damage=50*boostStat;
		this.x=10*TileSize-1;//ont le met au bout à droite du terrain et on enleve 1 pixel pour qu'il soit toujours generé;
		this.y=ligne*TileSize;
		this.vitesseAttaque=60;
		this.defenseMagic=0.5;//réduction de 50 % des degats magique
		this.defenseNormal=0.2;//réduction de 20 % des degats normaux
		this.drop=15*boostStat;
		this.nom="Slime";
		
		
	}
	@Override
public BufferedImage getImage() {
		frame=(frame+1)%20;
		int frameToTake=animationFrameTab[frame/5];
		try {
			return ImageIO.read(getClass().getResourceAsStream("/Ennemies/Slime"+frameToTake+".png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}

	

	
	

}
