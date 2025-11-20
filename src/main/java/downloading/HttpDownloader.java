package downloading;

import javax.swing.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;

public class HttpDownloader {

    public static void downloadFile(String fileURL, String saveDir) throws IOException {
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

        // Check if the request was successful
        if (responseCode == HttpURLConnection.HTTP_OK) {
            // Get input stream from connection
            InputStream inputStream = httpConn.getInputStream();

            // Create output stream to save file
            FileOutputStream outputStream = new FileOutputStream(savePath);

            // Buffer for reading
            byte[] buffer = new byte[4096];
            int bytesRead;

            // Read from input stream and write to output stream
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            // Close streams
            outputStream.close();
            inputStream.close();

            System.out.println("File downloaded successfully: " + savePath);

            // Display the image
            displayImage(savePath);

        } else {
            System.out.println("Failed to download file. HTTP response code: " + responseCode);
            throw new IOException("Server returned HTTP response code: " + responseCode);
        }

        httpConn.disconnect();
    }

    private static String getFileNameFromURL(String fileURL) {
        // Extract file name from URL
        String[] parts = fileURL.split("/");
        String fileName = parts[parts.length - 1].split("\\?")[0]; // Remove query parameters

        // If no proper file name, generate one
        if (fileName.isEmpty() || !fileName.contains(".")) {
            fileName = "downloaded_image.jpg";
        }

        return fileName;
    }

    private static void displayImage(String imagePath) {
        try {
            // For Java, we need to use Swing to display images
            javax.swing.SwingUtilities.invokeLater(new Runnable() {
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

        // Create image panel
//        ImagePanel imagePanel = new ImagePanel(imagePath);
//        frame.getContentPane().add(imagePanel);

        // Display the window
        frame.pack();
        frame.setLocationRelativeTo(null); // Center on screen
        frame.setVisible(true);
    }
}