package Utils;

/**
 * Central configuration for the nopCommerce BDD test suite.
 * Account data is taken from the instructor's feature files.
 */
public class Config {

    public static final String BASE_URL = "https://demo.nopcommerce.com";

    // Account from the Login / Reset feature files. The public demo database
    // is reset periodically, so Hooks re-registers this account if needed.
    public static final String INSTRUCTOR_EMAIL = "leqaahani@example.com";
    public static final String INSTRUCTOR_PASSWORD = "123456";

    // Data for the Register scenario (a fresh, unique email per run).
    public static final String REGISTER_FIRST_NAME = "Abdelrahman";
    public static final String REGISTER_LAST_NAME = "Mansour";
    public static final String REGISTER_PASSWORD = "123456";
    public static final String REGISTER_DOB_DAY = "28";
    public static final String REGISTER_DOB_MONTH = "6";   // June
    public static final String REGISTER_DOB_YEAR = "2005";

    public static final int DEFAULT_TIMEOUT = 20; // seconds - the demo can be slow
}
