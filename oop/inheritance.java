package oop;
//One class inherits properties and method of another class
class Animal{
  void sound(){
    System.out.println("Animal makes sound");
  }
}
class dog extends Animal{
  void bark(){
    System.out.println("Doc barks");
  }
}
public class inheritance {
public static void main (String [] args){
  dog d = new dog();
  d.sound();
  d.bark();
}
  
}