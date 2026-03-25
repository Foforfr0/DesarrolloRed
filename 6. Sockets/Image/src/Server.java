import java.net.ServerSocket;

public class Server {

    public static void main(String[] args) {
        int PORT = 6003;
        try (ServerSocket ss = new ServerSocket(PORT)) {
            System.out.println("Servidor esperando conexiones en puerto " + PORT);
            while (true) {
                String path = "C:/pokemon_images/";
                Thread t = new Thread(new ImageHandler(ss.accept(), path));
                t.start();
            }
        } catch (Exception e) {
        }
    }
}
