public class Calculator {
    public static int addNumbers(int num1, int num2){
        return num1+num2;
    }
    public static int subNumbers(int num1, int num2){
        return num1-num2;
    }

    public static void main(String[] args){
        System.out.println(addNumbers(9,2));
        System.out.println(subNumbers(9,2));
    }
}
