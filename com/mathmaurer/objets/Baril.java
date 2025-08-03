package com.mathmaurer.objets;

import javax.swing.ImageIcon;

public class Baril extends Objet{
    //**** VARIABLES ****//

	
	
	//**** CONSTRUCTEUR	****//	
	public Baril(int x, int y) {

		super(x,y,43,65);		
		this.icoObjet = new ImageIcon(getClass().getResource("/images/baril.png"));
		super.imgObjet = this.icoObjet.getImage();	}
	
	
	//**** GETTERS ****//		
	
		
		
	//**** SETTERS ****//
		

	//**** METHODES ****//

    
}
