import java.util.ArrayList;

class Solution {
    public int[] solution(int[] arr) {
        
        ArrayList<Integer> list = new ArrayList<>();
        
        int i = 0;
        while(i < arr.length) {
            
            if (list.size() != 0) {
                
                if (list.get(list.size()-1) == arr[i]) {
                    list.remove(list.size()-1);
                    i++;
                } else {
                    list.add(arr[i++]);
                }
                
            } else {
                list.add(arr[i++]);
            }
            
        }
        
        if (list.size() == 0) list.add(-1);
        
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}