package com.mathmaurer.jeu;

import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import com.mathmaurer.affichage.CompteARebours;
import com.mathmaurer.affichage.Score;
import com.mathmaurer.objets.Baril;
import com.mathmaurer.objets.Bloc;
import com.mathmaurer.objets.Coeur;
import com.mathmaurer.objets.Objet;
import com.mathmaurer.personnages.Krabs;
import com.mathmaurer.personnages.Sponjbob;

@SuppressWarnings("serial")

public class Scene extends JPanel {

	private ImageIcon icoFond;
	private Image imgFond1;
	private Image imgFond2;
	
	
	
	private ImageIcon icoMaisonSponj;  
	private Image imgMaisonSponj;  
	private ImageIcon icoDepart;  
	private Image imgDepart;
	private ImageIcon icoRestauFin;
	private Image imgRestauFin;
	/*private ImageIcon icoSponjMeurt;
	private Image imgSponjMeur;*/
	
	private int xFond1;
	private int xFond2;
	private int dx;
	private int xPos; // position absolue dans le jeu
	private int ySol; //hauteur courante du sol
	private int hauteurPlafond;//hauteur courante du plafond	

	public Sponjbob sponjbob;

	public Baril baril1;
	public Baril baril2;
	public Baril baril3;
	public Baril baril4;
	public Baril baril5;
	public Baril baril6;
	public Baril baril7;
	public Baril baril8;

	public Bloc bloc1;
	public Bloc bloc2;
	public Bloc bloc3;
	public Bloc bloc4;
	public Bloc bloc5;
	public Bloc bloc6;
	public Bloc bloc7;
	public Bloc bloc8;
	public Bloc bloc9;
	public Bloc bloc10;
	public Bloc bloc11;
	public Bloc bloc12;

	public Coeur piece1;
	public Coeur piece2;
	public Coeur piece3;
	public Coeur piece4;
	public Coeur piece5;
	public Coeur piece6;
	public Coeur piece7;
	public Coeur piece8;
	public Coeur piece9;
	public Coeur piece10;

	public Krabs krabs1;
	public Krabs krabs2;
	public Krabs krabs3;
	public Krabs krabs4;
	public Krabs krabs5;
	public Krabs krabs6;
	public Krabs krabs7;
	public Krabs krabs8;
	public Krabs krabs9;
	

	private ArrayList<Objet> tabObjets; // tableau qui enregistre tous les objets du jeu
	private ArrayList<Coeur> tabPieces; // tableau qui enregistre toutes les piéces du jeu
	private ArrayList<Krabs> tabKrabs; // tableau qui enregistre tous les Krabs du jeu

