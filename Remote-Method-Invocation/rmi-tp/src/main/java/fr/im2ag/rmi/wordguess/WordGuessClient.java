package fr.im2ag.rmi.wordguess;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class WordGuessClient {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.out.println("Usage: java WordGuessClient <NomJoueur>");
            return;
        }

        String playerName = args[0];
        Registry registry = LocateRegistry.getRegistry("localhost", 1235);
        WordGuess game = (WordGuess) registry.lookup("WordGuessGame");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenue " + playerName + " ! Jeu du mot mystère :");

        while (true) {
            System.out.println("Indice : " + game.getHint(""));
            System.out.print("Votre proposition : ");
            String attempt = scanner.nextLine();

            if (game.guessWord(attempt, playerName)) {
                System.out.println("🎉 Bravo " + playerName + " ! Vous avez trouvé le mot !");
            } else {
                System.out.println("Mauvaise réponse. Essayez encore !");
            }
        }
    }
}
