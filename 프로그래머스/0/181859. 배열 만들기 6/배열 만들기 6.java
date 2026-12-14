import java.util.*;

class Solution {
    public Integer[] solution(int[] arr) {
        int i = 0;
        Stack<Integer> stk = new Stack<>();
        for (int ele : arr) {
            if (stk.size() == 0 || stk.peek() != ele) {
                stk.push(ele);  
            } 
            else {
                stk.pop();    
            } 
            i++;
        }
        return stk.size() > 0 ? stk.toArray(new Integer[0]) : new Integer[]{-1};
    }
}