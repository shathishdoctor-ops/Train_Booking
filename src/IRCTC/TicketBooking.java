package IRCTC;

public class TicketBooking {
    String name;
    String source;
    String destination;
    int age;
    int noOfBooking;

 TicketBooking(String name, String source, String destination,int age)
 {
     this.name=name;
     this.source=source;
     this.destination=destination;
     this.age=age;
     this.noOfBooking=noOfBooking;
 }

 TicketBooking()
 {

 }
 public String getName()
        {
         return name;
        }

 public void setname(String n1)
 {
     name=n1;
 }

 public String getSource()
 {
     return source;
 }

 public void setSource(String s)
 {
     source=s;
 }

 public void value()
 {
     System.out.println("--------Booking Confirmed----------");
     System.out.println("Name: "+name);
     System.out.println("Source: "+source);
     System.out.println("Destination: "+destination);
     System.out.println("Age: "+age);
     //System.out.println("No of Booking: "+noOfBooking);
 }
    }


