package com.mathmaurer.personnages;

import java.awt.Image;

import javax.swing.ImageIcon;

import com.mathmaurer.objets.Objet;

public class Krabs extends Personnage implements Runnable{
	
	private Image imgkrabs;
	private ImageIcon icokrabs;
	
	private final int PAUSE = 15; // temps d'attente en ms entre 2 tours de boucle
	private int dxkrabs; // pas de d�placement du champignon
	
	
	//**** CONSTRUCTEUR	****//
	public Krabs(int x, int y) {
		
		super(x, y, 27, 30);
		super.setVersDroite(true);
		super.setMarche(true);
		this.dxkrabs = 1;
		
		this.icokrabs = new ImageIcon(getClass().getResource("/images/krabsArretDroite.png"));
		this.imgkrabs = this.icokrabs.getImage();
		
		Thread chronoChamp = new Thread(this);
		chronoChamp.start();
	}
	//**** GETTERS ****//		
	public Image getImgChamp() {return imgkrabs;}

		
	//**** SETTERS ****//
		
		
	//**** METHODES ****//	
	public void bouge(){ // D�placement du champignon
    	if(super.isVersDroite() == true){this.dxkrabs = 1;}
    	else{this.dxkrabs = -1;}
        super.setX(super.getX() + this.dxkrabs);  	
    }

    @Override
	public void run() {
		try{Thread.sleep(20);} // on attend 20 ms avant d'appeler bouge pour que tous les objets soient compl�tement cr��s
		catch (InterruptedException e){}		
		
		while(true){ // boucle infinie		
			if(this.vivant == true){									
		    this.bouge();
		    try{Thread.sleep(PAUSE);}
			catch (InterruptedException e){}
			}
		}
	}
    public void contact(Objet objet) {			
		if(super.contactAvant(objet) == true && this.isVersDroite() == true){					
            super.setVersDroite(false);
	    	this.dxkrabs = -1; 
	    }else if(super.contactArriere(objet) == true && this.isVersDroite() == false){
	    	super.setVersDroite(true);
	    	this.dxkrabs = 1;     
	    }	
	}

	public void contact(Personnage personnage) {		
	    if(super.contactAvant(personnage) == true && this.isVersDroite() == true){					
            super.setVersDroite(false);
    	    this.dxkrabs = -1; 
        }else if(super.contactArriere(personnage) == true && this.isVersDroite() == false){
    	    super.setVersDroite(true);
    	    this.dxkrabs = 1;     
        }	
    }
	public Image meurt(){		
		String str;
    	ImageIcon ico;
		Image img;	
        str = "/images/krabsDead.png";
		ico = new ImageIcon(getClass().getResource(str));
		img = ico.getImage();
		return img; 
	} 
}