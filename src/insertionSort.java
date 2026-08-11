import java.util.Arrays;

public class insertionSort {
    public static int[] insertionSort(int[] array) {
        for (int x=1; x<array.length-1; x++){
            int y=Integer.valueOf(x);
            while (y>0 && array[y-1]>array[y]){
                int a = Integer.valueOf(array[y]);
                array[y] = Integer.valueOf(array[y-1]);
                array[y-1] = a;
                y--;
            }
        }
        return array;
    }
}
