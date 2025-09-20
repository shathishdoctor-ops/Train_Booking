package IRCTC;

public class TrainBooking {
    String berth;
    String classsection;
    String date;
    int price;
    int total;
   TrainBooking(String berth, String classsection ,int price, String date)
    {
     this.berth=berth;
     this.classsection=classsection;
     this.price=price;
     this.date=date;
    }
     TrainBooking()
     {

     }


     public String  getberth()
     {
        return berth;
     }

    public void setberth(String b)
     {
         berth=b;
     }

     public String getclass()
     {
         return classsection;
     }

     public void setclass(String c)
     {
         classsection=c;
     }

     public void totalprice()
     {
         int tax=(price*5)/100;
         this.total=price+tax;
     }
      public void valuetrain()
      {
          totalprice();
          System.out.println("Berth: "+berth);
          System.out.println("Class: "+classsection);
          System.out.println("Total price: "+total);
          System.out.println("Date: "+date);
      }
}
