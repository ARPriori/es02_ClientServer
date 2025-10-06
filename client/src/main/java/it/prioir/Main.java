package it.prioir;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws UnknownHostException, IOException {
        System.out.println("Hello world!");

        Scanner scanner = new Scanner(System.in);
        String ip = "";
        int port = 0;

        System.out.println("Inserire indirizzo IP del server: ");
        ip = scanner.nextLine();
        System.out.println("Inserire porta del server: ");
        port = Integer.parseInt(scanner.nextLine());
        Socket s = new Socket(ip,port);
        System.out.println("connesso");

        //creo un modo per ascoltare e parlare
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        String sentString = "";
        String version = in.readLine();
        System.out.println("\n" + version);
        do {
            System.out.println("Inserire stringa da trasformare: ");
            String string = scanner.nextLine();
            sentString = string.toUpperCase();
            out.println(string);
            string = in.readLine();
            System.out.println(string);    
        } while (!sentString.equals("EXIT") && !sentString.equals("FINE"));        

        scanner.close();
    }
}