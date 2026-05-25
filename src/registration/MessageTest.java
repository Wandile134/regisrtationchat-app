package registration;

public class MessageTest {

    public static void main(String[] args) {

        int passed = 0;
        int failed = 0;

        System.out.println("=== Running Tests ===");

        // Test 1
        if (Message.isValidMessage("Hi tonight")) {
            System.out.println("PASSED Test 1: Message ready to send.");
            passed++;
        } else {
            System.out.println("FAILED Test 1");
            failed++;
        }

        // Test 2
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 251; i++) sb.append("A");
        if (!Message.isValidMessage(sb.toString())) {
            System.out.println("PASSED Test 2: Message too long detected.");
            passed++;
        } else {
            System.out.println("FAILED Test 2");
            failed++;
        }

        // Test 3
        if (Message.isValidRecipient("+27831234567")) {
            System.out.println("PASSED Test 3: Cell phone number successfully captured.");
            passed++;
        } else {
            System.out.println("FAILED Test 3");
            failed++;
        }

        // Test 4
        if (!Message.isValidRecipient("0831234567")) {
            System.out.println("PASSED Test 4: Invalid number detected.");
            passed++;
        } else {
            System.out.println("FAILED Test 4");
            failed++;
        }

        // Test 5
        Message msg = new Message(1, "+27831234567", "Hi tonight");
        if (msg.getMessageID() != null && msg.getMessageID().length() == 10) {
            System.out.println("PASSED Test 5: Message ID generated: " + msg.getMessageID());
            passed++;
        } else {
            System.out.println("FAILED Test 5");
            failed++;
        }

        // Test 6
        String hash = msg.getMessageHash();
        if (hash != null && hash.contains(":") && hash.equals(hash.toUpperCase())) {
            System.out.println("PASSED Test 6: Hash is " + hash);
            passed++;
        } else {
            System.out.println("FAILED Test 6");
            failed++;
        }

        // Test 7
        MessageManager manager = new MessageManager(false);
        manager.sendMessage(msg);
        if (manager.getTotalSent() == 1) {
            System.out.println("PASSED Test 7: Message successfully sent.");
            passed++;
        } else {
            System.out.println("FAILED Test 7");
            failed++;
        }

        // Test 8
        MessageManager manager2 = new MessageManager(false);
        manager2.disregardMessage();
        if (manager2.getTotalSent() == 0) {
            System.out.println("PASSED Test 8: Press 0 to delete the message.");
            passed++;
        } else {
            System.out.println("FAILED Test 8");
            failed++;
        }

        // Test 9
        MessageManager manager3 = new MessageManager(false);
        Message msg2 = new Message(2, "+27831234567", "Hi tonight");
        manager3.storeMessage(msg2);
        if (manager3.getTotalSent() == 0) {
            System.out.println("PASSED Test 9: Message successfully stored.");
            passed++;
        } else {
            System.out.println("FAILED Test 9");
            failed++;
        }

        System.out.println("================================");
        System.out.println("Tests passed: " + passed + " of 9");
        System.out.println("Tests failed: " + failed + " of 9");
        System.out.println("================================");
    }
}