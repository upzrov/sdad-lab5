package org.example;

public class SearchUtil {
    
    public static Student binarySearchByGrade(Student[] array, int targetGrade) {
        return binarySearchRecursive(array, 0, array.length - 1, targetGrade);
    }

    private static Student binarySearchRecursive(Student[] array, int left, int right, int targetGrade) {
        if (left > right) {
            return null;
        }
        
        int mid = left + (right - left) / 2;
        
        if (array[mid].getGrade() == targetGrade) {
            return array[mid];
        }
        
        if (array[mid].getGrade() > targetGrade) {
            return binarySearchRecursive(array, left, mid - 1, targetGrade);
        } else {
            return binarySearchRecursive(array, mid + 1, right, targetGrade);
        }
    }
}
