package com.example.vitacapture;

import android.content.Context;
import android.util.Log;

import com.example.vitacapture.models.ItemDescModel;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
public class FruitVegetableInfo {

    private JSONArray items;
    String[] pros;
    String[] cons;
    String[] avoid;
    public FruitVegetableInfo(JSONArray items) {
        this.items = items;
    }

    public ItemDescModel getItemInfo(String itemName) {
        try {
            for (int i = 0; i < items.length(); i++) {
                JSONObject item = items.getJSONObject(i);
                if (item.getString("name").equalsIgnoreCase(itemName)) {
                    JSONArray prosArray = item.getJSONArray("pros");
                    JSONArray consArray = item.getJSONArray("cons");
                    JSONArray avoidArray = item.getJSONArray("avoid");

                    pros = jsonArrayToStringArray(prosArray);
                    cons = jsonArrayToStringArray(consArray);
                    avoid = jsonArrayToStringArray(avoidArray);

                    // Now you have the pros, cons, and avoid lists for the item
                    System.out.println("Pros: " + arrayToString(pros));
                    System.out.println("Cons: " + arrayToString(cons));
                    System.out.println("Avoid: " + arrayToString(avoid));
                }
            }
            System.out.println("Item not found in the dataset.");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return new ItemDescModel(pros,cons,avoid);
    }

    private String[] jsonArrayToStringArray(JSONArray jsonArray) throws JSONException {
        String[] stringArray = new String[jsonArray.length()];
        for (int i = 0; i < jsonArray.length(); i++) {
            stringArray[i] = jsonArray.getString(i);
        }
        return stringArray;
    }

    private String arrayToString(String[] array) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String item : array) {
            stringBuilder.append(item).append("\n");
        }
        return stringBuilder.toString();
    }

    public static JSONArray loadJSONArrayFromAsset(Context context, String fileName) {
        try {
            InputStream inputStream = context.getAssets().open(fileName);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder stringBuilder = new StringBuilder();
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                stringBuilder.append(line);
            }
            bufferedReader.close();
            String jsonString = stringBuilder.toString();
            return new JSONArray(jsonString);
        } catch (IOException | JSONException e) {
            e.printStackTrace();
            Log.e("JSON", "Error reading JSON file: " + e.getMessage());
            return null;
        }
    }

}
