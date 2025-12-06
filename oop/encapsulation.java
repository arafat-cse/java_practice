package oop;
// Protect data using private variable and public method
import java.util.Scanner;

class person{
  private String name;
  void setName(String n){
    name = n;
  }
  String getName(){
    return name;
  }
}
public class encapsulation {
  public static void main (String[] args){
    person p = new person();
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Your name: ");
    String inputName = sc.nextLine();

    p.setName(inputName);
    System.out.println("Get Name: " + p.getName());
  }
}
