package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class MobSanglier extends Ennemie{

	private int[] animationFrameTab = {0,1,2,3,2,1};
	private int frame;
	public MobSanglier(int ligne,int boostStat) {
		this.Pv=400*boostStat;
		this.speed=1;
		this.vole=false;
		this.damage=300*boostStat;
		this.x=10*TileSize-1;//ont le met au bout à droite du terrain et on enleve 1 pixel pour qu'il soit toujours generé;
		this.y=ligne*TileSize;
		this.vitesseAttaque=50;
		this.defenseMagic=0;//pas de réduction sur les degats Magique
		this.defenseNormal=0.5;//réduction de 10 % des degats normaux
		this.drop=20*boostStat;
		this.nom="MobSanglier";
		
	}
	@Override
public BufferedImage getImage() {
		frame=(frame+1)%30;
		int frameToTake=animationFrameTab[frame/5];
		try {
			return ImageIO.read(getClass().getResourceAsStream("/Ennemies/mobSanglier"+frameToTake+".png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	//on refait cette fonction car on veux qu'il avance une fois sur 2;
	public boolean avance() {
		if(this.x-speed>0) {
		if(this.frame%4==0) {	
			this.x-=1;
		}return false;
	}return true;
	}
	

}
