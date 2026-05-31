import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;

public class TopKMostElement {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        PriorityQueue<int[]> pq=new PriorityQueue<>((a, b)->b[1]-a[1]);
        for(int key:map.keySet()){
            pq.add(new int[]{key,map.get(key)});
        }
        int []arr=new int[k];
        for(int i=0;i<k;i++){
            arr[i]=pq.poll()[0];
        }return arr;
    }
    public static void main(String[] args) {
        TopKMostElement topKMostElement=new TopKMostElement();
        int []nums={1,4,4,5,5,6,6,6};
        int k=2;
        System.out.println(Arrays.toString(topKMostElement.topKFrequent(nums,k)));
    }
}
