import java.util.Arrays;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        int[] array = new int[0];
        String[] raw = new String[0];

        if (args.length > 0) {
            raw = args;
        } else {
            Scanner sc = new Scanner(System.in);
            System.out.print("Array: ");
            String string = sc.nextLine();
            sc.close();
            raw = string.split(" ");
        }

        array = new int[raw.length];
        for (int x=0; x<raw.length; x++) {
            array[x] = Integer.parseInt(raw[x]);
        }

        long start;
        long end;
        int[] sorted;

        System.out.println(Arrays.toString(array));

        start = System.nanoTime();
        sorted = sort.mergeSort(array);
        end = System.nanoTime();
        System.out.println("Merge: "+Arrays.toString(sorted)+" "+(end-start)/1_000_000.0+"ms");

        start = System.nanoTime();
        sorted = sort.insertionSort(array);
        end = System.nanoTime();
        System.out.println("Insert: "+Arrays.toString(sorted)+" "+(end-start)/1_000_000.0+"ms");
    }
}
