package utils;

import javax.mail.*;
import javax.mail.search.FlagTerm;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailOtpReader {

    private String email;
    private String appPassword;

    public EmailOtpReader(String email, String appPassword) {
        this.email = email;
        this.appPassword = appPassword;
    }

    public String getLatestOtp() throws Exception {
        Properties props = new Properties();
        props.put("mail.store.protocol", "imaps");

        Session session = Session.getDefaultInstance(props);
        Store store = session.getStore("imaps");
        store.connect("imap.gmail.com", email, appPassword);

        Folder inbox = store.getFolder("INBOX");
        inbox.open(Folder.READ_ONLY); // open ONCE, before the loop

        Message latestMessage = null;
        int attempts = 0;
        while (attempts < 24) {
            // Refresh folder state on every attempt AFTER the first,
            // since it's already open by now
            if (attempts > 0) {
                inbox.close(false);
                inbox.open(Folder.READ_ONLY);
            }

            Message[] messages = inbox.search(
                    new FlagTerm(new Flags(Flags.Flag.SEEN), false)
            );

            System.out.println("---- Unread messages found: " + messages.length + " ----");

            for (int i = messages.length - 1; i >= 0; i--) {
                String from = messages[i].getFrom()[0].toString().toLowerCase();
                String subject = messages[i].getSubject();
                String subjectLower = subject != null ? subject.toLowerCase() : "";

                System.out.println("From: [" + from + "]  Subject: [" + subjectLower + "]");

                if (from.contains("theauthorizedpartner") && subjectLower.contains("signup confirm otp")) {
                    latestMessage = messages[i];
                    break;
                }
            }

            if (latestMessage != null) break;
            Thread.sleep(5000);
            attempts++;
        }

        if (latestMessage == null) {
            throw new Exception("No verification email received within timeout.");
        }

        String content = getTextFromMessage(latestMessage);
        System.out.println("Email content: " + content);

        String otp = extractOtp(content);

        inbox.close(false);
        store.close();

        return otp;
    }

    private String getTextFromMessage(Message message) throws Exception {
        Object content = message.getContent();
        if (content instanceof String) {
            return (String) content;
        } else if (content instanceof Multipart) {
            Multipart multipart = (Multipart) content;
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < multipart.getCount(); i++) {
                BodyPart bodyPart = multipart.getBodyPart(i);
                if (bodyPart.isMimeType("text/plain") || bodyPart.isMimeType("text/html")) {
                    result.append(bodyPart.getContent().toString());
                }
            }
            return result.toString();
        }
        return "";
    }

    private String extractOtp(String content) {
        Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
        Matcher matcher = pattern.matcher(content);
        if (matcher.find()) {
            return matcher.group();
        }
        throw new RuntimeException("No 6-digit OTP found in email content.");
    }
}