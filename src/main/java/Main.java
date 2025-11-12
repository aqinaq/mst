import java.util.*;

class Edge implements Comparable<Edge> {
    int src, dest, weight;
    Edge(int s, int d, int w) { src = s; dest = d; weight = w; }

    public int compareTo(Edge other) {
        return Integer.compare(this.weight, other.weight);
    }

    public String toString() {
        return src + " - " + dest + " (" + weight + ")";
    }
}

class DisjointSet {
    int[] parent, rank;
    DisjointSet(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
    }

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    void union(int x, int y) {
        int rootX = find(x), rootY = find(y);
        if (rootX == rootY) return;
        if (rank[rootX] < rank[rootY]) parent[rootX] = rootY;
        else if (rank[rootX] > rank[rootY]) parent[rootY] = rootX;
        else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int vertices = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int eCount = sc.nextInt();

        List<Edge> edges = new ArrayList<>();
        System.out.println("\nEnter edges (u v weight):");
        for (int i = 0; i < eCount; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            edges.add(new Edge(u, v, w));
        }

        Collections.sort(edges);

        DisjointSet ds = new DisjointSet(vertices);
        List<Edge> mst = new ArrayList<>();

        for (Edge e : edges) {
            if (ds.find(e.src) != ds.find(e.dest)) {
                mst.add(e);
                ds.union(e.src, e.dest);
            }
        }

        System.out.println("\n Initial MST Edges:");
        for (int i = 0; i < mst.size(); i++)
            System.out.println(i + ": " + mst.get(i));

        System.out.print("\n Enter index of edge to remove from MST: ");
        int idx = sc.nextInt();
        if (idx < 0 || idx >= mst.size()) {
            System.out.println("Invalid index(Exiting)");
            return;
        }

        Edge removed = mst.remove(idx);
        System.out.println("\nRemoved Edge: " + removed);

        ds = new DisjointSet(vertices);
        for (Edge e : mst) ds.union(e.src, e.dest);

        Set<Integer> compA = new HashSet<>();
        int rootA = ds.find(removed.src);
        for (int i = 0; i < vertices; i++)
            if (ds.find(i) == rootA)
                compA.add(i);

        System.out.println("\nComponent 1: " + compA);
        System.out.print("Component 2: ");
        for (int i = 0; i < vertices; i++)
            if (!compA.contains(i)) System.out.print(i + " ");
        System.out.println();

        Edge replacement = null;
        int minWeight = Integer.MAX_VALUE;
        for (Edge e : edges) {
            if (!mst.contains(e)) {
                boolean inA = compA.contains(e.src);
                boolean inB = compA.contains(e.dest);
                if (inA ^ inB && e.weight < minWeight) {
                    minWeight = e.weight;
                    replacement = e;
                }
            }
        }

        if (replacement != null) {
            mst.add(replacement);
            System.out.println("\n replacement edge added: " + replacement);
        } else {
            System.out.println("\n no valid replacement edge found");
        }

        System.out.println("\n final MST Edges:");
        mst.forEach(System.out::println);

        sc.close();
    }
}
