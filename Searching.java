public class Searching {

    // Non-recursive (Iterative) Linear Search
    public static int linearSearch(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key)
                return i; // return index
        }
        return -1;
    }

    // Recursive Linear Search
    public static int recursiveSearch(int arr[], int key, int index) {
        if (index >= arr.length)
            return -1;

        if (arr[index] == key)
            return index;

        return recursiveSearch(arr, key, index + 1);
    }

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};
        int key = 30;

        // Non-recursive search
        int result1 = linearSearch(arr, key);
        if (result1 != -1)
            System.out.println("Non-Recursive: Element found at index " + result1);
        else
            System.out.println("Non-Recursive: Element not found");

        // Recursive search
        int result2 = recursiveSearch(arr, key, 0);
        if (result2 != -1)
            System.out.println("Recursive: Element found at index " + result2);
        else
            System.out.println("Recursive: Element not found");
    }
}