	private Score score;
	private Font police;
	private CompteARebours compteARebours;

	
	//**** CONSTRUCTEUR ****//	
	public Scene(){
		
		super();
		
		this.xFond1 = -50;
		this.xFond2 = 750;
		this.dx = 0;
		this.xPos = -1;
		this.ySol = 293;
		this.hauteurPlafond= 0;

		icoFond = new ImageIcon(getClass().getResource("/images/FondEcran.png"));
		this.imgFond1 = this.icoFond.getImage();
		this.imgFond2 = this.icoFond.getImage();

		this.icoMaisonSponj = new ImageIcon(getClass().getResource("/images/MaisonSponj.png")); 
		this.imgMaisonSponj = this.icoMaisonSponj.getImage();  
		
		this.icoDepart = new ImageIcon(getClass().getResource("/images/depart.png"));
		this.imgDepart = this.icoDepart.getImage();

		/*this.icoSponjMeurt = new ImageIcon(getClass().getResource("/images/SpongbobMeurt.png"));
		this.imgSponjMeur = this.icoSponjMeurt.getImage();*/
		
		sponjbob =new Sponjbob(300, 245);


		baril1 = new Baril(600, 230);
		baril2 = new Baril(1000, 230);
		baril3 = new Baril(1600, 230);
		baril4 = new Baril(1900, 230);
		baril5 = new Baril(2600, 230);
		baril6 = new Baril(3000, 230);
		baril7 = new Baril(3800, 230);
		baril8 = new Baril(4500, 230);

		bloc1 = new Bloc(400, 180);
		bloc2 = new Bloc(1200, 180);
		bloc3 = new Bloc(1290, 170);
		bloc4 = new Bloc(1390, 160);
		bloc5 = new Bloc(2000, 180);
		bloc6 = new Bloc(2800, 160);
		bloc7 = new Bloc(2850, 180);
		bloc8 = new Bloc(3500, 160);
		bloc9 = new Bloc(3550, 140);
		bloc10 = new Bloc(4000, 170);
		bloc11 = new Bloc(4200, 200);
		bloc12 = new Bloc(4300, 210);

		piece1 = new Coeur(402, 145);
		piece2 = new Coeur(1202, 140);
		piece3 = new Coeur(1292, 100);
		piece4 = new Coeur(1392, 60);
		piece5 = new Coeur(1600, 180);
		piece6 = new Coeur(2620, 145);
		piece7 = new Coeur(3000, 135);
		piece8 = new Coeur(3500, 125);
		piece9 = new Coeur(4200, 145);

		krabs1 = new Krabs(950, 243);
		krabs2 = new Krabs(1500, 243);
		krabs3 = new Krabs(1800, 243);
		krabs4 = new Krabs(2400, 243);
		krabs5 = new Krabs(3100, 243);
		krabs6 = new Krabs(3600, 243);
		krabs7 = new Krabs(3900, 243);
		krabs8 = new Krabs(4200, 243);
		krabs9 = new Krabs(4400, 243);


		this.icoRestauFin = new ImageIcon(getClass().getResource("/images/RestauFin.png")); 
		this.imgRestauFin = this.icoRestauFin.getImage(); 

		tabObjets = new ArrayList<Objet>();	

		this.tabObjets.add(this.baril1);
		this.tabObjets.add(this.baril2);
		this.tabObjets.add(this.baril3);
		this.tabObjets.add(this.baril4);
		this.tabObjets.add(this.baril5);
		this.tabObjets.add(this.baril6);
		this.tabObjets.add(this.baril7);
		this.tabObjets.add(this.baril8);
		
		this.tabObjets.add(this.bloc1);
		this.tabObjets.add(this.bloc2);
		this.tabObjets.add(this.bloc3);
		this.tabObjets.add(this.bloc4);
		this.tabObjets.add(this.bloc5);
		this.tabObjets.add(this.bloc6);
		this.tabObjets.add(this.bloc7);
		this.tabObjets.add(this.bloc8);
		this.tabObjets.add(this.bloc9);
		this.tabObjets.add(this.bloc10);
		this.tabObjets.add(this.bloc11);
		this.tabObjets.add(this.bloc12);

		tabPieces = new ArrayList<Coeur>();			
		this.tabPieces.add(this.piece1);
		this.tabPieces.add(this.piece2);
		this.tabPieces.add(this.piece3);
		this.tabPieces.add(this.piece4);
		this.tabPieces.add(this.piece5);
		this.tabPieces.add(this.piece6);
		this.tabPieces.add(this.piece7);
		this.tabPieces.add(this.piece8);
		this.tabPieces.add(this.piece9);

		tabKrabs = new ArrayList<Krabs>();
		this.tabKrabs.add(this.krabs1);
		this.tabKrabs.add(this.krabs2);
		this.tabKrabs.add(this.krabs3);
		this.tabKrabs.add(this.krabs4);
		this.tabKrabs.add(this.krabs5);
		this.tabKrabs.add(this.krabs6);
		this.tabKrabs.add(this.krabs7);
		this.tabKrabs.add(this.krabs8);

		this.setFocusable(true);
		this.requestFocusInWindow();
		this.addKeyListener(new Clavier());

		score=new Score();
		police = new Font("Arial", Font.PLAIN, 18);
		compteARebours = new CompteARebours();

		Thread chronoEcran = new Thread(new Chrono());
		chronoEcran.start();
	}
	
	
	//**** GETTERS ****//	
	public int getDx() {return dx;}
	
	public int getxPos() {return xPos;}

	public int getySol() {return ySol;}

	public int getHautPlafond() {return hauteurPlafond;}

	//**** SETTERS ****//
	public void setDx(int dx) {this.dx = dx;}
	
	public void setxPos(int xPos) {this.xPos = xPos;}

	public void setySol(int ySol) {this.ySol = ySol;}

	public void setHautPlafond(int hauteurPlafond) {this.hauteurPlafond = hauteurPlafond;}

	public void setxFond1(int xFond1) {this.xFond1 = xFond1;}

	public void setxFond2(int xFond2) {this.xFond2 = xFond2;}


	
	//**** METHODES ****//
	public void deplacementFond(){
		
		if(this.xPos >= 0 && this.xPos <= 4430){
		// Mise à jour des positions des éléments du jeu lors du déplacement de sponjbob
		this.xPos = this.xPos + this.dx;		
		this.xFond1 = this.xFond1 - this.dx;
		this.xFond2 = this.xFond2 - this.dx;
		}
	// Permanence du fond d'écran
	if(this.xFond1 == -800){this.xFond1 = 800;}
	else if(this.xFond2 == -800){this.xFond2 = 800;}
	else if(this.xFond1 == 800){this.xFond1 = -800;}
	else if(this.xFond2 == 800){this.xFond2 = -800;}
}

private boolean partieGagnee(){		
	if(this.compteARebours.getCompteurTemps() > 0 && this.sponjbob.isVivant() == true && this.score.getNbrePieces() == 9 && this.xPos > 4400){
		return true;
	}else{return false;}
}

private boolean partiePerdue(){
	if(this.sponjbob.isVivant() == false || this.compteARebours.getCompteurTemps() <= 0){
		return true;
	}else{return false;}
}
	
public boolean finDePartie(){
	if(this.partieGagnee() == true || this.partiePerdue() == true){return true;}
	else{return false;}
}

