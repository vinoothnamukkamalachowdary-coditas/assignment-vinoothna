sealed class Animal permits Dog,Cat{
    void sound(){
        System.out.println("Animal makes the sound....");
    }
}
//SUB CLASS should be either sealed,non-sealed or final to extend the sealed class
final class Dog extends Animal{
   @Override
   void sound(){
       System.out.println("Dog makes barking sound....");
   }
}
//SUB CLASS should be either sealed,non-sealed or final to extend the sealed class
non-sealed class Cat extends Animal{
   @Override
   void sound(){
       System.out.println("Cat makes meow sound....");
   }
}
//Main class
public class SealedClass{
    public static void main(String[] args) {
        Animal ob = new Dog();
        Animal ob1 = new Cat();
        ob.sound();
        ob1.sound();
    }
}