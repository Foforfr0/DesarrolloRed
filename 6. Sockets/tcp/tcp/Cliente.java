package com.socket.tcp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {

    public static void main(String[] args) {
        String ipServidor = "localhost";
        int puerto = 6001;
        try{
            Socket cs = new Socket(ipServidor, puerto);

            PrintWriter out = new PrintWriter(cs.getOutputStream(), true);
            InputStreamReader is = new InputStreamReader(cs.getInputStream());
            BufferedReader in = new BufferedReader(is);

            System.out.println(in.readLine());
            System.out.println(in.readLine());

            out.println("Confirmo de recibido");

            out.close();
            in.close();
            is.close();
            cs.close();

        }catch (IOException e){
            System.err.println(e.getMessage());
        }
    }
}
