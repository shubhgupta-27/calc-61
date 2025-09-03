
import java.util.Scanner;;

public class calc{
    // public static int sum(int a, int b) {
    //     int sum = a+b;
    //     return sum;
    // }
    
    // public static int sub(int a, int b) {
    //     int sub = a-b;
    //     return sub;
    // }
    
    // public static int mul(int a, int b) {
    //     int mul = a*b;
    //     return mul;
    // }
    
    // public static int div(int a, int b) {
    //     int div= a+b;
    //     return div;
    // }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        char op = sc.next().charAt(0);
         double result;

        switch (op) {
            case '+':
                result = a + b;
                System.out.println("Result = " + result);
                break;
            case '-':
                
                result = a - b;
                System.out.println("Result = " + result);
                break;
            case '*':
                result = a - b;
                System.out.println("Result = " + result);
                break;
            
                case '/':
                    if (b != 0){
                        System.out.println("Not divided by zero");
                    }
                    else{
                        result = a / b;
                        System.out.println("Result = " + result);
                        break;

                    }                  
            default:
                break;
        }

    }

     


}


    

