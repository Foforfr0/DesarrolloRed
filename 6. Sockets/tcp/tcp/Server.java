package com.socket.tcp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
public class Server {
    public static void main(String[] args) {
        int puerto = 6001;
        System.out.println("Servidor escuchando en puerto "+puerto);
        try {
            ServerSocket ss = new ServerSocket(puerto);
            while (true){
                Socket ch = ss.accept();

                PrintWriter out = new PrintWriter(ch.getOutputStream(), true);
                InputStreamReader is = new InputStreamReader(ch.getInputStream());
                BufferedReader in = new BufferedReader(is);

                out.println("Dato 1");
                out.println("Dato 2");

                System.out.println(in.readLine());

                out.close();
                in.close();
                is.close();
                ch.close();
                //ss.close();
            }
        }catch(IOException e){
            throw new RuntimeException(e);
        }

    }

}
