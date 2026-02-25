record Personal(String name, int age){
    //record class is an immutable data carrier that is final by default and all the fields are final
    public Personal{
        if(age < 18)
            throw new IllegalArgumentException("age can't be less than 18");
    }
}
//Record class reduce the boilerplate code by improving functionality
public class Person{
    public static void main(String[] args){
        Personal p1 = new Personal("vinoo",21);
        Personal p2 = new Personal("Dhanu",19);
        Personal p3 = new Personal("shjdg",20);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
    }
}