package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class MobVolant extends Ennemie{

	private int[] animationFrameTab = {0,1,2,3,4,3,2,1};
	private int frame;
	public MobVolant(int ligne,int boostStat) {
		this.Pv=200*boostStat;
		this.speed=1;
		this.vole=true;
		this.damage=30*boostStat;
		this.x=10*TileSize-1;//ont le met au bout à droite du terrain et on enleve 1 pixel pour qu'il soit toujours generé;
		this.y=ligne*TileSize;
		this.vitesseAttaque=60;
		this.defenseMagic=0.3;//réduction de 30 % des degats magique
		this.defenseNormal=0.1;//réduction de 10 % des degats normaux
		this.drop=10*boostStat;
		this.nom="MobVolant";
		
	}
	@Override
public BufferedImage getImage() {
		frame=(frame+1)%40;
		int frameToTake=animationFrameTab[frame/5];
		try {
			return ImageIO.read(getClass().getResourceAsStream("/Ennemies/mobVolant"+frameToTake+".png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}

	

}
