package com.example.vitacapture;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.vitacapture.models.ItemDescModel;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.w3c.dom.Text;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class DisplayItemActivity extends AppCompatActivity {

    private TfLiteModel tfLiteModel;
    private ItemDescModel itemDescModel;

    private String[] pros;
    private String[] cons;
    private String[] avoid;

    String bulletPointsTextPros;
    String bulletPointsTextCons;
    String bulletPointsTextAvoid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display_item);

        ImageView imageView = findViewById(R.id.captured_image_view);
        TextView resultTextView = findViewById(R.id.item_name_text_view);
        TextView prosTextView = findViewById(R.id.pros_text_view);
        TextView consTextView = findViewById(R.id.cons_text_view);
        TextView avoidTextView = findViewById(R.id.avoid_text_view);

        String imageUriString = getIntent().getStringExtra("imageUri");
        if (imageUriString != null) {
            Uri imageUri = Uri.parse(imageUriString);
            try {
                InputStream inputStream = getContentResolver().openInputStream(imageUri);
                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                imageView.setImageBitmap(bitmap);

                // Load the model and classify the image
                tfLiteModel = new TfLiteModel(this, "model.tflite", "labels.txt");
                String result = tfLiteModel.classifyImage(bitmap);
                resultTextView.setText(result);


                try {
//                    String filePath = "assets/desc.json"; // Update with your file path
//                    StringBuilder jsonStringBuilder = new StringBuilder();
//                    BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath));
//                    String line;
//                    while ((line = bufferedReader.readLine()) != null) {
//                        jsonStringBuilder.append(line);
//                    }
//                    bufferedReader.close();

                    // Parse JSON data
                    JSONArray items = FruitVegetableInfo.loadJSONArrayFromAsset(this, "desc.json");
                    if (items != null) {
                        FruitVegetableInfo fruitVegetableInfo = new FruitVegetableInfo(items);
                        itemDescModel =  fruitVegetableInfo.getItemInfo(result); // Pass the name of the fruit or vegetable here
                    }
                    pros = itemDescModel.getPros();
                    cons = itemDescModel.getCons();
                    avoid = itemDescModel.getAvoid();
                    if(pros.length !=0 && cons.length!=0 && avoid.length!=0) {
                        bulletPointsTextPros = buildBulletPoints(pros);
                        bulletPointsTextCons = buildBulletPoints(cons);
                        bulletPointsTextAvoid = buildBulletPoints(avoid);
                        prosTextView.setText(bulletPointsTextPros);
                        consTextView.setText(bulletPointsTextCons);
                        avoidTextView.setText(bulletPointsTextAvoid);
                    }
                    else {
                        prosTextView.setText("Not Found");
                        consTextView.setText("Not Found");
                        avoidTextView.setText("Not Found");
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            // Handle the error case where the image URI is not passed properly
        }
    }
    public static String buildBulletPoints(String[] strings) {
        StringBuilder stringBuilder = new StringBuilder();

        for (String str : strings) {
            stringBuilder.append("• ").append(str).append("\n");
        }

        return stringBuilder.toString();
    }
}
