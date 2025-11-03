package List;

import java.util.*;

import Entities.*;

public class ListEnnemiesAArriver {
int numeroProchainEnnemie=0;
int[] tempsAvantProchain;
int[] TypeEnnemie;
int[] ligneEnnemie;

private static final int MobVolant=1;
private static final int MobSanglier=2;
private static final int Slime=3;
private static final int HellHound=4;
private static final int Squelette=5;


public ListEnnemiesAArriver(int[] tempsAvantProchain, int[] TypeEnnemie, int[] ligneEnnemie) {
	this.tempsAvantProchain=tempsAvantProchain;
	this.TypeEnnemie=TypeEnnemie;
	this.ligneEnnemie=ligneEnnemie;
}

public boolean doitInvoquerEnnemie() {
	if(numeroProchainEnnemie<TypeEnnemie.length) {
		tempsAvantProchain[numeroProchainEnnemie]--;
		if(tempsAvantProchain[numeroProchainEnnemie]==0) {
			return true;
		}
	}return false;
}

	public Ennemie invoqueEnnemie(int boostStat) {
	Ennemie res=null;
		switch (TypeEnnemie[numeroProchainEnnemie]) {
	
	
		case MobVolant : res= new MobVolant(ligneEnnemie[numeroProchainEnnemie],boostStat);
	    break;
	                 
		case MobSanglier : res= new MobSanglier(ligneEnnemie[numeroProchainEnnemie],boostStat);
        break;
                       
		case Slime : res= new Slime(ligneEnnemie[numeroProchainEnnemie],boostStat);
        break;
    
		case HellHound : res= new HellHound(ligneEnnemie[numeroProchainEnnemie],boostStat);
        break;
		case Squelette : res= new Squelette(ligneEnnemie[numeroProchainEnnemie],boostStat);
		break;
		}
	
	return res;
	}

	public int getLigne() {
	return ligneEnnemie[numeroProchainEnnemie];
	}

	public void augmenterNumeroProchainEnnemie() {
	numeroProchainEnnemie++;
	}

	public static ListEnnemiesAArriver test() {
	int[] tempsAvantProchain= {60,60,60,60,60,60,60};
	int[] TypeEnnemie = {Squelette,HellHound,HellHound,HellHound,HellHound,HellHound,HellHound};
	int[] ligneEnnemie = {3,4,5,3,4,5,3};
	return new ListEnnemiesAArriver(tempsAvantProchain,TypeEnnemie,ligneEnnemie);
	}

	public static ListEnnemiesAArriver generation(int vague,int nombreLigne,int nombreLigneBas) { //je vais la découper et la rendre mieux ensuite.
	vague = vague*10;
	int[] tempsAvantProchain = new int [vague];
	int[] TypeEnnemie = new int [vague];
	int[] ligneEnnemie = new int [vague];
	int interval = 0;
	int nextEnnemieLigne = 0;
	boolean wave = false;
	Random rd = new Random();
	for (int i = 0; i < vague; i++) {
		if(i%30 == 0) {
			wave = !wave;
		}
		if(wave) {
			interval = rd.nextInt(60)+60;
		}
		else {
			interval = rd.nextInt(5)+55;
		}
		tempsAvantProchain[i]=(interval);
		
		
		int numRandom = rd.nextInt(100);
		
		if(numRandom<35) {
			TypeEnnemie[i]=Squelette;//35% de chance d'arriver
		}else if(numRandom<60) {//25% de chance d'arriver
			TypeEnnemie[i]=HellHound;
		}else if(numRandom<80) { //20% de chance d'arriver
			TypeEnnemie[i]=MobVolant;
		}else if(numRandom<95) {
			TypeEnnemie[i]=Slime; //10% de chance d'arriver
		}else{
			TypeEnnemie[i]=MobSanglier; //5% de chance d'arriver
		}
		
		
		nextEnnemieLigne = rd.nextInt(nombreLigne)+nombreLigneBas;
		ligneEnnemie[i] = nextEnnemieLigne;
		}
	return new ListEnnemiesAArriver(tempsAvantProchain,TypeEnnemie,ligneEnnemie);
	}

	public boolean estFini() {
	return !(numeroProchainEnnemie<TypeEnnemie.length);
	}

