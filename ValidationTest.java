public class ValidationTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + description);
        } else {
            failed++;
            System.out.println("FAIL: " + description);
        }
    }

    public static void main(String[] args) {
        InputValidator validator = new InputValidator();

        check("name with text is accepted", validator.validateName("Aman"));
        check("blank name is rejected", !validator.validateName("   "));
        check("valid email is accepted", validator.validateEmail("aman@example.com"));
        check("email without @ is rejected", !validator.validateEmail("aman.example.com"));
        check("email without domain extension is rejected", !validator.validateEmail("aman@example"));
        check("valid phone is accepted", validator.validatePhone("+91 98765-43210"));
        check("phone containing letters is rejected", !validator.validatePhone("98765ABCDE"));
        check("too-short phone is rejected", !validator.validatePhone("12345"));

        System.out.println("\nPassed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            throw new AssertionError("Some validation tests failed.");
        }
    }
}
