// Last updated: 12/27/2026, 1:00:10 AM
1class Solution {
2    public String trafficSignal(int timer) {
3        return timer == 0 ? "Green" : timer == 30 ? "Orange" : 
4        timer > 30 && timer <= 90 ? "Red" : "Invalid";
5    }
6}