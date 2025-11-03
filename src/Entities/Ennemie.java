package Entities;



public abstract class Ennemie extends Entity{
protected int drop,speed,damage,vitesseAttaque;
protected double defenseNormal,defenseMagic;
protected boolean vole;
protected int nextAttaque=0;

public boolean avance() {
	//si sa possition est à 0 alors on veux que l'ennemie ne soit plus afficher et inflige des dégats aux pv du Joueur
	if(this.x-speed>0) {
	this.x-=speed;
	return false;
}return true;
	}


public boolean degatSubi(int nbDegats,boolean magic) {
if(magic) {
	nbDegats=(int)(nbDegats*(1.0-defenseMagic));
}else {
	nbDegats=(int)(nbDegats*(1.0-defenseNormal));
}
	Pv-=nbDegats;
	return Pv<=0;
}

public int getDrop(){
	return this.drop;
}
public int getDamage() {
	nextAttaque++;
	if(nextAttaque==vitesseAttaque){
		nextAttaque=0;
		return damage;
	}
	return 0;
}


public void rempliInformation() {
	String[] info= {
			"Pv :"+this.Pv,
			"Attaque :"+this.damage,
			"Vitesse :"+this.speed,
			"Defense aux attaques normal : "+this.defenseNormal,
			"Defense aux attaques Magique: "+this.defenseMagic,
	};
	information=info;
}

public void statDifficulté(int boostStat) {
	this.Pv=Pv*boostStat;
	this.damage=damage*boostStat;
	this.drop=drop*boostStat;
}

}
