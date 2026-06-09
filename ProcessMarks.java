import java.util.Arrays;

public class ProcessMarks {
    public static void main(String[] args) {
        int[] marks = Marks.getMarks();
       
        /*Display the maximum and minimum marks. */
        System.out.println("\nThe Maximum Mark is: " + max(marks) + " and the Minimum Mark is: " + min(marks));
        /*Display the difference between the max and min marks (Range) */
        System.out.println("\nThe Range (difference) of all Marks is: " + range(marks));
        /*Display the Mean result */
        System.out.println("\nThe Mean (average) Mark is: " + mean(marks));
        /*Display the Median result */
        System.out.println("\nThe Median (middle) Mark is: " + median(marks));
        /*Display the Mode result */
        System.out.println("\nThe Mode (most common) Mark is: " + mode(marks));
        /*Display the grade corresponding to each mark in the array, 30 results per line. */
        System.out.println("\nThe list of all Grades: ");
        char[] results = grades(marks);
        for (int i = 0; i < results.length; i++) {
            System.out.print(results[i] + " ");
            if ((i + 1) % 30 == 0) {
                System.out.println();
            }
        }
        /*Display the Distribution of all grades */
        System.out.println("\n\nThe Distribution of all Grades is: ");
        int[] gradeDistn = gradeDistn(results);
        for (int i = 0; i < gradeDistn.length; i++) {
            System.out.println(GRADES[i] + ": " + gradeDistn[i]);
        }
        System.out.println();
    }
    /*Declare conastant arrays for the grades and the mark boundaries so they can be altered later if required */
    public static final char[] GRADES = {'A', 'B', 'C', 'D', 'E', 'F'};

    public static final int[] BOUNDARY = {90, 75, 60, 50, 45};
    /*MAX method, iterate through the array of marks comparing each to the last max */
    public static int max(int[] array) {
        int max = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        } return max;
    }
    /*MIN method, iterate through the array of marks comparing each to the last min */
    public static int min(int[] array) {
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        } return min;
    }    
    /*RANGE method, calculate difference between max and min */
    public static int range(int[] array) {
        int range = max(array) - min(array);
        return range;
    }
    /*MEAN method, calculates the sum of all marks in array then divides by the number of marks in the array */
    public static int mean(int[] array) {
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        int mean = sum / array.length;
        return mean;
    }
    /*MEDIAN method, finds the middle value of the marks array */
    public static double median(int[] array) {
        int[] sortedArray = array.clone(); /*creates a copy of marks array so as to leave original intact */
        Arrays.sort(sortedArray); /*sort the copied array */
        int length = sortedArray.length;        
        if (length % 2 != 0) { /*test if odd */
            /*if odd, the middle value will be the (number of marks + 1) divided by 2. We don't add the 1 here 
             * as we want the value at the middle index.
            */
            return sortedArray[length / 2]; 
        } else {
            /*the length is even, middle value is the sum of the two values nearest the middle divided by 2
             * again we have taken into account indexing to get the value at the median index
             */
            int middle1 = sortedArray[length / 2 - 1];
            int middle2 = sortedArray[length /2];
            return (middle1 + middle2) / 2.0;
        }
    }
    /*MODE method to find the most common mark */
    public static int mode(int[] array) {
        int[] sortedArray = array.clone();/*creates a copy of marks array so as to leave original intact */
        Arrays.sort(sortedArray);/*sort the copied array */
        int maxCount = 0, mode = 0, count;
        /*compare each value in the sorted array to every other value, counting the totals with each iteration of inner loop */
        for (int i = 0; i < sortedArray.length; i++) {
            count = 0; /*reset the count to zero for the next iteration of inner loop */
            for (int j = 0; j < sortedArray.length; j++) {
                if (sortedArray[i] == sortedArray[j]) {
                    count++;
                }
            }
            /*update the mode */
            if (count > maxCount) {
                mode = sortedArray[i];
                maxCount = count;
            }
        }
        return mode;
    }
    /*GRADES method, returns an array of each grade according to the mark achieved, based off the 
    grade boundaries supplied */
    public static char[] grades(int[] array) {
                
        char[] results = new char[array.length]; /*declare a new array to store grades in */
        
        for (int i = 0; i < array.length; i++) {
            results[i] = GRADES[5]; /*default the grade to F */
            for (int j = 0; j < BOUNDARY.length; j++) {
                if (array[i] >= BOUNDARY[j]) { /*test if the mark achieved meets the boundary condition, if not, keep testing each mark */
                    results[i] = GRADES[j]; /*update the results array */
                    break;
                }
            }
        } 
        return results;
    }
    /* GRADE Distribution method, returns a count of each grade achieved */
    public static int[] gradeDistn(char[] grades) {
        int[] gradeDistn = new int[GRADES.length]; /*declare new array to store results */
        
        for (int i = 0; i < GRADES.length; i++) {
            int count = 0;
            for (int j = 0; j < grades.length; j++) {
                if (GRADES[i] == grades[j]) { /*test if the the array of possible grades matches the achieved grade */
                    count++; /*if a match, update the count of each grade occurence */
                }
            }
            gradeDistn[i] = count;
        }
        return gradeDistn;
    }
}
