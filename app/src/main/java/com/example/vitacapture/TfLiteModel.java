package com.example.vitacapture;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;

import org.tensorflow.lite.DataType;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.support.image.TensorImage;
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;

public class TfLiteModel {
    private Interpreter interpreter;
    private final List<String> labels;

    public TfLiteModel(Context context, String modelPath, String labelPath) throws IOException {
        this.interpreter = new Interpreter(loadModelFile(context, modelPath));
        this.labels = loadLabels(context, labelPath);
    }

    private MappedByteBuffer loadModelFile(Context context, String modelPath) throws IOException {
        FileInputStream inputStream = new FileInputStream(context.getAssets().openFd(modelPath).getFileDescriptor());
        FileChannel fileChannel = inputStream.getChannel();
        long startOffset = context.getAssets().openFd(modelPath).getStartOffset();
        long declaredLength = context.getAssets().openFd(modelPath).getDeclaredLength();
        return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength);
    }

    private List<String> loadLabels(Context context, String labelPath) throws IOException {
        List<String> labels = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(context.getAssets().open(labelPath)));
        String line;
        while ((line = reader.readLine()) != null) {
            labels.add(line);
        }
        reader.close();
        return labels;
    }

    private Bitmap resizeBitmap(Bitmap bitmap, int width, int height) {
        return Bitmap.createScaledBitmap(bitmap, width, height, true);
    }

    public String classifyImage(Bitmap bitmap) {
        // Assuming the input shape of the model is [1, 224, 224, 3]
        int inputWidth = 224;  // Update this to your model's expected input width
        int inputHeight = 224; // Update this to your model's expected input height

        bitmap = resizeBitmap(bitmap, inputWidth, inputHeight);

        // Normalize the bitmap
        float[][][][] input = new float[1][inputWidth][inputHeight][3];
        for (int x = 0; x < inputWidth; x++) {
            for (int y = 0; y < inputHeight; y++) {
                int pixel = bitmap.getPixel(x, y);
                input[0][x][y][0] = (Color.red(pixel) - 127.5f) / 127.5f;
                input[0][x][y][1] = (Color.green(pixel) - 127.5f) / 127.5f;
                input[0][x][y][2] = (Color.blue(pixel) - 127.5f) / 127.5f;
            }
        }

        TensorBuffer outputBuffer = TensorBuffer.createFixedSize(new int[]{1, labels.size()}, DataType.FLOAT32);
        interpreter.run(input, outputBuffer.getBuffer().rewind());

        float[] confidences = outputBuffer.getFloatArray();
        int maxIndex = 0;
        float maxConfidence = 0.0f;
        for (int i = 0; i < confidences.length; i++) {
            if (confidences[i] > maxConfidence) {
                maxConfidence = confidences[i];
                maxIndex = i;
            }
        }

        return labels.get(maxIndex);
    }
}
