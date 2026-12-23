import java.util.ArrayList;
import java.util.List;

interface Channel {
    void subscribe(Observer o);
     void unsubscribe(Observer o);
     void notifySubscriber(String msg);
    
    
}

interface Observer {
    void update(String msg);
    
}


//concrete Observer
class Subscriber implements Observer {
    String name;
    Subscriber(String name){
        this.name = name;
    }

      public void update(String msg){
          System.out.println("Name: "+name+" messagge: "+msg);
      }
}

//concrete subs
class YoutubeChannel implements Channel {
     List<Observer> observer = new ArrayList<>();
     String name;
    
    YoutubeChannel(String msg){
        this.name = name;
    }
    
     public void subscribe(Observer o){
         observer.add(o);
         
     }
     public void unsubscribe(Observer o){
         observer.remove(o);
         
     }
     public void notifySubscriber(String msg){
         for (Observer o : observer) {
             o.update(msg);
             
         }
     }
}

public class Main {
    public static void main(String[] args) {
        YoutubeChannel y = new YoutubeChannel("Nature");

         Subscriber s1 = new Subscriber("Mostakin");
         Subscriber s2 = new Subscriber("Rahim");
         Subscriber s3 = new Subscriber("Karim");

          y.subscribe(s1);
          y.subscribe(s2);
         

          y.notifySubscriber("50% Discount....");
        
    }
}


