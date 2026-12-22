
interface Handler{
    void handleLeave(String emp);
    void setNext(Handler nextHandler);
}

abstract class SupportHandler implements Handler {
     protected Handler nextHandler;
     public void setNext(Handler nextHandler){
         this.nextHandler = nextHandler;
     }
    
}

class Head extends SupportHandler{
    
        public void recommends(String emp){       
             System.out.println("Head Recommends....:"+emp);
         }

        public void handleLeave(String emp){       
             recommends(emp);
             nextHandler.handleLeave(emp);
         }
}

class Dean extends SupportHandler{

        public void approves(String emp){       
             System.out.println("Dean approves....:"+emp);
         }

        public void handleLeave(String emp){       
             approves(emp);
             nextHandler.handleLeave(emp);
         }
}

class HR extends SupportHandler{
      
        
      public void processes(String emp){       
             System.out.println("HR Process Leave for....:"+emp);
         }

        public void handleLeave(String emp){       
             processes(emp);
         }
       
}



public class Main {
    public static void main(String[] args) {
        Handler head = new Head();
        Handler dean = new Dean();
        Handler hr = new HR();

        head.setNext(dean);
        dean.setNext(hr);

        head.handleLeave("Mostakin Ahmed");
        

    }
}
