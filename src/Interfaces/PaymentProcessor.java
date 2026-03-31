package Interfaces;

public interface PaymentProcessor{
    String currency = "Usd";
   default void pay(double money){
       System.out.println("default");
   }

}

