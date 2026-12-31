class Solution {
    public int findCenter(int[][] edges) {
        int edge1 = edges[0][0];
        int edge2 = edges[0][1];

        if (edge1 == edges[1][0] || edge1 == edges[1][1])
            return edge1;

        return edge2;
    }
}