package com.apsg.converter.svgtopng;

import org.apache.batik.transcoder.TranscoderException;
import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.PNGTranscoder;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class SvgToPngConverter {

    public static void main(String[] args) {
        // The path must start with a "/" to indicate the root of the classpath (resources folder)
        String svgResourcePath = "/svg/dls-logo-bluebox-solid.svg";

        // The output file path on your local file system
        String pngFilePath = "output.png";

        try {
            convertSvgToPng(svgResourcePath, pngFilePath);
            System.out.println("Successfully converted SVG from resources to PNG!");
        } catch (IOException | TranscoderException e) {
            System.err.println("Error during conversion: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void convertSvgToPng(String svgResourcePath, String pngFilePath)
            throws IOException, TranscoderException {

        PNGTranscoder transcoder = new PNGTranscoder();

        // Optional: Set transcoding hints for higher quality
         transcoder.addTranscodingHint(PNGTranscoder.KEY_WIDTH, 2000f);
         transcoder.addTranscodingHint(PNGTranscoder.KEY_HEIGHT, 2000f);

        // 1. Load the file from the classpath using getResourceAsStream
        try (InputStream inputStream = SvgToPngConverter.class.getResourceAsStream(svgResourcePath);
             FileOutputStream outputStream = new FileOutputStream(new File(pngFilePath))) {

            // Add a null check in case the file name or path is incorrect
            if (inputStream == null) {
                throw new IOException("Cannot find resource: " + svgResourcePath);
            }

            // 2. Set up the input and output
            TranscoderInput transcoderInput = new TranscoderInput(inputStream);
            TranscoderOutput transcoderOutput = new TranscoderOutput(outputStream);

            // 3. Perform the conversion
            transcoder.transcode(transcoderInput, transcoderOutput);

            outputStream.flush();
        }
    }
}