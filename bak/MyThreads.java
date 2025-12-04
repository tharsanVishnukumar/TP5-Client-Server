public class MyThreads  extends Thread{
  @Override
  public void run() {
    for (int i = 0; i < 50_000; i++) {
      System.out.println(super.getName()+"| "+i);
    }
    super.run();
  }
}
