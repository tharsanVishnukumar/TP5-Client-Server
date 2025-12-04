import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.ArrayList;

public class ServerClientThread extends Thread {

  private static ArrayList<ServerClientThread> clients = new ArrayList<>();

  private static void addClient(ServerClientThread client) {
    clients.add(client);
  }

  private static void removeClient(ServerClientThread client) {
    clients.remove(client);
  }

  public static void sendMessageToAll(String message) {
    for (ServerClientThread client : clients) {
      client.sendMessage(message);
    }
  }

  private Socket client;
  private int clientId;
  private BufferedReader in;
  private DataOutputStream out;

  public ServerClientThread(Socket client, int clientId) {
    this.client = client;
    this.clientId = clientId;
    addClient(this);
  }

  public void sendMessage(String message) {
    if (out == null) {
      System.err.println("Output stream not initialized");
      return;
    }
    try {
      out.writeBytes(message + "\n");
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @Override
  public void run() {
    try {
      System.out.println("Client " + clientId + " connecté");
      in = new BufferedReader(new InputStreamReader(client.getInputStream()));
      out = new DataOutputStream(client.getOutputStream());
      out.writeBytes("Bienvenue sur le serveur !\n");

      while (!client.isClosed()) {
        try {
          String message = in.readLine();
          if (message == null || message.equals("/stop")) {
            break;
          }
          System.out.println("Client " + clientId + " : " + message);
          sendMessageToAll("Client " + clientId + " : " + message);
        } catch (Exception e) {
          e.printStackTrace();
          break;
        }
      }
      if(client != null && !client.isClosed()){
        client.close();
      }
      removeClient(this);
      System.out.println("Client " + clientId + " déconnecté");
    } catch (Exception e) {
      e.printStackTrace();
    }

    super.run();
  }
}
