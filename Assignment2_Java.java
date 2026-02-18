import java.util.Scanner;

public class Assignment2_Java {
   
   // Determines whether a number is magic and returns the number of steps
   // required to reduce it to 1, or a negative number if it is not magic.
   public static int IsMagic(int num, int max_iterations) {
      int steps = 0;
      boolean ensure = false;
      while ((num != 1 && steps < max_iterations) || ensure == true) {
         if (num == 1){
            ensure = true;
         } else {
            if (num % 2 == 0) {
               num /= 2;
               System.out.println(num + " div 2");
            } else {
               num = num * 3 + 1;
               System.out.println(num + " plus 1");
            }
         }
         steps++;
      }
      return (num == 1) ? steps : -1 * num;
   }

   // Searches for magic numbers in the range [start, stop]. Returns the number
   // of steps required to reduce the last number in the range to 1 if all
   // numbers in the range are magic, or a negative number if a non-magic
   // number is found.
   public static int TestRange(int start, int stop, int max_iterations) {
      int max_steps = 0;
      int big_steps = 0;
      for (int i = start; i <= stop; i++) {
         int steps = IsMagic(i, max_iterations);
         if (i == start){
            big_steps = steps;
         }
         if (steps < 0) {
            return steps;
         } else if (steps > max_steps) {
            max_steps = steps;
         }
      }
      return big_steps;
   }

   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
   
      System.out.print("Enter the lower bound of the range: ");
      int start = scanner.nextInt();
   
      System.out.print("Enter the upper bound of the range: ");
      int stop = scanner.nextInt();
   
      System.out.println("Enter the maximum number of iterations: ");
      int max_iterations = 500;
   
      int result = TestRange(start, stop, max_iterations);
      if (result < 0) {
         System.out.println("Found non-magic number: " + (-1 * result));
      } else {
         System.out.println("All numbers in range are magic. " +
                               "Steps to reduce last number to 1: " +
                               result);
      }
   }
}