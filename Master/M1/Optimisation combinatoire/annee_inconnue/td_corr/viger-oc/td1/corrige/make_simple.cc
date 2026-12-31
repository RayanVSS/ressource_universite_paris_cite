// This is the fastest version of MakeSimple() I could come up with: about
// 6x faster than the version with unordered_set<int>.
// But it's more complex, and it only works well because we're re-using the
// 'visited' vector O(N) times, and reseting it sparsely.
//
// Please don't use this as example unless you fully understand how/why it
// works.
void DirectedGraph::MakeSimple() {
  vector<bool> visited(NumNodes(), false);
  for (int i = 0; i < NumNodes(); ++i) {
    vector<int>& adj = neighbors_[i];
    int kept = 0;
    for (int& x : adj) {
      if (x != i && !visited[x]) {
        visited[x] = true;
        adj[kept++] = x;
      }
    }
    adj.resize(kept);
    for (int x : adj) visited[x] = false;
  }
}

