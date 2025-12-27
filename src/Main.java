import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Scanner;

 public class Main{
     public static int[][] table = new int[4][4];
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean is_valid = false;
        while (!is_valid)
        {
            is_valid = true;
            System.out.print("Enter numbers: ");
            String input =  sc.nextLine();


            if (input.length() != 31) {
                System.out.println("Invalid length");
                is_valid = false;
                continue;
            }

            String[] nums = input.split("-");

            for (int i = 1; i < 16; i++)
            {
                if (is_valid && !(nums[i].equals("1") || nums[i].equals("2") || nums[i].equals("3") || nums[i].equals("4")))
                {
                    System.out.println("Invalid numbers");
                    is_valid = false;
                }
            }

            if  (!is_valid)
                continue;

            int index = 0;
            for (int i = 0; i < 4; i++)
                for (int j = 0; j < 4; j++)
                {
                    table[i][j] = Integer.parseInt(nums[index]);
                    index++;
                }

            boolean is_won = true;
            for (int i = 0; i < 4; i++)
                for (int j = 0; j < 4; j++)
                {
                    if (!is_won)
                        break;
                    is_won = check(i, j);
                    if (!is_won)
                        System.out.println("You lost because of 1st/2nd condition " + i + ":" + j);
                }

            for (int i = 0; i < 4; i+=2)
                for (int j = 0; j < 4; j+=2) {
                    if (!is_won)
                        break;
                    is_won = check_2d(i, j);
                    if (!is_won)
                        System.out.println("You lost because of 3rd condition");
                }

            if(is_won)
                System.out.println("You won!");
        }
    }

     public static boolean check(int sotoon, int satr)
     {
        for (int i = 0; i < 4; i++)
            if (i != sotoon && table[i][satr] == table[sotoon][satr])
                return false;

        for (int j = 0; j < 4; j++)
            if (j != satr && table[sotoon][j] ==  table[sotoon][satr])
                return false;

        return true;
     }

     public static boolean check_2d(int min_i, int min_j)
     {
         ArrayList<Integer> table_2d = new ArrayList<>();

         for (int i = min_i; i < min_i+2; i++)
             for (int j = min_j; j < min_j+2; j++)
                 table_2d.add(table[i][j]);

         if (!(table_2d.contains(1) &&  table_2d.contains(2) && table_2d.contains(3) && table_2d.contains(4)))
             return false;

         return true;
     }
 }