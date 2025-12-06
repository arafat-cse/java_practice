package oop;
// same method behaves differently depending on the object
class shape{
  void draw(){
    System.out.println("Drawing shape");
  }
}
class circle extends shape{
  void draw(){
    System.out.println("Drawing circle");
  }
}

public class polymorphism {

  public static void main(String[] arge){
    shape s = new shape();
    s.draw();
  }
}