import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ClientInputThread extends Thread {

  private Socket socket;

  ClientInputThread(Socket socket) {
    this.socket = socket;
  }

  @Override
  public void run() {
    Scanner scanner = new Scanner(System.in);
    try {
      var outchan = new DataOutputStream(socket.getOutputStream());

      System.out.println("Saisir le message:");
      while (socket.isConnected()) {
        String message = scanner.nextLine();
        if(socket.isClosed()){
          break;
        }
        outchan.writeBytes(message + "\n");
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    scanner.close();
    super.run();
  }
}
