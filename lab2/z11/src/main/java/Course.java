public class Course {
    private final String id;
    private final String title;
    private int price;
    private int discountApplied;

    public Course(String id, String title, int price) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.discountApplied = 0;
    }

    public void applyDiscount(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Процент скидки должен быть от 0 до 100, получено: " + percent);
        }
        this.price = this.price - (this.price * percent / 100);
        this.discountApplied += percent;
    }

    public int getPrice() { return price; }
    public int getDiscountApplied() { return discountApplied; }
    public String getTitle() { return title; }
}
