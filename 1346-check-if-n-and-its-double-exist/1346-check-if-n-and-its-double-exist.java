class Solution {
    public boolean checkIfExist(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int n = arr[i] * 2;

            if (doubleExist(n, arr, i)) {
                return true;
            }
        }

        return false;
    }

    private boolean doubleExist(int n, int arr[], int idx) {
        for (int i = 0; i < arr.length; i++) {
            if (n == arr[i] && idx != i)
                return true;
        }

        return false;
    }
}