package fr.im2ag.rmi.wordguess;

import java.io.BufferedReader;
import java.io.FileReader;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class WordGuessImpl extends UnicastRemoteObject implements WordGuess {

    private final List<String> words = new ArrayList<>();
    private final List<String> hints = new ArrayList<>();
    private String currentWord;
    private String currentHint;

    public WordGuessImpl() throws RemoteException {
        super();
        loadWords();
        chooseRandomWord();
    }

    private void loadWords() {
        try (BufferedReader wordReader = new BufferedReader(new FileReader("words.txt"));
             BufferedReader hintReader = new BufferedReader(new FileReader("indices.txt"))) {
            String wordLine;
            String hintLine;
            while ((wordLine = wordReader.readLine()) != null &&
                    (hintLine = hintReader.readLine()) != null) {
                words.add(wordLine.trim());
                hints.add(hintLine.trim());
            }
        } catch (Exception e) {
            System.err.println("[WordGuessImpl] Erreur lors du chargement des fichiers : " + e.getMessage());
        }
    }

    private void chooseRandomWord() {
        if (words.isEmpty()) {
            currentWord = "java";
            currentHint = "Langage de programmation";
            return;
        }
        int index = new Random().nextInt(words.size());
        currentWord = words.get(index);
        currentHint = hints.get(index);
        System.out.println("[WordGuess] Nouveau mot choisi : " + currentWord);
    }

    @Override
    public synchronized boolean guessWord(String word, String playerName) throws RemoteException {
        System.out.println(playerName + " propose : " + word);
        if (word.equalsIgnoreCase(currentWord)) {
            System.out.println(playerName + " a trouvé le mot !");
            chooseRandomWord(); // reset for next round
            return true;
        }
        return false;
    }

    @Override
    public synchronized String getHint(String word) throws RemoteException {
        return currentHint;
    }
}
