import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

class SolutionTemp {
    public int unlockLock(String[] barriers, String target) {
        // code here
        Queue<String> q = new LinkedList<>();
        HashSet<String> set = new HashSet<>();
        HashSet<String> vis = new HashSet<>();
        vis.add("0000");
        for(String s : barriers){
            set.add(s);
        }
        int len = 0;

        q.add("0000");

        while(!q.isEmpty()){
            int size = q.size();

            for(int j=0;j<size;j++){
                String curr = q.poll();
                if(curr.equals(target)) return len;

                if(set.contains(curr) || curr.equals("9999")) continue;
                for(int i=0;i<4;i++){
                    if(curr.charAt(i)>target.charAt(i) || vis.contains(curr.substring(0,i)+((char)(curr.charAt(i)+1))+curr.substring(i+1,curr.length()))){
                        continue;
                    }
                    vis.add(curr.substring(0,i)+((char)(curr.charAt(i)+1))+curr.substring(i+1,curr.length()));
                    q.add(curr.substring(0,i)+((char)(curr.charAt(i)+1))+curr.substring(i+1,curr.length()));

                    if(vis.contains(curr.substring(0,i)+((char)(curr.charAt(i)-1))+curr.substring(i+1,curr.length()))){
                        continue;
                    }
                    vis.add(curr.substring(0,i)+((char)(curr.charAt(i)-1))+curr.substring(i+1,curr.length()));
                    q.add(curr.substring(0,i)+((char)(curr.charAt(i)-1))+curr.substring(i+1,curr.length()));

                    if(curr.charAt(i)=='9' && !vis.contains(curr.substring(0,i)+((char)(curr.charAt(i)-9))+curr.substring(i+1,curr.length()))){
                        vis.add(curr.substring(0,i)+((char)(curr.charAt(i)-9))+curr.substring(i+1,curr.length()));
                        q.add(curr.substring(0,i)+((char)(curr.charAt(i)-9))+curr.substring(i+1,curr.length()));
                    }
                }
            }
            len++;
        }
        return -1;
    }
}
public class temp {
    static void main() {
        SolutionTemp s = new SolutionTemp();
        int ans = s.unlockLock(new String[]{"0201","0101","0102","1212","2002"},"0202");
        System.out.println(ans);
    }
}
