class Animal{
    String name="Animal name" ;
    void sound(){
        System.out.println("Animal makes sound");
    }
}
class Dog extends Animal{
    String name= "Tommy";
    void sound(){
        System.out.println("Dog barks");
    }
    void display(){
        System.out.println(name);
        sound();
        System.out.println(super.name);
        super.sound();
    }
}
class SuperDemo {
    public static void main(String[] args) {
        
        Dog d = new Dog();
        d.display();
    }  
}
