package JavaSpringBoot.practice;

class Human{
    
    private int age;
    private String name;

    void getName(){
        System.out.println("My name is: "+name);
    }

    void setName(String name){
        this.name = name;
    }

}

public class Encapsulation {
    public static void main(String[] args){
        Human h1 = new Human();
        // h1.age = 22;
        // h1.name = "Nishant";

        h1.setName("Nishxnt");
        h1.getName();


    }
}
