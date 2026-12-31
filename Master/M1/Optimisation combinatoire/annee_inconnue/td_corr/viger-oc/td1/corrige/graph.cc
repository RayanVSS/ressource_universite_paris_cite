#include "graph.h"
#include <unordered_set>

using std::unordered_set;

DirectedGraph::DirectedGraph(int num_nodes) : neighbors_(num_nodes), num_arcs_(0) {}

void DirectedGraph::AddArc(int from, int to) {
  neighbors_[from].push_back(to);
  ++num_arcs_;
}

int DirectedGraph::NumNodes() const {
  return neighbors_.size();
}

int DirectedGraph::NumArcs() const {
  return num_arcs_;
}

int DirectedGraph::OutDegree(int node) const {
  return neighbors_[node].size();
}

const vector<int>& DirectedGraph::Neighbors(int node) const {
  return neighbors_[node];
}

// NOTE: This version may yield "Too Slow!" in the automated tests, because
// there is a solution that's ~5x faster, using vector<bool>.
//
// But I recommend to use this one, because it's much simpler: code simplicity
// is more important than speed, unless you really do need the extra speed.
//
// The faster version is available in make_simple.cc, in this directory.
void DirectedGraph::MakeSimple() {
  // Optimization: re-use the same unordered_set<int> for all nodes, but call
  // clear() every time.
  unordered_set<int> neighbors;
  for (int i = 0; i < NumNodes(); ++i) {
    vector<int>& adj = neighbors_[i];
    // Another optimization: modify the 'adj' vector in-place instead
    // of re-copying it from the hash set. The side bonus is that the
    // element ordering is preserved.
    int kept = 0;
    for (int x : adj) {
      if (x != i && neighbors.insert(x).second) adj[kept++] = x;
    }
    adj.resize(kept);
    neighbors.clear();
  }
}
