import java.util.TreeSet;

public class LongestConsecutiveSequence {
    public int longestConsecutive(int[] nums) {
        int max=0;
        TreeSet<Integer> set=new TreeSet<>();
        for(int n:nums){
            set.add(n);
        }
        int count=1;
        for(int n:set){
            if(set.contains(n+1)){
                count++;
            }else{
                count =1;
            }
            max=Math.max(max,count);
        }
        return max;
    }
    public static void main(String[] args) {
        LongestConsecutiveSequence lcs=new LongestConsecutiveSequence();
        int []nums={2,20,4,10,3,4,5};
        System.out.println(lcs.longestConsecutive(nums));
    }
}
