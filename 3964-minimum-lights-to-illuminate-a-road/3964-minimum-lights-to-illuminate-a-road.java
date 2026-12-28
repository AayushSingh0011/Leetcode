class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark positions already illuminated
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int active = 0;
        int ans = 0;
        int i = 0;

        while (i < n) {
            active += diff[i];

            if (active > 0) {
                i++;
                continue;
            }

            // Install a bulb as far right as possible
            // while still covering the current position.
            int pos = Math.min(n - 1, i + 1);

            ans++;

            // This bulb covers pos-1 to pos+1
            int left = Math.max(0, pos - 1);
            int right = Math.min(n - 1, pos + 1);

            diff[left]++;
            diff[right + 1]--;

            active++;
            i++;
        }

        return ans;
    }
}