	public void paintComponent(Graphics g) {
		
		super.paintComponent(g);
		Graphics g2 = (Graphics2D)g;

		// Détections des contacts avec des objets
		for(int i = 0; i < this.tabObjets.size(); i++){
		    // sponjbob
		    if(this.sponjbob.proche(this.tabObjets.get(i))){this.sponjbob.contact(this.tabObjets.get(i));}
			// krabs
			for(int j = 0; j < this.tabKrabs.size(); j++){
				if(this.tabKrabs.get(j).proche(this.tabObjets.get(i))){this.tabKrabs.get(j).contact(this.tabObjets.get(i));} 
			}
		}
		
		// Détection des contacts de sponjbob avec des piéces
		for(int i = 0; i < this.tabPieces.size(); i++){
			if(this.sponjbob.proche(this.tabPieces.get(i))){
				if(this.sponjbob.contactPiece(this.tabPieces.get(i))){
					this.tabPieces.remove(i);
					this.score.setNbrePieces(this.score.getNbrePieces() + 1);


				}
			}
		}
		// Détection des contacts de sponjbob avec des personnages
		// krabs
		for(int i = 0; i < this.tabKrabs.size(); i++){ 
			if(this.sponjbob.proche(this.tabKrabs.get(i)) && this.tabKrabs.get(i).isVivant() == true){
				this.sponjbob.contact(this.tabKrabs.get(i)); 				  				
			}
		}
		
		//Déplacement de tous les objects "fixes du jeu"
		this.deplacementFond();
		if(this.xPos >= 0 && this.xPos <= 4430){
		    for(int i = 0; i < this.tabObjets.size(); i++){this.tabObjets.get(i).deplacement();}
			for(int i = 0; i < this.tabPieces.size(); i++){this.tabPieces.get(i).deplacement();}
			for(int i = 0; i < this.tabKrabs.size(); i++){this.tabKrabs.get(i).deplacement();}
		}
		
			//image de fond
		g2.drawImage(this.imgFond1, this.xFond1, 0, null); // Fond1
		g2.drawImage(this.imgFond2, this.xFond2, 0, null); // Fond 2
		
		//image du chateau du départ
		g2.drawImage(imgMaisonSponj, 10 - this.xPos, 110, null);
		
		//image du panneau de départ
		g2.drawImage(imgDepart, 220 - this.xPos, 234, null);

		// Images des objets
		for(int i = 0; i < this.tabObjets.size(); i++){
			g2.drawImage(this.tabObjets.get(i).getImgObjet(), this.tabObjets.get(i).getX(), this.tabObjets.get(i).getY(), null);
		}	


		// Images des piéces coeur
		for(int i = 0; i < this.tabPieces.size(); i++){
			g2.drawImage(this.tabPieces.get(i).bouge(), this.tabPieces.get(i).getX(), this.tabPieces.get(i).getY(), null);
		}
	   	// Image du restau de sponjbob
		g2.drawImage(imgRestauFin, 4650 - this.xPos, 125, null);


		//image de sponjbob
		if(this.sponjbob.isVivant() == true){
			if(this.sponjbob.isSaut()){g2.drawImage(this.sponjbob.saute(), this.sponjbob.getX(), this.sponjbob.getY(), null);}
			else{g2.drawImage(this.sponjbob.marche("sponjbob", 25), this.sponjbob.getX(), this.sponjbob.getY(), null);}	
		}else{g2.drawImage(this.sponjbob.meurt(), this.sponjbob.getX(), this.sponjbob.getY(), null);}
		

		// Image de la krabs
		for(int i = 0; i < this.tabKrabs.size(); i++){
			if(this.tabKrabs.get(i).isVivant() == true){
				g2.drawImage(this.tabKrabs.get(i).marche("krabs", 40), this.tabKrabs.get(i).getX(), this.tabKrabs.get(i).getY(), null);
			}else{
				g2.drawImage(this.tabKrabs.get(i).meurt(), this.tabKrabs.get(i).getX(), this.tabKrabs.get(i).getY() + 30, null);				
			}			
		}
		// Mise à jour du score
		g2.setFont(police);
		g2.drawString(this.score.getNbrePieces() + " Coeur(s) trouvée(s) sur " + this.score.getNBRE_TOTAL_PIECES(), 460, 25);
		// Mise à jour du temps de jeu restant
		g2.drawString(this.compteARebours.getStr(), 5, 25);

		// Fin de partie
	    if(this.finDePartie() == true){
	    	Font policeFin = new Font("Arial", Font.BOLD, 50);
            g2.setFont(policeFin);
	        if(this.partieGagnee() == true){g2.drawString("Vous avez gagné le coeur de sandy ", 120, 180);}
	        else{g2.drawString("Vous avez perdu...", 120, 180);}
		}
	}

	


}

