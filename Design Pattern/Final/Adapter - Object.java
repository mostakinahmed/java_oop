
//target
interface Payment{
    void pay(int tk);
}

//Adaptee
class Bkash{
    void payTk(int tk){
        System.out.println("Pay from Bkash: "+tk);
    }
}

//Adapter class
class BkashAdapter implements Payment{
    Bkash b;
    BkashAdapter(Bkash b){
        this.b = b;
    }

    public void pay(int tk){
        b.payTk(tk);
    }
}

class Main {
    public static void main(String[] args) {
        System.out.println("Code Running........");

        Bkash b = new Bkash();
        BkashAdapter ba = new BkashAdapter(b);
        ba.pay(500);
    }
}
