package Array;

public class Exercise {

    // sort array Method
    static int[] sortarray(int[] num){
        for(int i = 0; i < num.length - 1; i++){
            for(int j = 0; j < num.length - i - 1; j++){
                if(num[j] > num[j+1]){
                    int temp = num[j];
                    num[j] = num[j+1];
                    num[j+1] = temp;
                }
            }
        }
        return num;
    }
    // search element Method
    static int searchElement(int[] num, int numsearch){
        for(int i = 0; i < num.length; i++){
            if(num[i] == numsearch){
                return i;
            }
        }
        return -1;
    }

    // reverse method
    static int[] reverseArray(int[] num){
        int start = 0;
        int end = num.length - 1;

        while(start < end){
            int temp = num[start];
            num[start] = num[end];
            num[end] = temp;

            start++;
            end--;
        }
        return num;
    }

    public static void main(String[] args) {
        int[] number = {55, 33, 21, 35, 77, 94, 11};

        // Sort array
        number = sortarray(number);
        System.out.println("Sorted: ");
        for(int n : number){
            System.out.print(n + " ");
        }
        System.out.println();
        // Search
        int searchValue = 77;
        int result = searchElement(number, searchValue);
        System.out.println("\nSearch Element: ");

        if(result != -1){
            System.out.println("Element " + searchValue + " found at index: " + result);
        } else {
            System.out.println("Element " + searchValue + " not found.");
        }
        // Reverse
        number = reverseArray(number);
        System.out.println("\nReversed:");
        for(int n : number){
            System.out.print(n + " ");
        }
    }
}