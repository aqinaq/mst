# Minimum Spanning Tree (MST) Edge Replacement

This Java program builds a Minimum Spanning Tree (MST) using Kruskal’s algorithm and then efficiently finds a replacement edge when one MST edge is removed, keeping the tree minimal and connected.

### How It Works

1. Reads a weighted, undirected graph from input.

2. Builds the MST using a Disjoint Set (Union-Find) structure.

3. Displays the MST edges.

4. Removes a selected edge.

5. Finds and adds the best replacement edge to restore the MST.

### Run Instructions
Compile \
```javac Main.java ```

Run
```java Main```


## Example Input 
5 \
7 \
0 1 10 \
0 2 6 \
0 3 5 \
1 3 15 \
2 3 4 \
1 2 25 \
3 4 2 \
2 

### Example Output (abridged)
Initial MST Edges: \
0: 3 - 4 (2) \
1: 2 - 3 (4) \
2: 0 - 3 (5) \
3: 0 - 1 (10) 

Removed Edge: 0 - 3 (5)
### Replacement edge added: 2 - 3 (4)
Final MST Edges: \
3 - 4 (2) \
2 - 3 (4) \
0 - 1 (10)