class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int low = Math.max(0, i - v);
                int high = Math.min(n - 1, i + v);
                diff[low]++;
                diff[++high]--;
            }
        }

        boolean[] covered = new boolean[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += diff[i];
            if (running > 0) {
                covered[i] = true;
            }
        }

        int lightAdd = 0;
        
        int range = 0;
        
        while (range < n) {
            if (covered[range]) {
                range++;
                continue;
            }
            int newBulbPos = Math.min(n - 1, range + 1);
            lightAdd++;

            int coveredTill = Math.min(n - 1, newBulbPos + 1);
            range = coveredTill + 1;
        }

        return lightAdd;
    }
}