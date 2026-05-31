import java.util.Arrays;

public class ProductsofArrayExceptSelf {
    public int[] productsExceptSelf(int nums[]) {
        int n = nums.length;
        int[] arr = new int[n];
        arr[0] = 1;
        for (int i = 1; i < n; i++) {
            arr[i] = arr[i - 1] * nums[i - 1];
        }
        int suf = 1;
        for (int i = n - 1; i >= 0; i--) {
            arr[i] *= suf;
            suf *= nums[i];
        }
        return arr;
    }
        public static void main(String[] args){
            ProductsofArrayExceptSelf pes=new ProductsofArrayExceptSelf();
            int []nums={1,4,6,4,6,8,9};
            System.out.println(Arrays.toString(pes.productsExceptSelf(nums)));

        }

    }

