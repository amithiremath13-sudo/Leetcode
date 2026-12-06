class Solution {
    public int hammingDistance(int x, int y) {
        int xor = x ^ y;
        return Integer.bitCount(xor);  //return number of 1's in xor
        
    }
}