import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map=new HashMap<>();
        for(String s:strs){
            char[] c=s.toCharArray();
            Arrays.sort(c);
            String wd=new String(c);
            map.putIfAbsent(wd,new ArrayList<>());
            map.get(wd).add(s);
        }
        return new ArrayList<>(map.values());
    }
    public static void main(String[] args) {
        GroupAnagrams ga=new GroupAnagrams();
        String []str={"act","pots","tops","cat","stop","hat"};
        System.out.println(ga.groupAnagrams(str));
    }
}
