import java.util.Arrays;

public class sort {
    public static int[] insertionSort(int[] array) {
        for (int x=1; x<array.length; x++){
            int y=Integer.valueOf(x);
            while (y>0 && array[y-1]>array[y]){
                int a = array[y];
                array[y] = array[y-1];
                array[y-1] = a;
                y--;
            }
        }
        return array;
    }

    public static int[] mergeSort(int[] array) {
        if (array.length <= 1){
            return array;
        }
        int[] a = Arrays.copyOfRange(array,0,(array.length+1)/2);
        int[] b = Arrays.copyOfRange(array,a.length,array.length);
        return merge(mergeSort(a), mergeSort(b));
    }
    public static int[] merge(int[] a, int[] b) {
        int i = 0;
        int j = 0;
        int k = 0;
        int[] c = new int[a.length + b.length];
        while (i<a.length && j<b.length){
            if (a[i] <= b[j]){
                c[k++] = a[i++];
            } else {
                c[k++] = b[j++];
            }
        }
        while (i < a.length) {
            c[k++] = a[i++];
        }
        while (j < b.length) {
            c[k++] = b[j++];
        }
        return c;
    }
}
