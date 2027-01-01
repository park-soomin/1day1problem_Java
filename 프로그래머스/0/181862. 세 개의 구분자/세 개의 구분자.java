class Solution {
    public String[] solution(String myStr) {
        
        myStr = myStr.replace("a"," ").replace("b"," ").replace("c"," ").trim();
        
        if (myStr.isEmpty()) {
            return new String[]{"EMPTY"};
        }
        
        return myStr.split(" +");
        
    }
}