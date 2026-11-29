class Solution {
    List<Integer> size = new ArrayList<>();
    List<Integer> parent = new ArrayList<>();

    public int findUPar(int node) {
        if (node == parent.get(node)) {
            return node;
        }

        int ulp = findUPar(parent.get(node));
        parent.set(node, ulp);
        return parent.get(node);
    }

    public void unionBySize(int ulp_u, int ulp_v) {
        if (ulp_u == ulp_v)
            return;

        if (size.get(ulp_u) < size.get(ulp_v)) {
            parent.set(ulp_u, ulp_v);
            size.set(ulp_v, size.get(ulp_u) + size.get(ulp_v));
        } else {
            parent.set(ulp_v, ulp_u);
            size.set(ulp_u, size.get(ulp_u) + size.get(ulp_v));
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        for (int i = 0; i < n; i++) {
            size.add(1);
            parent.add(i);
        }

        int m = requests.length;
        boolean[] ans = new boolean[m];

        for (int i = 0; i < m; i++) {
            int[] r = requests[i];
            int u = r[0];
            int v = r[1];

            int ulp_u = findUPar(u);
            int ulp_v = findUPar(v);

            boolean valid = true;

            for (int[] restriction : restrictions) {
                int a = findUPar(restriction[0]);
                int b = findUPar(restriction[1]);

                if ((a == ulp_u && b == ulp_v) ||
                    (a == ulp_v && b == ulp_u)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                ans[i] = true;
                unionBySize(ulp_u, ulp_v);
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}