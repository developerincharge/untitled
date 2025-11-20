package downloading;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import javax.imageio.ImageIO;

public class Main {
    
    public static void main(String[] args) {
        // Use a direct image URL - this is a test image from Unsplash
        String fileURL = "https://images.unsplash.com/photo-1541963463532-d68292c34b19?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1000&q=80";
        String saveDir = "C:\\Users\\SYED RIZWI\\OneDrive\\Pictures";
        
        try {
            downloadAndDisplayImage(fileURL, saveDir);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void downloadAndDisplayImage(String fileURL, String saveDir) throws IOException {
        // Create save directory if it doesn't exist
        Files.createDirectories(Paths.get(saveDir));
        
        // Extract file name from URL
        String fileName = getFileNameFromURL(fileURL);
        String savePath = saveDir + File.separator + fileName;
        
        System.out.println("Downloading: " + fileURL);
        System.out.println("Saving to: " + savePath);
        
        URL url = new URL(fileURL);
        HttpURLConnection httpConn = (HttpURLConnection) url.openConnection();
        httpConn.setRequestMethod("GET");
        httpConn.setRequestProperty("User-Agent", 
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");
        
        int responseCode = httpConn.getResponseCode();
        
        if (responseCode == HttpURLConnection.HTTP_OK) {
            InputStream inputStream = httpConn.getInputStream();
            FileOutputStream outputStream = new FileOutputStream(savePath);
            
            byte[] buffer = new byte[4096];
            int bytesRead;
            
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            
            outputStream.close();
            inputStream.close();
            
            System.out.println("File downloaded successfully: " + savePath);
            
            // Display the image
            displayImage(savePath);
            
        } else {
            System.out.println("Failed to download file. HTTP response code: " + responseCode);
        }
        
        httpConn.disconnect();
    }
    
    private static String getFileNameFromURL(String fileURL) {
        String[] parts = fileURL.split("/");
        String fileName = parts[parts.length - 1].split("\\?")[0];
        
        if (fileName.isEmpty() || !fileName.contains(".")) {
            fileName = "downloaded_image.jpg";
        }
        
        return fileName;
    }
    
    private static void displayImage(String imagePath) {
        try {
            // Use SwingUtilities to display image on EDT
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    createAndShowGUI(imagePath);
                }
            });
        } catch (Exception e) {
            System.out.println("Could not display image: " + e.getMessage());
            System.out.println("Image saved at: " + imagePath);
        }
    }
    
    private static void createAndShowGUI(String imagePath) {
        // Create and set up the window
        JFrame frame = new JFrame("Downloaded Image");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Create and add the image panel
        JPanel imagePanel = new JPanel() {
            private Image image;
            
            {
                // Load image in initializer block
                try {
                    image = ImageIO.read(new File(imagePath));
                } catch (IOException e) {
                    System.out.println("Error loading image for display: " + e.getMessage());
                }
            }
            
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (image != null) {
                    // Scale image to fit panel while maintaining aspect ratio
                    int panelWidth = getWidth();
                    int panelHeight = getHeight();
                    int imageWidth = image.getWidth(this);
                    int imageHeight = image.getHeight(this);
                    
                    double widthRatio = (double) panelWidth / imageWidth;
                    double heightRatio = (double) panelHeight / imageHeight;
                    double ratio = Math.min(widthRatio, heightRatio);
                    
                    int scaledWidth = (int) (imageWidth * ratio);
                    int scaledHeight = (int) (imageHeight * ratio);
                    int x = (panelWidth - scaledWidth) / 2;
                    int y = (panelHeight - scaledHeight) / 2;
                    
                    g.drawImage(image, x, y, scaledWidth, scaledHeight, this);
                } else {
                    g.drawString("Image not available or failed to load", 10, 20);
                    g.drawString("Check: " + imagePath, 10, 40);
                }
            }
            
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(800, 600);
            }
        };
        
        frame.getContentPane().add(new JScrollPane(imagePanel));
        
        // Display the window
        frame.pack();
        frame.setLocationRelativeTo(null); // Center on screen
        frame.setVisible(true);
        
        System.out.println("Image display window opened.");
    }
}