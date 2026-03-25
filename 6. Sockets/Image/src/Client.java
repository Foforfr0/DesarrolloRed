import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws IOException {
        String SERVER_IP = "localhost";
        int SERVER_PORT = 6003;

        Scanner scan = new Scanner(System.in);
        while (true) {
            System.out.println("> Escriba pokemon para descargar (exit, para salir)");
            System.out.print("> ");
            String userInput = scan.nextLine();
            if (userInput.toLowerCase().trim().equals("exit"))
                break;
            Socket s = new Socket(SERVER_IP, SERVER_PORT);

            DataOutputStream dos = new DataOutputStream(s.getOutputStream());
            DataInputStream in = new DataInputStream(s.getInputStream());

            dos.writeUTF(userInput.toLowerCase().trim());

            String fileName = in.readUTF();
            long fileLength = in.readLong();

            System.out.println("Recibiendo imagen");

            FileOutputStream fout = new FileOutputStream(fileName);
            byte[] buffer = new byte[1024];
            int bytesRead;
            long totalBytesRead = 0;

            while (totalBytesRead < fileLength) {
                int remain = (int) Math.min(buffer.length, fileLength - totalBytesRead);
                bytesRead = in.read(buffer, 0, remain);
                fout.write(buffer, 0, bytesRead);
                totalBytesRead += bytesRead;
            }
            System.out.println("Transmision completa.");
            fout.close();
            s.close();
        }
        scan.close();
    }
}
