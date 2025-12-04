import java.net.*;

public class ServerMain {

  public static void main(String[] args) {
    ServerSocket serv = null;
    try {
      int port = 8080;
      serv = new ServerSocket(port);
      System.out.println("Listen on port " + port);
      int clientId = 0;
      while (true) {
        Socket client = serv.accept();
        System.out.println("New client connected");
        ServerClientThread cl = new ServerClientThread(client, clientId);
        cl.start();
        clientId++;
      }
    } catch (Exception e) {
      e.printStackTrace();

    } finally {
      try {
        if (serv != null) {
          serv.close();
        }
      } catch (Exception e) {
        e.printStackTrace();
      }
    }
  }
}
