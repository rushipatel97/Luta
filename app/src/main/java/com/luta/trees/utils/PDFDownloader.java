package com.luta.trees.utils;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Environment;
import android.widget.Toast;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;


public class PDFDownloader {

    public static void downloadPdf(Context context) {
        AssetManager assetManager = context.getAssets();
        InputStream inputStream = null;
        FileOutputStream outputStream = null;

        try {
            // Open the PDF file from assets
            inputStream = assetManager.open("vacation_check_list.pdf");

            // Get the path to the Downloads folder
            File downloadFolder = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);

            // Create custom folder 'Ecoshift' inside the Downloads folder
            File ecoshiftFolder = new File(downloadFolder, "Ecoshift");
            if (!ecoshiftFolder.exists()) {
                // Create the folder if it doesn't exist
                boolean folderCreated = ecoshiftFolder.mkdirs();
                if (!folderCreated) {
                    Toast.makeText(context, "Failed to create folder", Toast.LENGTH_SHORT).show();
                    return; // Exit if folder creation fails
                }
            }

            File outputFile = new File(ecoshiftFolder, "vacation_check_list" + System.currentTimeMillis() + ".pdf");

            // Check if the file exists, and delete it if it does
            if (outputFile.exists()) {
                boolean fileDeleted = outputFile.delete();
                if (!fileDeleted) {
                    Toast.makeText(context, "Failed to delete existing file", Toast.LENGTH_SHORT).show();
                    return; // Exit if file deletion fails
                }
            }

            // Create the output stream to write the file
            outputStream = new FileOutputStream(outputFile);

            // Buffer to hold data while writing
            byte[] buffer = new byte[1024];
            int length;

            // Write the input stream to the output file
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }

            // Notify the user that the file has been saved
            Toast.makeText(context, "File saved to download folder", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(context, "Failed to save file", Toast.LENGTH_SHORT).show();
        } finally {
            // Close the streams
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
                if (outputStream != null) {
                    outputStream.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}