	public static ListEnnemiesAArriver getListeVague(int numVague) {

	switch(numVague) {
	case 1:
	int[] tempsAvantProchain1= {300,120,120,120,120,120,120 , 120,60,60,60,60,60,60 , 60,60,60,60,60,60,60 , 60,5,5,5,5,5,5 , 120,5,5,5,5,5,5,5,5,5,5,5,5,5};
	int[] TypeEnnemie1 = {Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette};
	int[] ligneEnnemie1 = {1,2,3,4,5,6,7 , 7,6,5,4,3,2,1 , 1,2,3,4,5,6,7 , 1,2,3,4,5,6,7 , 1,2,3,4,5,6,7,1,2,3,4,5,6,7};
	return new ListEnnemiesAArriver(tempsAvantProchain1,TypeEnnemie1,ligneEnnemie1);
	
	
	
	
	case 2:
	int[] tempsAvantProchain2= {300,120,120,120,120,120,120 , 120,60,60,60,60,60,60 , 60,5,5,5,5,5,5 , 120,5,5,5,5,5,5,5,5,5,5,5,5,5 , 120,5,5,5,5,5,5,5,5,5,5,5,5,5};
	int[] TypeEnnemie2 = {Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,HellHound,HellHound,HellHound,HellHound,HellHound,HellHound,HellHound,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,HellHound,HellHound,HellHound,HellHound,HellHound,HellHound,HellHound};
	int[] ligneEnnemie2 = {1,2,3,4,5,6,7 , 7,6,5,4,3,2,1 , 1,2,3,4,5,6,7 , 1,2,3,4,5,6,7,1,2,3,4,5,6,7 , 1,2,3,4,5,6,7,1,2,3,4,5,6,7};
	return new ListEnnemiesAArriver(tempsAvantProchain2,TypeEnnemie2,ligneEnnemie2);
	
	
	
	
	case 3:
	int[] tempsAvantProchain3= {300,120,120,120,120,120,120 , 120,60,60,60,60,60,60 , 60,60,60,60,60,60,60 , 60,5,5,5,5,5,5 , 120,5,5,5,5,5,5,5,5,5,5,5,5,5 , 120,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5};
	int[] TypeEnnemie3 = {Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,HellHound,HellHound,HellHound,HellHound,HellHound,HellHound,HellHound,Slime,Slime,Slime,Slime,Slime,Slime,Slime,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Slime,Slime,Slime,Slime,Slime,Slime,Slime,HellHound,HellHound,HellHound,HellHound,HellHound,HellHound,HellHound,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,HellHound,HellHound,HellHound,HellHound,HellHound,HellHound,HellHound,Slime,Slime,Slime,Slime,Slime,Slime,Slime};
	int[] ligneEnnemie3 = {1,2,3,4,5,6,7 , 7,6,5,4,3,2,1 , 1,2,3,4,5,6,7 , 1,2,3,4,5,6,7 , 1,2,3,4,5,6,7,1,2,3,4,5,6,7 , 1,2,3,4,5,6,7,1,2,3,4,5,6,7,1,2,3,4,5,6,7};
	return new ListEnnemiesAArriver(tempsAvantProchain3,TypeEnnemie3,ligneEnnemie3);
	
	
	
	
	case 4:
	int[] tempsAvantProchain4 = {300,120,120,120,120,120,120 , 120,60,60,60,60,60,60 , 60,5,60,5,60,5,60,5,60,5,60,5,60,5 , 60,5,5,5,5,5,5 , 120,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5 , 240,60,30,60,20,60,30,60,10,60,60,20,30,10,60,60,60,20,10,60,30};
	int[] TypeEnnemie4 = {Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,MobVolant,MobVolant,MobVolant,MobVolant,MobVolant,MobVolant,MobVolant,HellHound,Slime,HellHound,Slime,HellHound,Slime,HellHound,Slime,HellHound,Slime,HellHound,Slime,HellHound,Slime,MobVolant,MobVolant,MobVolant,MobVolant,MobVolant,MobVolant,MobVolant,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,Squelette,MobVolant,MobVolant,MobVolant,MobVolant,MobVolant,MobVolant,MobVolant,Squelette,MobVolant,Slime,HellHound,Squelette,MobVolant,Slime,HellHound,HellHound,MobVolant,Squelette,HellHound,Slime,MobVolant,Slime,Squelette,Squelette,MobVolant,Slime,HellHound,MobVolant};
	int[] ligneEnnemie4 = {1,2,3,4,5,6,7 , 7,6,5,4,3,2,1 , 1,1,2,2,3,3,4,4,5,5,6,6,7,7 , 1,2,3,4,5,6,7 , 1,2,3,4,5,6,7,1,2,3,4,5,6,7,1,2,3,4,5,6,7 , 1,2,3,4,5,6,7,1,2,3,4,5,6,7,1,2,3,4,5,6,7};
	return new ListEnnemiesAArriver(tempsAvantProchain4,TypeEnnemie4,ligneEnnemie4);
	
	
	
	
	case 5:
	int[] tempsAvantProchain5= {300,120,120,120,120,120,120 , 120,60,60,60,60,60,60 , 60,60,60,60,60,60,60 , 60,5,5,5,5,5,5 , 120,5,5,5,5,5,5,5,5,5,5,5,5,5 , 120,20,30,60,60,10,30,10};
	int[] TypeEnnemie5 = {Squelette,HellHound,Squelette,Squelette,Slime,Squelette,MobVolant,HellHound,Squelette,Slime,Squelette,Squelette,MobVolant,Squelette,HellHound,Slime,HellHound,Squelette,MobVolant,Squelette,HellHound,MobVolant,Slime,Squelette,Slime,HellHound,Squelette,Slime,MobVolant,HellHound,Squelette,MobVolant,Slime,Squelette,MobVolant,MobSanglier};
	int[] ligneEnnemie5 = {1,2,3,4,5,6,7 , 7,6,5,4,3,2,1 , 1,2,3,4,5,6,7 , 1,2,3,4,5,6,7 , 1,2,3,4,5,6,7,3};
	return new ListEnnemiesAArriver(tempsAvantProchain5,TypeEnnemie5,ligneEnnemie5);
	
	
	
	
	case 6:int[] tempsAvantProchain6= {300,60,60,60,60,60,60 , 60,60,60,60,60,60,60 , 240,5,5,10,30,20,5,10,30,10,5,20,30,5 , 120,60,60,60,60,60,60 , 120,10,30,5,20,10,10,20,20,5,20,20,10,30,10,10};
	int[] TypeEnnemie6 = {HellHound,Slime,MobVolant,HellHound,Slime,MobVolant,Squelette,HellHound,Slime,HellHound,MobVolant,Squelette,Slime,HellHound,MobVolant,HellHound,Slime,Squelette,HellHound,MobVolant,HellHound,Slime,HellHound,Slime,MobVolant,Slime,HellHound,Squelette,Slime,MobVolant,Squelette,HellHound,Slime,MobVolant,Slime,MobVolant,HellHound,MobVolant,HellHound,MobVolant,Squelette,MobVolant,Slime,MobSanglier,MobVolant,MobSanglier,MobVolant,Squelette,MobVolant,HellHound,Slime};
	int[] ligneEnnemie6 = {1,2,3,4,5,6,7 , 1,2,3,4,5,6,7 , 1,6,3,5,7,2,5,1,7,3,4,4,6,2 , 7,6,5,4,3,2,1 , 1,5,6,4,5,6,4,1,3,3,7,2,6,7,2,3};
	return new ListEnnemiesAArriver(tempsAvantProchain6,TypeEnnemie6,ligneEnnemie6);
	
	
	
	
	case 7:int[] tempsAvantProchain7= {300,60,60,60,60,60,60 , 60,60,60,60,60,60,60 , 60,30,30,30,30,30,30 , 120,10,5,20,10,20,20 , 120,60,5,60,5,60,5 , 120,60,5,60,5,60,5 , 120,20,10,5,30,20,30,10,20,5,20,20,30,10,20,10};
	int[] TypeEnnemie7 = {MobVolant,HellHound,Slime,HellHound,Slime,MobVolant,Squelette,MobVolant,HellHound,MobVolant,Slime,HellHound,Squelette,HellHound,MobVolant,HellHound,MobVolant,Slime,Squelette,HellHound,MobVolant,Slime,HellHound,Slime,HellHound,Squelette,HellHound,Slime,HellHound,MobVolant,Squelette,Slime,HellHound,MobVolant,Slime,HellHound,Slime,HellHound,MobVolant,HellHound,Squelette,Slime,HellHound,MobVolant,Slime,MobVolant,HellHound,MobVolant,HellHound,Slime,MobSanglier,HellHound,Squelette,HellHound,MobSanglier,Slime,MobVolant,HellHound};
	int[] ligneEnnemie7 = {1,2,3,4,5,6,7 , 7,6,5,4,3,2,1 , 7,6,5,4,3,2,1 , 3,4,1,6,7,2,5 , 1,2,3,4,5,6,7 , 7,6,5,4,3,2,1 , 5,3,4,7,6,2,1,6,5,2,4,7,3,1,3,5};
	return new ListEnnemiesAArriver(tempsAvantProchain7,TypeEnnemie7,ligneEnnemie7);
	
	
	
	
	case 8:int[] tempsAvantProchain8= {300,60,60,5,60,5,60,5,60,5,60,5,60,60 , 180,60,60,5,60,5,60,5,60,5,60,5,60,60 , 5,60,5,60,5,60,5,60,5,60,5,60,60,60 , 20,10,5,30,20,30,20,20,10,5,20,5,10,30,10,5,30};
	int[] TypeEnnemie8 = {Squelette,Slime,MobVolant,HellHound,MobVolant,HellHound,Slime,MobVolant,HellHound,Slime,HellHound,Squelette,HellHound,MobVolant,Slime,HellHound,MobVolant,Squelette,HellHound,MobVolant,HellHound,MobVolant,HellHound,Slime,MobVolant,Slime,Squelette,HellHound,Slime,MobVolant,HellHound,MobVolant,Squelette,Slime,MobVolant,MobVolant,MobVolant,Slime,HellHound,MobVolant,HellHound,MobVolant,Slime,MobVolant,HellHound,Slime,Squelette,Slime,MobVolant,Slime,HellHound,Slime,MobVolant,Slime,MobSanglier,MobVolant,MobSanglier,Squelette,MobSanglier};
	int[] ligneEnnemie8 = {1,2,3,1,4,2,5,3,6,4,7,5,6,7 , 7,6,5,7,4,6,3,5,2,4,1,3,2,1 , 1,2,3,1,4,2,5,3,6,4,7,5,6,7 , 5,3,7,6,2,4,5,3,1,6,1,7,2,4,1,4,7};
	return new ListEnnemiesAArriver(tempsAvantProchain8,TypeEnnemie8,ligneEnnemie8);
	
	
	
	
	case 9:int[] tempsAvantProchain9= {300,120,120,120,120,120,120 , 180,60,60,60,60,60,60 , 120,10,10,30,20,5,30,20,30,10,5,20,10,30 , 120,60,60,60,60,60,60 , 60,60,60,60,60,60,60 , 240,10,30,20,30,30,20,5,10,20,10,5,20,10,30,20,20};
	int[] TypeEnnemie9 = {HellHound,MobVolant,Squelette,HellHound,Slime,MobVolant,Slime,HellHound,Slime,HellHound,Squelette,Slime,MobVolant,Slime,Squelette,Slime,HellHound,MobVolant,Slime,MobVolant,HellHound,Slime,MobVolant,Slime,HellHound,Slime,Squelette,HellHound,Slime,MobVolant,HellHound,Slime,HellHound,Squelette,Slime,MobVolant,Slime,MobVolant,Slime,HellHound,MobVolant,Slime,HellHound,Slime,HellHound,Slime,MobVolant,Squelette,Slime,MobVolant,HellHound,MobSanglier,MobSanglier,Slime,MobSanglier,MobVolant,Squelette,Slime,MobVolant};
	int[] ligneEnnemie9 = {1,2,3,4,5,6,7 , 1,2,3,4,5,6,7 , 5,3,4,7,2,1,6,7,6,5,4,3,2,1 , 7,6,5,4,3,2,1 , 7,6,5,4,3,2,1 , 5,3,7,6,5,2,4,1,3,6,2,7,4,1,4,3,5};
	return new ListEnnemiesAArriver(tempsAvantProchain9,TypeEnnemie9,ligneEnnemie9);
	
	
	
	
	case 10:int[] tempsAvantProchain10= {300,60,60,60,60,60,60 , 240,10,5,20,5,20,30,10,30,5,10,20,30,30,10 , 120,60,60,60,60,60,60 , 240,5,20,30,10,20,10,5,10,20,10,30,20,10,5 , 120,30,30,30,30,30,30 , 30,30,30,30,30,30,30 , 300,5,10,20,5,10,5,10,20,10,5,10,5,20,30,10,5,20,10,5,10,20};

    int[] TypeEnnemie10 = {Squelette,MobVolant,HellHound,Slime,MobVolant,Slime,Squelette,MobVolant,HellHound,Squelette,Slime,HellHound,Squelette,Slime,MobVolant,HellHound,MobVolant,Slime,MobVolant,Squelette,MobVolant,HellHound,Squelette,MobVolant,Slime,MobVolant,Squelette,MobVolant,HellHound,Slime,MobVolant,MobVolant,Squelette,MobVolant,MobVolant,Slime,Squelette,Slime,HellHound,MobVolant,Slime,Slime,HellHound,Slime,HellHound,MobVolant,Slime,Squelette,MobVolant,Slime,HellHound,Slime,Squelette,HellHound,Slime,Slime,HellHound,Squelette,HellHound,MobVolant,HellHound,HellHound,Squelette,HellHound,MobVolant,Slime,HellHound,Slime,Squelette,HellHound,Slime,MobVolant,MobSanglier,MobSanglier,MobSanglier,HellHound,Slime,HellHound,HellHound,Slime};
    int[] ligneEnnemie10 = {1,2,3,4,5,6,7 , 5,4,3,7,6,1,5,4,3,6,2,7,2,1,3 , 7,6,5,4,3,2,1 , 2,6,7,5,1,6,4,3,5,2,1,3,7,4,2 , 1,2,3,4,5,6,7 , 7,6,5,4,3,2,1 , 4,6,3,7,5,1,6,2,4,3,7,5,1,6,4,2,7,3,1,5,3,4};
    return new ListEnnemiesAArriver(tempsAvantProchain10,TypeEnnemie10,ligneEnnemie10);
	
	
		

		}
	return null;
	}
}

