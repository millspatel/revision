package misc;

/*
 * Method Overloading
 * Two methods share the name add(): one takes three ints, the other three doubles.
 * Java picks which one to call from the types of the arguments.
 *
 * Input : add(1, 2, 4)   (set in the code, calls the int version)
 * Output: 7
 * Note: the double version currently prints a - b instead of a + b + c.
 */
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
