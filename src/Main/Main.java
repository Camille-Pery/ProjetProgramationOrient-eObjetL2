
package Main;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.Scanner;

import javax.swing.JFrame;

import Vision.View;
import Vision.VisionTerminale;

public class Main {

	public static void main(String[] args){
Scanner sc = new Scanner(System.in);
		
		System.out.println("Voulez jouer sur terminal ou sur une fenetre ?(T/F)");
		
		String reponse=sc.next();
		boolean jeuLancer=false;
		while(!jeuLancer) {
		switch(reponse) {
		
		
		 case "F":
	     jeuLancer=true;
		 new View();
         break;
         
		 case "T" :
		  jeuLancer=true;
		  new VisionTerminale(64,10,10);
		  break;
		
		default :
			System.out.println("Vous avez mis une mauvaise option.");
			System.out.println("Voulez jouer sur terminal ou sur une fenetre ?(T/F)");
			
		    reponse=sc.next();
		}
	}
	}

}
