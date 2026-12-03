class Animal{
    String name;
    void eat(){
        System.out.println("eating...");
    }
}
class Dog extends Animal{
    Stringg name= "Tommy";
    void eat(){
        System.out.println("eating bread...");
    }
    void display(){
        System.out.println(name);
        System.out.println(super.name);
    }
}
public class Superdemo {
    public static void main(String[] args) {
        
        Dog d = new Dog();
        System.out.println(d.name);

    
}
