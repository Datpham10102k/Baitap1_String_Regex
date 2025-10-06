public class ClassExampleTest {
    private static ClassExample classExample;
    public static final String[] validEmails = new String[] {"C0223G", "A0323K", "P1010I"};
    public static final String[] invalidEmails = new String[] {"M0318G", "P0323A.", "A1102@#", "P11022I"};

    public static void main(String[] args) {
        classExample = new ClassExample();
        for (String email : validEmails) {
            boolean isvalid = classExample.validate(email);
            System.out.println("Email is " + email + " is valid " + isvalid);
        }
        for (String email : invalidEmails) {
            boolean isvalid = classExample.validate(email);
            System.out.println("Email is " + email + " is valid: " + isvalid);
        }
    }
}
