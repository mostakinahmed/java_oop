// Online Java Compiler (Editor)
// Write and run Java online using this editor.
interface Prototype {
    Prototype clone();
}

class Address{
     String city;
     Address(String city){
         this.city = city;
    }
}

class Student implements Prototype{
    String name;
    String ID;
    Address address;

    Student( String name, String ID, Address address){
        this.name = name;
        this.ID  = ID;
        this.address = address;
    }

    public void display(){
         System.out.println("Name: "+name);
         System.out.println("ID: "+ID);
         System.out.println("Address: "+address.city);
    }

    public Student clone(){
        Address NewAddress = new Address(address.city);
        return new Student(name, ID, NewAddress);
    }
    
}

class Main {
    public static void main(String[] args) {

        Address address = new  Address("Rajshahi");
        Student prototype = new Student("Mostakin Ahmed", "242-35-831", address);

        Student s1 = prototype.clone();
        prototype.address.city = "Dhaka";
        Student s2 = prototype.clone();
        
        s1.display();
        System.out.println("\n");
        s2.display();

        //chk adress - inner class
        if (s1.address.equals(s2.address)) {
            System.out.println("true");
        }
        else {
             System.out.println("False");
        }

        //chk clone obj
         if (s1.equals(s2)) {
            System.out.println("true");
        }
        else {
             System.out.println("False");
        }
    }
}
