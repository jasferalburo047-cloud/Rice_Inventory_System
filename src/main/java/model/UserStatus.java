package model;

/** The statuses an account can have. A regular class that behaves like a fixed set of values. */
public class UserStatus {

    public static final UserStatus PENDING = new UserStatus("PENDING");
    public static final UserStatus APPROVED = new UserStatus("APPROVED");
    public static final UserStatus INACTIVE = new UserStatus("INACTIVE");

    private static final UserStatus[] ALL = { PENDING, APPROVED, INACTIVE };

    private final String name;

    private UserStatus(String name) {
        this.name = name;
    }

    public String name() { return name; }

    public static UserStatus[] values() { return ALL.clone(); }

    public static UserStatus valueOf(String name) {
        for (UserStatus s : ALL) {
            if (s.name.equals(name)) {
                return s;
            }
        }
        throw new IllegalArgumentException("Unknown status: " + name);
    }

    @Override
    public String toString() { return name; }
}