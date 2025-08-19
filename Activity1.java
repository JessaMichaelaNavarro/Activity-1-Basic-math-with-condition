public class Activity1{
  public static void main(String[] args) {
    
        double num1 = 10;   // first number
        double num2 = 5;    // second number
        char op = '+';   // operator (+, -, *, /)
        double result;

        switch (op) {
           //Adding numbers
            case '+':
                result = num1 + num2;
                break;
           //Subtracting numbers 
            case '-':
                result = num1 - num2;
                break;
           //Multipling numbers      
            case '*':
                result = num1 * num2;
                break;
           //Dividing numbers 
            case '/':
                result = num1 / num2;
                break;
            default:
                System.out.println("Invalid operator.");
                return;
        }
        //Prints the sum
        System.out.println("The result is: " + result);
    }
}