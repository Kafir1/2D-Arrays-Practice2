import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("TASK 1");
        int[] nums1 = {4, 7, 9, 2, 5, 8, 1, 6};
        System.out.print("Values at indices 0, 2, 4, and 6: ");
        for (int i = 0; i < nums1.length; i++) {
            if (i % 2 == 0)
                System.out.print(nums1[i] + " ");
        }
        System.out.println();

        System.out.println();
        System.out.println("TASK 2");
        int[] nums2 = {4, -12, 0, 27, 89, -5, 103, 42, -91, 16};
        int sum = 0;
        System.out.print("Array: ");
        for (int num : nums2) {
            System.out.print(num + " ");
            if (num > 0)
                sum += num;
        }
        System.out.println();
        System.out.println("Sum of values greater than zero: " + sum);

//        System.out.println();
//        System.out.println("TASK 3");
//        System.out.print("Enter 8 integers: ");
//        int[] nums3 = new int[8];
//        int count = 0;
//        for (int i = 0; i < nums3.length; i++) {
//            nums3[i] = inp.nextInt();
//            if (10 <= nums3[i] && nums3[i] <= 20)
//                count++;
//        }
//        System.out.println("Count: " + count);

        System.out.println();
        System.out.println("TASK 4");
        int[] nums4 = {8, 3, 5, 3, 9, 2, 6};
        int min = nums4[0];
        int minind = 0;
        System.out.print("Array: ");
        for (int i = 0; i < nums4.length; i++) {
            System.out.print(nums4[i] + " ");
            if (nums4[i] < min) {
                min = nums4[i];
                minind = i;

            }
        }
        System.out.println();
        System.out.println("Min: " + min + ", Index: " + minind);

        System.out.println();
        System.out.println("TASK 5");
        int[] nums5 = {23, -15, 0, 48, -9};
        System.out.print("Original: ");
        for (int i = 0; i < nums5.length; i++) {
            System.out.print(nums5[i] + " ");
            nums5[i] += 5;
        }
        System.out.println();
        System.out.print("Updated: ");
        for (int num : nums5)
            System.out.print(num + " ");
        System.out.println();

        System.out.println();
        System.out.println("TASK 6");
        int[] nums6 = {19, -31, 4, 72, -8, 0, 56, -14};
        int count2 = 0;
        System.out.print("Array: ");
        for (int i = 0; i < nums6.length; i++) {
            System.out.print(nums6[i] + " ");
            if (i != 0 && nums6[i] > nums6[0])
                count2++;
        }
        System.out.println();
        System.out.println("Count: " + count2);

        System.out.println();
        System.out.println("TASK 7");
        int[] nums7 = {33, -18, 7, 0, -64, 91, 12, -25};
        int len = 0;
        System.out.print("Array: ");
        for (int i = 0; i < nums7.length; i++) {
            System.out.print(nums7[i] + " ");
            if (nums7[i] % 2 == 0)
                len++;
        }
        System.out.println();
        int[] copyEven = new int[len];
        int ind = 0;
        System.out.print("Even values: ");
        for (int i = 0; i < nums7.length; i++) {
            if (nums7[i] % 2 == 0) {
                copyEven[ind] = nums7[i];
                System.out.print(copyEven[ind] + " ");
                ind++;
            }
        }
        System.out.println();

//        System.out.println();
//        System.out.println("TASK 8");
//        int[] temps = new int[7];
//        System.out.print("Enter 7 daily temperatures: ");
//        double avg = 0;
//        for (int i = 0; i < temps.length; i++) {
//            temps[i] = inp.nextInt();
//            avg += temps[i] / 7;
//        }
//        int above = 0;
//        for (int day : temps) {
//            if (day > avg)
//                above++;
//        }
//        System.out.println("Average: " + avg + "; above: " + above);

        System.out.println();
        System.out.println("TASK 9");
        int[][] matrix = {
                {11, -29, 64},
                {0, -3, 82}
        };
        System.out.println("Matrix: ");
        for (int[] array : matrix){
            for (int num : array)
                System.out.print(num + " ");
            System.out.println();
        }

        System.out.println();
        System.out.println("TASK 10");
        int[][] zeroM = {
                {45, 0, -17},
                {0, 88, -6},
                {0, 29, -53}
        };
        int zeros = 0;
        System.out.println("Matrix: ");
        for (int[] array : zeroM){
            for (int num : array) {
                System.out.print(num + " ");
                if (num == 0)
                    zeros++;
            }
            System.out.println();
        }
        System.out.println("Zeros: " + zeros);
        
    }
}