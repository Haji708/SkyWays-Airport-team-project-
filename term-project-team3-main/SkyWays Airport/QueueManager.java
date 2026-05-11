import java.util.LinkedList;
import java.util.Queue;

class QueueManager {
    private Queue<FlightRequest> queue = new LinkedList<>();

    public void addFlight(FlightRequest a) {
        queue.add(a);
    }

    public boolean isEmpty(){
        return queue.size()==0;
    }
    
    public FlightRequest getNext() {
        return queue.poll();
    }

    public int getSize(){
            return queue.size();
    }
    
    public Queue<FlightRequest> getAll() {
        return queue;
    }
    public void clear() {
    queue.clear();
}
}