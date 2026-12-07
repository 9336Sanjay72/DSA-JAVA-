
class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int children = numChildren + 1;
        int adults = numAdults;
        int time = 0;

        while (children > 0) {
            int adultCandy = 4;
            int childCandy = 8;

            // Adults 4 se kam hain
            if (adults < 4) {
                childCandy += 4 - adults;
                adultCandy = adults;
            }

            adults -= adultCandy;
            children -= childCandy;

            if (children > 0) {
                time += 5;
            }
        }

        return time;
    }
}
