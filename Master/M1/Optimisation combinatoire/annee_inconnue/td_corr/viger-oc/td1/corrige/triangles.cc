#include "triangles.h"
#include <algorithm>

// Idea of the algorithm:
// For each edge (i--j) of the graph (such that i<j), find a third vertex k>j
// such that k is a neighbor of both i and j.
int NumTriangles(const UndirectedGraph& graph) {
  // Make a copy of 'graph' where we only keep the directed arcs a->b with a<b,
  // and we remove all duplicate arcs.
  DirectedGraph subgraph(graph.NumNodes());
  vector<int> adj;
  for (int i = 0; i < graph.NumNodes(); ++i) {
    adj = graph.Neighbors(i);
    // Keep only the elements of 'adj' that are strictly greater than i.
    adj.erase(
        std::remove_if(adj.begin(), adj.end(), [i](int j) { return j <= i; }),
        adj.end());
    // Sort adj.
    std::sort(adj.begin(), adj.end());
    // Remove duplicates.
    adj.erase(std::unique(adj.begin(), adj.end()), adj.end());
    for (int j : adj) {
      subgraph.AddArc(i, j);
    }
  }

  int num_triangles = 0;
  for (int i = 0; i < subgraph.NumNodes(); ++i) {
    const vector<int>& adj_i = subgraph.Neighbors(i);
    for (int j : adj_i) {
      const vector<int>& adj_j = subgraph.Neighbors(j);
      // Look for all k that are both in adj_i and adj_j, in linear time. 
      auto it_i = adj_i.begin();
      auto it_j = adj_j.begin();
      while (it_i != adj_i.end() && it_j != adj_j.end()) {
        if (*it_i < *it_j) {
          ++it_i;
          continue;
        }
        if (*it_i > *it_j) {
          ++it_j;
          continue;
        }
        // *it_i == *it_j : we have an element k in both lists.
        // Before counting it as a triangle, verify that it's > j, since
        // we want i < j < k.
        // NOTE: we could easily gain a factor of 2 or so in performance
        // by making the code just a little bit smarter: out it_i iterates on
        // adj_i, just like our 'j', so we could make it start right after j.
        if (*it_i > j) {
          ++num_triangles;
        }
        ++it_i;
        ++it_j;
      }
    }
  }
  return num_triangles;
}
