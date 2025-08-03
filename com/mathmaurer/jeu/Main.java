package com.mathmaurer.jeu;

import javax.swing.JFrame;

import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Main {

	
	public static Scene scene;
	
	
 
	public static void main(String[] args) {
		
		// Création de la fenetre de l'application
		JFrame fenetre = new JFrame("Jeu style Sponjbob");
		fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fenetre.setSize(700, 360);
		fenetre.setLocationRelativeTo(null);
		fenetre.setResizable(false);//fixe 
		fenetre.setAlwaysOnTop(true);//ne pas avoir la fenetre du jeu en arriere 
		
		// Instanciation de l'objet scene
		scene = new Scene();
		
		// Chargement du fichier audio
        Clip clip = null;
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(
                Main.class.getResourceAsStream("musique.wav"));
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            ((Throwable) e).printStackTrace();
        }

        // Lecture de la musique en boucle
        if (clip != null) {
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        }

        // Lecture de la musique en boucle
        clip.loop(Clip.LOOP_CONTINUOUSLY);
				
		fenetre.setContentPane(scene); // On associe la scene à la fenétre de l'application
		fenetre.setVisible(true);		
	}
}
