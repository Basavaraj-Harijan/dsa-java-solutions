import java.util.ArrayList;
class Solution19 {
    public ArrayList<Integer> oddUpToTen(int n) {
        ArrayList<Integer> res = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i == 10) {
                break;
            }
            if (i % 2 == 0) {
                continue;
            }
            res.add(i);
        }
        return res;
    }
}