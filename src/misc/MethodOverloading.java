package misc;

public class MethodOverloading {
    static void main(String[] args) {
        add(1,2,4);
    }

    static  void add(int a , int b , int c ){
        int sum = a +b +c ;
        System.out.println(sum);
    }
    static void add(double a , double b , double c ){
        double sum = a - b ;
        System.out.println(sum
        );
    }
}
