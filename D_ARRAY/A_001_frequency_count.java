public class A_001_frequency_count {
    public static void main(String[] args) {
        System.out.println("\n frequency of element \n");

        int arr[] = {1,1,1,2,3,3,3,3,3,3,4};  // first sort the array element 
        int maxCount = 1;

        int currentCount = 1;

        int mostFrequentElement = arr[0];
         for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                currentCount++; // Same element increase count
            } else {
                currentCount = 1; // Reset count for new element
            }

            if (currentCount > maxCount) {
                maxCount = currentCount;
                mostFrequentElement = arr[i];
            }
        }

        System.out.println("Most Frequent Element: " + mostFrequentElement);
        System.out.println("Frequency: " + maxCount);
      




    }
    
}
