class A{
    void show(){
        System.out.println("in a Show");
    }
}

public class anonymousInnerClass {
    public static void main(String[] args){
        A obj = new A(){
            void show(){
                System.out.println("in new show");
            }
        };
        obj.show();
    }    
}
