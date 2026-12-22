
interface Handler{
    void handleRequest(int req);
    void setNext(Handler nextHandler);
}

abstract class SupportHandler implements Handler {
     protected Handler nextHandler;
     public void setNext(Handler nextHandler){
         this.nextHandler = nextHandler;
     }
}

class Advisor extends SupportHandler{
     public void handleRequest(int req){
      if (req == 1) {
          System.out.println("Handle from Advisor");
      }
         else {
             nextHandler.handleRequest(req);
         }
  }
}

class Head extends SupportHandler{
        public void handleRequest(int req){
          if (req == 2) {
          System.out.println("Handle from Head");
      }
         else {
             System.out.println("Not Posible");
         }
  }
}

public class Main {
    public static void main(String[] args) {
        Advisor ad = new Advisor();
        Head hd = new Head();

        ad.setNext(hd);
        ad.handleRequest(1);
        

    }
}
