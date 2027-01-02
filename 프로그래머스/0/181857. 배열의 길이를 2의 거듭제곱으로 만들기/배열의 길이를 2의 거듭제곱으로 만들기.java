class Solution {
    public int[] solution(int[] arr) {
        
        int len = arr.length;
        for (int i=0; i<=10; i++) {
            if (len == Math.pow(2,i)) {
                return arr;
            } else {
                if (len > Math.pow(2,i)) continue;
                else {
                    len = (int)Math.pow(2,i);
                    break;
                }
            }
        }
        
        int[] result = new int[len];
        
        for (int j=0; j<arr.length; j++) {
            result[j] = arr[j];
        }
        
        return result;
    }
}