package org.example;

import java.util.Arrays;


public class Main {
    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3, 3, 3, 3};

        int uniqueCount = removeDuplicates(nums);


        int[] result = Arrays.copyOf(nums, uniqueCount);
        System.out.println("Результат: " + Arrays.toString(result));
    }

    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int index = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[index - 1]) {
                nums[index] = nums[i];
                index++;
            }
        }


        for (int i = index; i < nums.length; i++) {
            nums[i] = 0;
        }

        return index;
    }
}