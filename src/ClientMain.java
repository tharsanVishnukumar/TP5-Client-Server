import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

public class ClientMain {

  public static void main(String[] args) {
    String addr = "127.0.0.1";
    int port = 8080;
    try (Socket socket = new Socket(addr, port)) {
      BufferedReader inchan = new BufferedReader(new InputStreamReader(socket.getInputStream()));
      ClientInputThread clientInputThread = new ClientInputThread(socket);

      clientInputThread.start();
      System.out.println("Connected");
      System.out.println("/stop to quit");
      while (socket.isConnected()) {
        String line = inchan.readLine();
        if (line == null) {
          break;
        }
        System.out.println(line);
      }
      System.out.println("disconnected");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
