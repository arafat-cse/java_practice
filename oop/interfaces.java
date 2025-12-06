package oop;
// a contract class must implement its methods
interface Animal{
  void eat();
}
class dog implements Animal{
  public void eat(){
    System.out.println("Dog eats");
  }
}
public class interfaces {
  public static void main(String [] args){
    dog d = new dog();
    d.eat();
  }
}
