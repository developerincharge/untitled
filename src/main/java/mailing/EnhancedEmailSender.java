package mailing;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Properties;
import java.util.Scanner;
import javax.mail.*;
import javax.mail.internet.*;

public class EnhancedEmailSender {

    private static final Logger log = LoggerFactory.getLogger(EnhancedEmailSender.class);
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Java Email Sender ===");
        System.out.print("Enter recipient email: ");
        String to = scanner.nextLine();
        
        System.out.print("Enter your Gmail address: ");
        String from = scanner.nextLine();
        
        System.out.print("Enter your Gmail password: ");
        String password = scanner.nextLine();
        
        try {
            // Try TLS first (port 587)
            log.info("\nTrying TLS connection (port 587) {} ...");
            sendEmailTLS(to, from, password);
            
        } catch (AuthenticationFailedException e) {
            log.error("\n❌ Authentication failed! {}");
            showAuthenticationHelp(from);
            
        } catch (MessagingException e) {
            log.error("\n❌ TLS failed  {}, trying SSL...");
            try {
                // Fall back to SSL (port 465)
                log.info("Trying SSL connection (port 465) {}...");
                sendEmailSSL(to, from, password);
            } catch (MessagingException e2) {
                log.error("❌ All connection attempts {} failed!");
                showAuthenticationHelp(from);
            }
        } finally {
            scanner.close();
        }
    }
    
    public static void sendEmailTLS(String to, String from, String password) throws MessagingException {
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        
        Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });
        
        session.setDebug(true);
        
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(from));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject("Test Email from Java Program - TLS");
        message.setText("Hello,\n\nThis is a test email sent from Java program using TLS!\n\nBest regards,\nJava Mail Sender");
        
        Transport.send(message);
        System.out.println("✅ Email sent successfully using TLS!");
    }
    
    public static void sendEmailSSL(String to, String from, String password) throws MessagingException {
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "465");
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.socketFactory.port", "465");
        properties.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        
        Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });
        
        session.setDebug(true);
        
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(from));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject("Test Email from Java Program - SSL");
        message.setText("Hello,\n\nThis is a test email sent from Java program using SSL!\n\nBest regards,\nJava Mail Sender");
        
        Transport.send(message);
        System.out.println("✅ Email sent successfully using SSL!");
    }
    
    private static void showAuthenticationHelp(String email) {
        log.info("\n🔒 AUTHENTICATION TROUBLESHOOTING GUIDE: {}");
        log.info("=".repeat(50));
        log.info("Option 1: Enable Less Secure App Access {}");
        log.info("1. Go to: https://myaccount.google.com/security {}");
        log.info("2. Find 'Less secure app access' {}");
        log.info("3. Turn it ON {}");
        log.info("4. Wait 5-10 minutes and try again {}");

        log.info("\nOption 2: Use App Password {} (Recommended)");
        log.info("1. Go to: https://myaccount.google.com/security {}");
        log.info("2. Enable 2-Step Verification {}");
        log.info("3. Go to 'App passwords' {}");
        log.info("4. Generate password for 'Mail' {}");
        log.info("5. Use the 16-character password in your program {}");

        log.info("\nOption 3: Unlock Captcha {}");
        log.info("1. Go to: https://accounts.google.com/DisplayUnlockCaptcha {}");
        log.info("2. Click 'Continue'");
        log.info("3. Try sending email again within 10 minutes {}");

        log.info("\nOption 4: Check Account Security {}");
        log.info("1. Visit: https://security.google.com/settings/security/activity {}");
        log.info("2. Check if there are any security alerts {}");
        log.info("3. Resolve any issues shown {}");

        log.info("\n📧 Your email: {} " + email);
        log.info("⏰ Note: Changes may take a few minutes to take effect {}");
    }
}