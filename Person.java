class Person{
    String name;
    int age;
    Person(){
        System.out.println("Person constructor called");
    }
}

//cretae a patrent clss claled person and child class called student without super keyword

class Student extends Person{
    int marks;
    Student(){
        System.out.println("Student constructor called");
        super();
    }
}
class SuperConstructor{
    public static void main(String[] args) {
        Student s = new Student();
    }
}