class Solution {
    public String[] solution(String myStr) {
        String answer = myStr.replaceAll("[abc]+", " ").trim();
        return answer.length() > 0 ? answer.split(" ") : new String[]{"EMPTY"};
    }
}