import java.util.Scanner;

public class Assignment2_Java_Template {
   
   // Determines whether a number is magic and returns the number of steps
   // required to reduce it to 1, or a negative number if it is not magic.
   public static int IsMagic(int num, int max_iterations) {
      int steps = 0;
      while (num != 1 && steps < max_iterations) {
         if (num % 2 == 0) {
            num /= 2;
         } else {
            num = num * 3 + 1;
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
      for (int i = start; i <= stop; i++) {
         int steps = IsMagic(i, max_iterations);
         if (steps < 0) {
            return steps;
         } else if (steps > max_steps) {
            max_steps = steps;
         }
      }
      return max_steps;
   }

   public static void main(String[] args) {
      int start = 5;
      int stop = 20;
      int max_iterations = 500;
      
      int result = TestRange(start, stop, max_iterations);
      System.out.println(result);
   }
}