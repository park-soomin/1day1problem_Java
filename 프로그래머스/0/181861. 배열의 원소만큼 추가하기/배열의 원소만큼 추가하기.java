class Solution {
    public int[] solution(int[] arr) {

        int arrLen = arr.length;
        int len = 0;
        for (int i=0; i<arrLen; i++) {
            len += arr[i];
        }
        
        int[] result = new int[len];
        
        int n = 0;
        int k = 0;
        while (n < len) {
            for (int j=0; j<arr[k]; j++) {
                result[n++] = arr[k];
            }
            k++;
        }
        
        return result;
        
    }
}