class Solution {
    //so for this qn...  we have pairs [u, v] and we want to line them up so the end of one pair matches the start of the next pair..
    //think of each pair [u, v] like a one-way road from city u to city v, and we have to use EVERY single road exacty once!!
    //first question: which city should we start from?
    //for any middle city we pass through, every time we enter it we also leave it, so incoming roads == outgoing roads..
    //only the starting city has 1 EXTRA outgoing road (out - in == 1).. and if every city has out == in, it means the whole thing is a closed circle so we can start from ANY city!
    //next trick: what if we walk down a road and hit a dead end early while some side loop is still left untouched?
    //instead of adding a city when we enter it, we keep walking using a stack and ONLY add a city to our list when it has NO outgoing roads left (stuck at dead end)..
    //that naturally puts the dead end at the very end of our real trip, and since we collect cities from the end backwards, we just reverse the list at the finish and build pairs simple!!
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>(); //stores city -> queue of next cities we can go to
        Map<Integer, Integer> inDeg = new HashMap<>(); //counts how many roads come INTO each city
        Map<Integer, Integer> outDeg = new HashMap<>(); //counts how many roads go OUT of each city
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v); //add road u -> v
            outDeg.put(u, outDeg.getOrDefault(u, 0) + 1); //u gets one more outgoing road
            inDeg.put(v, inDeg.getOrDefault(v, 0) + 1); //v gets one more incoming road
        }
        int startNode = pairs[0][0]; //default start in case the whole graph is a loop where all cities have out == in
        for (int node : adj.keySet()) {
            if (outDeg.getOrDefault(node, 0) - inDeg.getOrDefault(node, 0) == 1) {
                startNode = node; //found the exact city with 1 extra outgoing road, MUST start here!
                break;
            }
        }
        //using a stack instead of recursion so java doesnt crash with stack overflow when pairs has 10^5 items
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(startNode);
        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> nextCities = adj.get(curr);
            if (nextCities != null && !nextCities.isEmpty()) {
                stack.push(nextCities.poll()); //take one road out of curr and remove it right away so we never use the same road twice
            } else {
                path.add(stack.pop()); //no roads left from curr (dead end), so pop it and save it into our path
            }
        }
        Collections.reverse(path); //cities got added backwards from dead end to start, so flip the list to get real order
        int[][] res = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            res[i][0] = path.get(i); //pair up each city with the very next city in our path
            res[i][1] = path.get(i + 1);
        }
        return res;
    }
}