 import java.util.*;

   public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a=input.nextInt();
        int b=input.nextInt();
        int ch=input.nextInt();
        System.out.println("Enter the oprator");
        switch (ch) {
            case 1:
            System.out.println(a+b);
                break;
        
            default:
                break;
        }
    }
}
//         switch (operator) {
//             case '+':
//                 result = a+ b;
//                 System.out.println("Result: " + result);
//                 break;
//             case '-':
//                 result = a - b;
//                 System.out.println("Result: " + result);
//                 break;
//             case '*':
//                 result = a* b;
//                 System.out.println("Result: " + result);
//                 break;
//             case '/':
//                 if (num2 != 0) {
//                     result = a / b;
//                     System.out.println("Result: " + result);
//                 } else {
//                     System.out.println("Error: Division by zero!");
//                 }
//                 break;
//             default:
//                 System.out.println("Invalid operator!");
//         }

//         input.close();
//     }
// }
