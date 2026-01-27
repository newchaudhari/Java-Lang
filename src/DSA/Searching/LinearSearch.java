package DSA.Searching;

public class LinearSearch {
    public static void main(String[] args) {
        System.out.println("Linear Search");
        int array[] = new int[10];
        addElements(array);
        printArray(array);
        int index = linearSearch(array, 0);


        System.out.println(index < 0 ? "Target element is not in an array" : "Target Element is at " + index + " index");


    }

    public static void addElements(int[] array) {

        for (int i = 0; i < array.length; i++) {
            array[i] = i * 2;
        }
    }

    public static int linearSearch(int[] array, int target) {

        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static void printArray(int[] array) {
        for (int element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}
