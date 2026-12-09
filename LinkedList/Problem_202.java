public class Problem_202 {
    public boolean isHappy(int n) {
        int slow = n;
        int fast =n;
        do{
            slow = findSqr(slow);
            fast = findSqr(findSqr(fast));
        }while(fast != slow);
        if(slow == 1) return true;
        else return false;
    }
    private int findSqr(int n){
        int answer =0;
        while(n>0){
            int remainder = n % 10;
            answer += remainder * remainder;
            n /=10;

        }
        return answer;
    }
}
