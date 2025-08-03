package com.mathmaurer.jeu;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

//***** La classe Clavier gére les actions utilisateur au clavier *****//
public class Clavier implements KeyListener{

	
	//**** METHODES **//
	@Override
	public void keyPressed(KeyEvent e) {
		if (Main.scene.sponjbob.isVivant() == true) {	
			if(e.getKeyCode() == KeyEvent.VK_RIGHT){ // fléche droite
				if(Main.scene.getxPos() == -1){ 
					Main.scene.setxPos(0);     // Reinitialisation de setxPos
					Main.scene.setxFond1(-50); // Reinitialisation de xFond1
					Main.scene.setxFond2(750); // Reinitialisation de xFond2
				}	
				Main.scene.sponjbob.setMarche(true);
				Main.scene.sponjbob.setVersDroite(true);
				Main.scene.setDx(1);  // Deplacement du fond vers la gauche lors de l'appui sur la touche "fleche droite"
				
			}else if(e.getKeyCode() == KeyEvent.VK_LEFT){ // fleche gauche
				
				if(Main.scene.getxPos() == 4431){ 
					Main.scene.setxPos(4430);
					Main.scene.setxFond1(-50);
					Main.scene.setxFond2(750);
				}
				Main.scene.sponjbob.setMarche(true);
				Main.scene.sponjbob.setVersDroite(false);
				Main.scene.setDx(-1); // Deplacement du fond vers la droite lors de l'appui sur la touche "fleche gauche"
				}	
				
			// sponjbob saute
			if(e.getKeyCode() == KeyEvent.VK_SPACE){      	
				Main.scene.sponjbob.setSaut(true);       		
			}
		}
	}

	@Override
	public void keyReleased(KeyEvent e)
	{
		Main.scene.sponjbob.setMarche(false);
		Main.scene.setDx(0);
	} // Remise à 0 de la variable dx de la l'objet scene 
  	 //  lors du relàchement des touches
	@Override
	public void keyTyped(KeyEvent e) {}
}
