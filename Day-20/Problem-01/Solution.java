class Solution {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        int low = Math.min(start, destination);
        int high = Math.max(start, destination);
        int total = 0;
        int arc = 0;
        for (int i = 0; i < distance.length; i++) {
            total += distance[i];
            if (low <= i && i < high) arc += distance[i];
        }
        return Math.min(arc, total - arc);
    }
}
