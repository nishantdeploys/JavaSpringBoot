class Calculator{
    public int Add(){
        System.out.println("Adding");
        return 0;
    }
}


public class ClassAndObject {
    public static void main(String[] args){
        // int num1 = 4;
        // int num2 = 5;

        Calculator calculator = new Calculator();
        calculator.Add();
    }
}
