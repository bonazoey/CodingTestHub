class Solution {
    public int solution(String binomial) {
        String[] arr = binomial.split(" ");
        
        if ("+".equals(arr[1])) {
            return Integer.parseInt(arr[0]) + Integer.parseInt(arr[2]);
        } else if ("-".equals(arr[1])) {
            return Integer.parseInt(arr[0]) - Integer.parseInt(arr[2]);
        } else {
            return Integer.parseInt(arr[0]) * Integer.parseInt(arr[2]);
        }
    }
}