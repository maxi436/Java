/* Possible syntax:   '[0,1,2]' '0,1,2' '0 1 2'
*  Possible commands: 'exit'
*/

import java.util.Arrays;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        int[] array = new int[0];
        String[] raw = new String[0];

        long start;
        long end;
        int[] sorted;

        Scanner sc = new Scanner(System.in);

        while (true){
            if (args.length > 0) {
                raw = args;
            } else {
                System.out.print("> ");
                String string = sc.nextLine();

                if (string.equals("exit")){
                    break;
                }

                raw = string.replace(","," ").replace("[","").replace("]","").split(" ");
            }

            array = new int[raw.length];
            for (int x = 0; x < raw.length; x++) {
                array[x] = Integer.parseInt(raw[x]);
            }

            System.out.println(Arrays.toString(array)+"\n");

            start = System.nanoTime();
            sorted = sort.mergeSort(array);
            end = System.nanoTime();
            System.out.println("Merge:\t" + (end - start) / 1_000_000.0 + " ms");

            start = System.nanoTime();
            sorted = sort.insertionSort(array);
            end = System.nanoTime();
            System.out.println("Insert:\t" + (end - start) / 1_000_000.0 + " ms");
            System.out.println(Arrays.toString(sorted) + "\n");

            args = new String[0];
        }

        sc.close();
    }
}
