class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int children=numChildren+1;
        int adults=numAdults;
        int rounds=0;
        while(children>0){
            int adultsCandy=Math.min(4,adults);
            int childrenCandy=Math.min(children,12-adultsCandy);
            adults-=adultsCandy;
            children-=childrenCandy;
            rounds++;
        }
        return (rounds-1)*5;
    }
}