/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if(intervals == null || intervals.isEmpty()){
return 0;
        }
        Collections.sort(intervals,Comparator.comparingInt(i->i.start));

        PriorityQueue<Integer> meetingEndHeap = new PriorityQueue<>();
        
        for(Interval meeting :intervals){
            if(meetingEndHeap.isEmpty() || meetingEndHeap.peek()>meeting.start){
                meetingEndHeap.offer(meeting.end);
            }else{
                meetingEndHeap.poll();
                meetingEndHeap.offer(meeting.end);
            }
        }
return meetingEndHeap.size();
    }
}
