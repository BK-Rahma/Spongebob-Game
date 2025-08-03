package com.mathmaurer.affichage;

public class CompteARebours implements Runnable{

	// VARIABLES
	private final int PAUSE = 1000;//temps du pose entre deux affihage en seconde
	private int compteurTemps;
	private String str;
	
	
	// CONSTRUCTEUR
	public CompteARebours(){

		this.compteurTemps = 100; 
		this.str = "Temps restant : 100";
		
		Thread compteARebours = new Thread(this);
		compteARebours.start();
	}

	
	// GETTERS	
	public int getCompteurTemps() {return compteurTemps;}//pour le test si la parti est perd ou pas
	
    public String getStr() {return str;} //afficher la chaine 

	
    // SETTERS
    
    
	// METHODES	
	@Override
	public void run() {		
		
		while(true){ // boucle infinie											
		    try{Thread.sleep(PAUSE);}
			catch (InterruptedException e){}
			this.compteurTemps--;
			this.str = "Temps restant : " + this.compteurTemps;
		}		
	} 
	
}
