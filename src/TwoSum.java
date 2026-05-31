import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
            HashMap<Integer,Integer> hm= new HashMap<Integer,Integer>();

            for(int i=0;i<nums.length;i++)
            {
                int req= target -nums[i];
                if(hm.containsKey(req))
                {

                    int[] arr={hm.get(req),i};
                    return arr;

                }
                hm.put(nums[i],i);
            }
            return null;

        }

    public static void main(String[] args) {
        TwoSum ts=new TwoSum();
        int[] nums={2,7,11,15};
        int target=9;
        System.out.println(Arrays.toString(ts.twoSum(nums,target)));
    }
}
