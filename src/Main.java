public class Main {
    public static void main(String[] args) {
        for (int i = 1;  i < 16;  i++){
            if (i % 3 == 0 && i % 5 == 0){
                System.out.println(i + " is a FizzBuzz");
            } else if (i % 5 == 0) {
                System.out.println(i + " is a Buzz");
            } else if (i % 3 == 0) {
                System.out.println(i + " is a Fizz");
            }
            else {
                System.out.println(i);
            }
        }
    }
}
