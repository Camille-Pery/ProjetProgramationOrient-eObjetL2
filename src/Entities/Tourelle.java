package Entities;



public abstract class Tourelle extends Entity{
	protected boolean bloqueVolant,estTouchable;
	protected int portée,PuissanceAttaque,vitesseAttaque,nextshoot;;
	protected int niveau=0;
	protected int largeur=1; //uniquement different pour le chien
	protected int[] coutAmélioration= {5,25,50,80,120,170,250,400,650,1000};
	

	public void setXY(int x,int y) {
		this.x=x;
		this.y=y;
	}
	
	public boolean peuxEtreAméliorer() {
		return niveau < coutAmélioration.length;
	}
	
	public int améliorer(int ressource4) {
	if(ressource4>=coutAmélioration[niveau]) {
		Tourelle t=this.copieTourelle();
		this.Pv+=t.Pv;
		this.maxPv+=t.maxPv;
		this.PuissanceAttaque+=t.PuissanceAttaque;
		
		
		niveau++;
		return ressource4-coutAmélioration[niveau-1];
	}else {
		return ressource4;
	}
	}
	
	public boolean estTouchable() {
		return this.estTouchable;
	}
	
	public void heal(int healTotal) {
		if(this.Pv+healTotal>maxPv) {
			this.Pv=maxPv;
		}else {
			this.Pv+=healTotal;
		}
	}
	
	public boolean peuxTirer() {
		nextshoot++;
		if(nextshoot==vitesseAttaque) {
			nextshoot=0;
			return true;
		}return false;
	}
	
	public int getPuissanceAttaque() {
		return PuissanceAttaque;
	}

	public void setPuissanceAttaque(int i) {
		PuissanceAttaque=i;
	}
	
	public int getPorté() {
		return this.portée;
	}
	
	public int getLargeur() {
		return largeur;
	}
	
	public int getCoutLevelUp() {
		return coutAmélioration[niveau];
	}
	
	
	public abstract int[] getPrice();
	public abstract String getInitial();
	public abstract Tourelle copieTourelle();//nom à changé
}

