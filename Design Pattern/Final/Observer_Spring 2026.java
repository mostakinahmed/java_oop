import java.util.ArrayList;
import java.util.List;


interface Observer{
    void update(String msg);
}

interface Subject{
    void add(Observer o);
    void remove(Observer o);
    void notifyObservers();
    
    
}

class Students implements Observer {
    String name;
    String ID;
      Students(String name, String ID){
          this.name = name;
          this.ID = ID;
      }

    public void update(String msg){
        System.out.println("Notice For Student: "+msg);
    }
}

class Employees implements Observer {
    String name;
    String ID;
      Employees(String name, String ID){
          this.name = name;
          this.ID = ID;
      }

    public void update(String msg){
        System.out.println("Notice For Employees: "+msg);
    }
}

class NoticeSubject implements Subject{
  List<Observer> obs = new ArrayList<>();
  String notice;
    public void add(Observer o){
        obs.add(o);
    }
      public void remove(Observer o){
        obs.remove(o);
    }
    public void sendNotice(String notice){
        this.notice = notice;
        notifyObservers();
    }
      public void notifyObservers(){
        for(Observer o: obs){
            o.update(notice);
        }
    }
    
    
}


public class Main {
    public static void main(String[] args) {
        NoticeSubject n = new NoticeSubject();

         Students s1 = new Students("Mostakin","242-35-831");
         Employees e1 = new Employees("Rahim","548620001");

          n.add(s1);
          n.add(e1);

          n.sendNotice("Campus Off....");
    
        
    }
}


