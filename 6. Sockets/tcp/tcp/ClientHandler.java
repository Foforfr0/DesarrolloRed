package com.socket.tcp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable{

    private Socket ch;
    PrintWriter out;
    BufferedReader in;

    public ClientHandler(Socket ch) throws IOException {
        this.ch = ch;
        out = new PrintWriter(ch.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(ch.getInputStream()));
        System.out.println("\nconrexión recibida de: "+ch.getInetAddress().getHostAddress());
    }

    @Override
    public void run() {
        try{
            out.println("Dato 1");
            out.println("Dato 2");
            System.out.println(in.readLine());
            out.close();
            in.close();
            ch.close();
        }catch (IOException e){
            System.err.println(e);
        }
    }
}
