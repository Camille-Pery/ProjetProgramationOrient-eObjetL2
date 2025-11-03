package Entities;

import List.ListEnnemies;

public abstract class Tireur extends Tourelle{



public abstract Bullet tire(int boostDegats);



public void rempliInformation() {
	int[] price=this.getPrice();
	String[] info= {
			"PV : "+this.Pv+"/"+this.maxPv,
			"Puissance d'attaque : "+this.PuissanceAttaque,
			"Vitesse d'attauqe : "+this.PuissanceAttaque,
			"Porté : "+this.portée,
			"Cout :"+price[0]+" "+price[1]+" "+price[2]+" ",
			this.ligneDescription1,
			this.ligneDescription2,
	};
	this.information=info;
	
	
} 

public boolean ennemieAPorte(ListEnnemies e) {
	while(e.getSuivant()!=null) {
		e=e.getSuivant();
	if(e.getEnnemie()!=null) {
		/*On verifie que cette ennemies est à porté de tire*/
		if((e.getEnnemie().getX()-x*TileSize)/48< portée && (e.getEnnemie().getX()-x*TileSize)>0) {
			
		return true;
	}}
  }return false;
}





}
