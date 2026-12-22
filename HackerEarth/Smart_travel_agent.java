import java.io.*;
import java.util.*;

public class TestClass {
    private static class Edge {
        int to;
        int cap;

        Edge(int to, int cap) {
            this.to = to;
            this.cap = cap;
        }
    }

    private static boolean dfsLexPath(
            int u,
            int target,
            int minCap,
            List<List<Edge>> adj,
            boolean[] visited,
            List<Integer> path
    ) {
        if (u == target) {
            return true;
        }
        List<Integer> nextNodes = new ArrayList<>();
        for (Edge e : adj.get(u)) {
            if (e.cap >= minCap && !visited[e.to]) {
                nextNodes.add(e.to);
            }
        }
        Collections.sort(nextNodes);
        for (int v : nextNodes) {
            visited[v] = true;
            path.add(v);
            if (dfsLexPath(v, target, minCap, adj, visited, path)) {
                return true;
            }
            path.remove(path.size() - 1);
            visited[v] = false;
        }
        return false;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String line = br.readLine();
        while (line != null && line.trim().isEmpty()) {
            line = br.readLine();
        }
        if (line == null) {
            return;
        }
        st = new StringTokenizer(line);
        int n = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());

        List<List<Edge>> adj = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < r; i++) {
            String edgeLine = br.readLine();
            while (edgeLine != null && edgeLine.trim().isEmpty()) {
                edgeLine = br.readLine();
            }
            if (edgeLine == null) {
                break;
            }
            st = new StringTokenizer(edgeLine);
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int p = Integer.parseInt(st.nextToken());
            adj.get(u).add(new Edge(v, p));
            adj.get(v).add(new Edge(u, p));
        }

        String lastLine = br.readLine();
        while (lastLine != null && lastLine.trim().isEmpty()) {
            lastLine = br.readLine();
        }
        if (lastLine == null) {
            return;
        }
        st = new StringTokenizer(lastLine);
        int s = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());
        long tourists = Long.parseLong(st.nextToken());

        int[] bestCap = new int[n + 1];
        Arrays.fill(bestCap, -1);
        bestCap[s] = Integer.MAX_VALUE;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));
        pq.add(new int[]{s, Integer.MAX_VALUE});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int u = cur[0];
            int cap = cur[1];
            if (cap < bestCap[u]) {
                continue;
            }
            for (Edge e : adj.get(u)) {
                int nextCap = Math.min(cap, e.cap);
                if (nextCap > bestCap[e.to]) {
                    bestCap[e.to] = nextCap;
                    pq.add(new int[]{e.to, nextCap});
                }
            }
        }

        int maxBottleneck = bestCap[d];
        long effectiveCap = Math.max(1L, (long) maxBottleneck - 1L);
        long trips = (tourists == 0L) ? 0L : (tourists + effectiveCap - 1L) / effectiveCap;

        List<Integer> path = new ArrayList<>();
        boolean[] visited = new boolean[n + 1];
        visited[s] = true;
        path.add(s);
        dfsLexPath(s, d, maxBottleneck, adj, visited, path);

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) out.append(' ');
            out.append(path.get(i));
        }
        out.append('\n').append(trips).append('\n');
        System.out.print(out.toString());
    }
}
