// import java.util.*;

@FunctionalInterface
interface calculate{
    int calc(int x,int y);
}
public class Calculator {
    public static void main(String[] args){
        calculate add = (int x, int y) -> x + y;
        calculate sub = (int x, int y) -> x - y;
        calculate mul = (int x, int y) -> x * y;

        System.out.println(add.calc(4,5));
        System.out.println(sub.calc(10, 3));
        System.out.println(mul.calc(3, 3));
    }    
}
