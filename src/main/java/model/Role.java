package model;

/** The roles an account can have. A regular class that behaves like a fixed set of values. */
public class Role {

    public static final Role MANAGER = new Role("MANAGER");
    public static final Role STAFF = new Role("STAFF");
    public static final Role CASHIER = new Role("CASHIER");

    private static final Role[] ALL = { MANAGER, STAFF, CASHIER };

    private final String name;

    private Role(String name) {
        this.name = name;
    }

    public String name() { return name; }

    public static Role[] values() { return ALL.clone(); }

    public static Role valueOf(String name) {
        for (Role r : ALL) {
            if (r.name.equals(name)) {
                return r;
            }
        }
        throw new IllegalArgumentException("Unknown role: " + name);
    }

    @Override
    public String toString() { return name; }
}