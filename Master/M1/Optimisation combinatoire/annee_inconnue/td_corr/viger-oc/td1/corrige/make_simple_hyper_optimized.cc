void DirectedGraph::MakeSimple() {
  const int n = NumNodes();
  vector<unsigned char> ttmp(n, false);
  unsigned char* tmp = ttmp.data();
  for (int i = 0; i < n; ++i) {
    vector<int>& adj = neighbors_[i];
    const int size = adj.size();
    int* write = adj.data();
    const int* read = write;
    const int* end = read + size;
    while (read != end) {
      const int x = *read;
      if (x != i) {
        unsigned char* y_ptr = tmp + (x>>3);
        const unsigned char y = *y_ptr;
        const unsigned char yy = y | (1u<<(x&7));
        if (y != yy) {
          *y_ptr = yy;
          *write++ = x;
        }
      }
      ++read;
    }
    adj.resize(write - adj.data());
    for (int x : adj) tmp[x] = false;
  }
}
