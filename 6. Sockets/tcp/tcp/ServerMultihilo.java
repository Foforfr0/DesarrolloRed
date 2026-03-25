package com.socket.tcp;

import java.io.IOException;
import java.net.ServerSocket;

public class ServerMultihilo {


    public static void main(String[] args) {
        int puerto = 6001;
        System.out.println("Servidor escuchando en puerto "+puerto);
        try {
            ServerSocket ss = new ServerSocket(puerto);
            while (true){
                ClientHandler ch = new ClientHandler(ss.accept());
                Thread th = new Thread(ch);
                th.start();
            }
        }catch(IOException e){
            throw new RuntimeException(e);
        }

    }

}
