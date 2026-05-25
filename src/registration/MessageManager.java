package registration;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileWriter;
import java.io.IOException;

public class MessageManager {

    private ArrayList<Message> sentMessages   = new ArrayList<>();
    private ArrayList<Message> storedMessages = new ArrayList<>();
    private int totalSent = 0;
    private boolean saveToFile = true;

    // Constructor for normal use
    public MessageManager() {
        this.saveToFile = true;
    }

    // Constructor for testing - won't try to save files
    public MessageManager(boolean saveToFile) {
        this.saveToFile = saveToFile;
    }

    // Checks everything is valid then creates the message
    public Message composeMessage(int messageNumber, String recipient, String text) {

        if (!Message.isValidRecipient(recipient)) {
            System.out.println("Cell phone number is incorrectly formatted or does " +
                    "not contain an international code. Please correct " +
                    "the number and try again.");
            return null;
        }

        if (!Message.isValidMessage(text)) {
            int over = text.trim().length() - 250;
            System.out.println("Message exceeds 250 characters by " + over +
                    "; please reduce the size.");
            return null;
        }

        System.out.println("Message ready to send.");
        return new Message(messageNumber, recipient, text);
    }

    // User chose to SEND the message
    public void sendMessage(Message msg) {
        sentMessages.add(msg);
        totalSent++;
        System.out.println("Message successfully sent.");
        msg.printDetails();
        if (saveToFile) {
            saveMessagesToJSON();
        }
    }

    // User chose to THROW AWAY the message
    public void disregardMessage() {
        System.out.println("Press 0 to delete the message.");
    }

    // User chose to SAVE the message for later
    public void storeMessage(Message msg) {
        storedMessages.add(msg);
        System.out.println("Message successfully stored.");
        if (saveToFile) {
            saveMessagesToJSON();
        }
    }

    // Option 2 on the menu - not built yet
    public void showRecentMessages() {
        System.out.println("Coming Soon.");
    }

    // Shows total messages sent at the end
    public void printTotalSent() {
        System.out.println("============================================");
        System.out.println("Total messages sent: " + totalSent);
        System.out.println("============================================");
    }

    // Saves all messages to a JSON file
    private void saveMessagesToJSON() {
        JSONArray jsonArray = new JSONArray();

        for (Message msg : sentMessages) {
            JSONObject obj = new JSONObject();
            obj.put("messageID",   msg.getMessageID());
            obj.put("messageHash", msg.getMessageHash());
            obj.put("recipient",   msg.getRecipient());
            obj.put("message",     msg.getMessageText());
            obj.put("status",      "sent");
            jsonArray.put(obj);
        }

        for (Message msg : storedMessages) {
            JSONObject obj = new JSONObject();
            obj.put("messageID",   msg.getMessageID());
            obj.put("messageHash", msg.getMessageHash());
            obj.put("recipient",   msg.getRecipient());
            obj.put("message",     msg.getMessageText());
            obj.put("status",      "stored");
            jsonArray.put(obj);
        }

        try (FileWriter file = new FileWriter("messages.json")) {
            file.write(jsonArray.toString(4));
            System.out.println("Messages saved to messages.json");
        } catch (IOException e) {
            System.out.println("Error saving messages: " + e.getMessage());
        }
    }

    public int getTotalSent() { return totalSent; }
}