package downloading;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SimpleImageDownloader {
    
    public static void main(String[] args) {
        String fileURL = "https://images.unsplash.com/photo-1541963463532-d68292c34b19?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1000&q=80";
        String saveDir = "C:\\Users\\SYED RIZWI\\OneDrive\\Pictures";
        
        try {
            downloadFile(fileURL, saveDir);
            System.out.println("Download completed successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void downloadFile(String fileURL, String saveDir) throws IOException {
        // Create save directory if it doesn't exist
        Files.createDirectories(Paths.get(saveDir));
        
        // Extract file name from URL
        String fileName = "downloaded_image.jpg";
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
            int totalBytes = 0;
            
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
            }
            
            outputStream.close();
            inputStream.close();
            
            System.out.println("Download completed! File size: " + totalBytes + " bytes");
            System.out.println("Image saved at: " + savePath);
            
        } else {
            System.out.println("Failed to download file. HTTP response code: " + responseCode);
        }
        
        httpConn.disconnect();
    }
}