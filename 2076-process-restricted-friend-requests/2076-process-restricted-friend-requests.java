class Solution {
    //so basically there are n people from 0 to n-1 and at start nobody is friends with anyone.. everyone is alone in their own group..
    //we get a list of restrictions [x, y] meaning x and y can NEVER end up in the same friend group (not even indirectly through other friends)..
    //then we process friend requests [u, v] one by one in order.. whenever people become friends, their whole friend groups merge into one big group -> classic DSU (Disjoint Set Union)!!
    //for each request [u, v], find the group leader (root) of u and v.. if they already have the same leader, they are already friends so answer is straight true!
    //if they are in different groups, before merging them we check every restriction [x, y].. find leaders of x and y.. if merging u's group and v's group would accidentally bring x's group and y's group together (either way around), then this request is NOT allowed -> mark false and dont merge!!
    //otherwise no rule is broken, so merge u and v's groups and mark true simple!!
    int[] parent;
    int[] rank;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i; //at start every person is their own group leader
        }
        boolean[] res = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int rootU = find(requests[i][0]); //find group leader of first person
            int rootV = find(requests[i][1]); //find group leader of second person
            boolean canBeFriends = true;
            if (rootU != rootV) { //only need to check rules if they arent already in the same friend group
                for (int[] r : restrictions) {
                    int rootX = find(r[0]); //group leader of first restricted person
                    int rootY = find(r[1]); //group leader of second restricted person
                    //check both orders becoz (u, v) matching (x, y) or (y, x) both mean these two enemy groups would get merged together!
                    if ((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)) {
                        canBeFriends = false;
                        break; //even one broken restriction means no friendship allowed, stop checking rest
                    }
                }
                if (canBeFriends) {
                    union(rootU, rootV); //safe to merge both friend groups now
                }
            }
            res[i] = canBeFriends;
        }
        return res;
    }
    //finds the main leader (root) of x's group and flattens the path so next lookup is super fast
    private int find(int x) {
        if (parent[x] == x) {
            return x;
        }
        return parent[x] = find(parent[x]); //save leader directly so we dont keep jumping up every time
    }
    //merges two groups together by attaching the smaller height group under the taller one
    private void union(int x, int y) {
        int px = find(x);
        int py = find(y);
        if (px == py) {
            return; //already in the same group
        }
        if (rank[px] > rank[py]) {
            parent[py] = px; //px group is taller so make px the boss of py
        } else if (rank[py] > rank[px]) {
            parent[px] = py; //py group is taller so make py the boss of px
        } else {
            parent[py] = px; //same height so pick either as boss and increase its rank by 1
            rank[px]++;
        }
    }
}