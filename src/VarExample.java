import java.util.ArrayList;

class VarExample{
    //var can't be used with method as return type or in method parameter
    void showdetails(){
        System.out.println("The details of the person is:");
    }
    public static void main(String[] args) {
        //var should be initalized
        var name = "Vinoothna";
        var id = 123;
        var age = 21;
        var salary = 25000.00;
        //var can't be used with generic types but can be used to create list without generic types mentioned
        var list = new ArrayList<String>();
        list.add("Trushika");
        list.add("Vinoothna");
        list.add("Dipthi");
        System.out.println("The list is:" + list);
        VarExample obj = new VarExample();
        obj.showdetails();
        System.out.println(name);
        System.out.println(id);
        System.out.println(age);
        System.out.println(salary);
    }
}