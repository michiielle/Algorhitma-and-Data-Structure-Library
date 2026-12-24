package algodat.queue;

/**
 * Entry stored inside {@link PriorityQueue}, pairing an integer value with an integer priority.
 * Lower numeric priority values are dequeued first (min-priority semantics).
 */
public class PriorityNode implements Comparable<PriorityNode> {
    private final int value;
    private final int priority;

    public PriorityNode(int value, int priority) {
        this.value = value;
        this.priority = priority;
    }

    public int getValue() {
        return value;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(PriorityNode other) {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        return "(" + value + ", p=" + priority + ")";
    }
}
