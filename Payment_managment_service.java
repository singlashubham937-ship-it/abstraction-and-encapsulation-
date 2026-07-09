public class Payment_managment_service {
    abstract static class payment{
        abstract void pay();
    }
    static class credit_card extends payment{
        void pay(){
            System.out.println("payment using credit card");
        }
    }
    static class upi extends payment{
        void pay(){
            System.out.println("payment using upi payment");
        }
    }

    public static void main(String[] args){
        payment p1=new credit_card();
        payment p2=new upi();
        p1.pay();
        p2.pay();
    }
}
