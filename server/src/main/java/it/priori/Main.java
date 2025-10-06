package it.priori;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Hello world!");

        ServerSocket mySS = new ServerSocket(3000);
        Socket mySocket = mySS.accept(); 
        //fino a quando qualcuno non si collega si attende senza andare avanti, una volta che un client si è connesso mi rende la sua porta
        System.out.println("Un client si è connesso");

        //creo un modo per ascoltare e parlare
        BufferedReader in = new BufferedReader(new InputStreamReader(mySocket.getInputStream()));
        PrintWriter out = new PrintWriter(mySocket.getOutputStream(), true);

        String s = "";
        out.println("Welcome - v1.0.0");
        do {
            s = in.readLine();
            s = s.toUpperCase();
            out.println((s.equals("EXIT") || s.equals("FINE"))? "Thank you and goodbye!" : "Stringa trasformata: " + s);
        } while (!s.equals("EXIT") && !s.equals("FINE"));
    }
}