package model;

/** The kinds of stock transaction. A regular class that behaves like a fixed set of values. */
public class TransactionType {

    public static final TransactionType STOCK_IN = new TransactionType("STOCK_IN");
    public static final TransactionType STOCK_OUT = new TransactionType("STOCK_OUT");
    public static final TransactionType SALE = new TransactionType("SALE");

    private static final TransactionType[] ALL = { STOCK_IN, STOCK_OUT, SALE };

    private final String name;

    private TransactionType(String name) {
        this.name = name;
    }

    public String name() { return name; }

    public static TransactionType[] values() { return ALL.clone(); }

    public static TransactionType valueOf(String name) {
        for (TransactionType t : ALL) {
            if (t.name.equals(name)) {
                return t;
            }
        }
        throw new IllegalArgumentException("Unknown transaction type: " + name);
    }

    @Override
    public String toString() { return name; }
}