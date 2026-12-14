public class Money implements Comparable<Money> {
    private final int amount;

    public Money(int amount) {
        this.amount = amount;
    }

    @Override
    public int compareTo(Money other) {
        return Integer.compare(this.amount, other.amount);
    }

    @Override
    public String toString() {
        return amount + " ₸";
    }
}
