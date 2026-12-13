package fieldworks.DSA.greedy;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//class Job {
//    int id;
//    int deadline;
//    int profit;
//
//    // Initializes one job's identifier, deadline, and profit.
//    Job(int id, int deadline, int profit) {
//        this.id = id;
//        this.deadline = deadline;
//        this.profit = profit;
//    }
//}

//class Meeting{
//    int start;
//    int end ;
//    int pos;
//
//    Meeting(int start, int end, int pos){
//        this.start = start;
//        this.end = end;
//        this.pos = pos;
//    }
//}

class Solution {
//    1.
//    public int solve(int[] bt) {
//        // Step 1: Burst time sort karo
//        Arrays.sort(bt);
//        long waitingTime = 0;
//        long totalWaitingTime = 0;
//        // Step 2: Waiting time calculate karo
//        for (int i = 0; i < bt.length; i++) {
//            totalWaitingTime += waitingTime;
//            waitingTime += bt[i];
//        }
//        // Step 3: Average ka floor return karo
//        return (int) (totalWaitingTime / bt.length);
//    }

    //    2.
// // Returns the number of jobs done and the maximum profit.
//    public int[] jobScheduling(Job[] jobs) {
//        // Consider higher-profit jobs before lower-profit jobs.
//        Arrays.sort(jobs, (first, second) -> Integer.compare(second.profit, first.profit));
//        int maxDeadline = 0;
//        // Find the largest deadline to size the timeline.
//        for (Job job : jobs) {
//            // A larger deadline increases the required timeline length.
//            if (job.deadline > maxDeadline) {
//                maxDeadline = job.deadline;
//            }
//        }
//        int[] timeline = new int[maxDeadline + 1];
//        Arrays.fill(timeline, -1);
//        int countJobs = 0;
//        int totalProfit = 0;
//        // Try to schedule each job in descending profit order.
//        for (Job job : jobs) {
//            // Search for the latest free slot before this job's deadline.
//            for (int slot = job.deadline; slot > 0; slot--) {
//                // A free slot allows this job to be scheduled.
//                if (timeline[slot] == -1) {
//                    timeline[slot] = job.id;
//                    countJobs++;
//                    totalProfit += job.profit;
//                    break;
//                }
//            }
//        }
//        return new int[]{countJobs, totalProfit};
//    }

    //    3
//    public int maxMeetings(int[] start, int[] end) {
//        int n = start.length;
//        Meeting[] meetings = new Meeting[n];
//        for(int i=0; i<n; i++){
//            meetings[i] = new Meeting(start[i], end[i], i+1);
//        }
//        Arrays.sort(meetings, (a,b) -> Integer.compare(a.end,b.end));
//        int count = 0;
//        int lastEndTime = -1;
//        List<Integer> pos = new ArrayList<>();
//
//        for(int i=0; i<n; i++){
//            if(meetings[i].start > lastEndTime){
//                count++;
//                lastEndTime = meetings[i].end;
//                pos.add(meetings[i].pos);
//            }
//        }
//        return count;

    /// /        return pos
//    }

//    4.1
//    public int eraseOverlapIntervals(int[][] intervals) {
//        if (intervals.length == 0) {
//            return 0;
//        }
//        Arrays.sort(intervals, (first, second) -> Integer.compare(first[1], second[1]));
//        int removeCount = 0;
//        int lastEndTime = intervals[0][1];
//        for (int i = 1; i < intervals.length; i++) {
//            if (intervals[i][0] < lastEndTime) {
//                removeCount++;
//            } else {
//                lastEndTime = intervals[i][1];
//            }
//        }
//        return removeCount;
//    }

    //4.2=> it is a same N Meetings in One Room in last return n-count

//    5.
//    public int[][] insert(int[][] intervals, int[] newInterval) {
//        List<int[]> result = new ArrayList<>();
//        int i = 0;
//        int n = intervals.length;
//        // Part 1: Add intervals jo newInterval se pehle hain
//        while (i < n && intervals[i][1] < newInterval[0]) {
//            result.add(intervals[i]);
//            i++;
//        }
//        // Part 2: Merge overlapping intervals
//        while (i < n && intervals[i][0] <= newInterval[1]) {
//            newInterval[0] = Math.min(
//                    newInterval[0], intervals[i][0]
//            );
//            newInterval[1] = Math.max(
//                    newInterval[1], intervals[i][1]
//            );
//            i++;
//        }
//
//        // Merged newInterval ko result mein add karo
//        result.add(newInterval);
//        // Part 3: Remaining intervals add karo
//        while (i < n) {
//            result.add(intervals[i]);
//            i++;
//        }
//        // List ko 2D array mein convert karo
//        return result.toArray(new int[result.size()][]);
//    }
}


public class SANDIProblem {
    public static void main(String[] args) {
//        1.Shortest Job First
//        int[] bt = {4, 1, 3, 7, 2};
//        Solution sol = new Solution();
//        int Atw = sol.solve(bt);
//        System.out.println(Atw);

//        2.Job Sequencing Problem: Maximize Profit Before Deadlines
//        Job[] jobs = {
//                new Job(1, 2, 100),
//                new Job(2, 1, 19),
//                new Job(3, 2, 27),
//                new Job(4, 1, 25),
//                new Job(5, 3, 15)
//        };
//
//        // instance for class Solution
//        Solution sol = new Solution();
//        int[] result = sol.jobScheduling(jobs);
//        System.out.println(result[0] + " " + result[1]);

//        3.N Meetings in One Room: Maximum Meetings Using Greedy
//        int[] start = {1, 3, 0, 5, 8, 5};
//        int[] end = {2, 4, 6, 7, 9, 9};
//        Solution sol = new Solution();
//        System.out.println(sol.maxMeetings(start, end));

//        4.Non-overlapping Intervals: Minimum Removals
//        int[][] intervals = {{1, 2}, {2, 3}, {3, 4}, {1, 3}, {2, 4}, {4, 5}};
//        Solution sol = new Solution();
//        System.out.println(sol.eraseOverlapIntervals(intervals));

//        5.Insert a New Interval
//        int[][] intervals = {
//                {1, 2},
//                {3, 5},
//                {6, 7},
//                {8, 10},
//                {12, 16}
//        };
//        int[] newInterval = {4, 8};
//        Solution obj = new Solution();
//        int[][] result = obj.insert(intervals, newInterval);
//        System.out.println("Final Intervals:");
//        for (int[] interval : result) {
//            System.out.println("[" + interval[0] + ", " + interval[1] + "]");
//        }
    }
}
