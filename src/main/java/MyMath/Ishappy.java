package MyMath;

import java.util.HashSet;
import java.util.Set;

public class Ishappy {
     Set<Integer> set = new HashSet<>();

    public  boolean isHappy(int n) {
        int sum = 0;
        while (n != 0) {
            int num = n % 10;
            n = n / 10;
            sum += num * num;
        }
        if (sum == 1) {
            return true;
        }
        if (set.contains(sum)) {
            return false;
        } else {
            set.add(sum);
        }
        return isHappy(sum);
    }

    public static void main(String[] args) {
        Ishappy ishappy = new Ishappy();
        System.out.println(ishappy.isHappy(13));
    }
}
