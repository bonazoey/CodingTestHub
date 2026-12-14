import java.util.*;

class Solution {
    public Integer[] solution(int[] arr, boolean[] flag) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            int cnt = 0;
            if (flag[i]) {
                while (cnt < arr[i] * 2){
                    list.add(arr[i]);
                    cnt++;
                }
            } else {
                while (cnt < arr[i]){
                    list.remove(list.size() - 1);
                    cnt++;
                }
            }
            cnt = 0;
        }
        return list.toArray(new Integer[0]);
    }
}