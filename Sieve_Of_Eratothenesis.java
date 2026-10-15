import java.util.ArrayList;
import java.util.Arrays;

public class Sieve_Of_Eratothenesis {
        public static ArrayList<Integer> sieve(int n) {
            // code here
            int sieve[] = new int[n+1];
            Arrays.fill(sieve,1);
            sieve[0] = 0;
            sieve[1] = 0;

            for(int i=2;i*i<=n;i++){
                for(int j=i*i;j<=n;j+=i){
                    if(sieve[j]==1){
                        sieve[j] = 0;
                    }
                }
            }

            ArrayList<Integer> list = new ArrayList<>();
            for(int i=0;i<=n;i++){
                if(sieve[i]==1) list.add(i);
            }
            return list;
        }

    static void main() {
        System.out.println(sieve(10));
    }
}
