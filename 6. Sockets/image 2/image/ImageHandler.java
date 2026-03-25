package com.socket.image;

import java.io.*;
import java.net.Socket;

public class ImageHandler implements Runnable{
    private final Socket ch;
    private final String imagePath;
    private DataOutputStream out;
    private BufferedInputStream bis;
    private DataInputStream in;
    private String fileName;

    public ImageHandler(Socket ch, String imagePath) throws IOException {
        this.ch = ch;
        this.imagePath = imagePath;
        out = new DataOutputStream(ch.getOutputStream());
        in = new DataInputStream(ch.getInputStream());
        System.out.println("Cliente conectado desde " + ch.getInetAddress().getHostAddress());
    }

    @Override
    public void run() {
        try {
            fileName = in.readUTF()+".jpg";
            File file = new File(imagePath+fileName);
            bis = new BufferedInputStream(new FileInputStream(file));

            out.writeUTF(fileName);
            out.writeLong(file.length());
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = bis.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            System.out.println("Trasmision de imagen completa.");
            ch.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
