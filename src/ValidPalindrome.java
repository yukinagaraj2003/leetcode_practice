public class ValidPalindrome {
    public boolean isPalindrome(String s) {
        String str=s.replaceAll("[^a-zA-Z0-9]","");
        String wd="";
        int n=str.length();
        for(int i=n-1;i>=0;i--){
            wd+=str.charAt(i);
        }
        if(wd.toLowerCase().equals(str.toLowerCase())){
            return true;
        }return false;
    }
    public static void main(String[] args) {
        ValidPalindrome vp=new ValidPalindrome();
        String s = "Was it a car or a cat I saw?";
        System.out.println(vp.isPalindrome(s));

    }
}
