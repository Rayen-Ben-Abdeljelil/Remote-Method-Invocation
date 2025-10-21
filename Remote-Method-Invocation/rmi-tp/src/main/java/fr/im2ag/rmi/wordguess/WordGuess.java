package fr.im2ag.rmi.wordguess;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface WordGuess extends Remote {
    boolean guessWord(String word, String playerName) throws RemoteException;
    String getHint(String word) throws RemoteException;
}
