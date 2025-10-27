package it.priori;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class MyThread extends Thread {
    Socket socket;

    public MyThread(Socket s) {
        socket = s;
    }

    public void run() {
        try {

            System.out.println("Un client si è connesso");

            // creo un modo per ascoltare e parlare
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String s = "";
            out.println("Welcome - v1.0.0");
            do {
                s = in.readLine();
                s = s.toUpperCase();
                out.println((s.equals("EXIT")) ? "" : s);
            } while (!s.equals("EXIT"));
        } catch (Exception e) {}
    }
}
