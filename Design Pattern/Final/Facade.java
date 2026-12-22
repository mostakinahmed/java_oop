

 class LightSystem{
    public void off() {
        System.out.println("Light Off....");
    }
}

  class ACSystem{
     public void off() {
        System.out.println("Ac Off....");
    }
}

 class CameraSystem{
     public void on() {
        System.out.println("Camera On....");
    }
}

//Facade Class
 class LeaveHome {
     private LightSystem light;
     private ACSystem ac;
     private CameraSystem cam;
     
    public LeaveHome( LightSystem light, ACSystem ac , CameraSystem cam) {
        this.cam =cam;
        this.light = light;
        this.ac = ac; 
    }
     
    public void leaveHome() {
        light.off();
        ac.off();
        cam.on();
    }
}

public class Main {
    public static void main(String[] args) {
       LeaveHome home = new LeaveHome(new LightSystem(), new ACSystem(),new CameraSystem());
        
       home.leaveHome();
    }
}
