package com.example.moviedatabase;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.util.ArrayList;

public class JsonUtils {

    public static ArrayList<Movie> loadMovies(Context context) {
        ArrayList<Movie> movieList = new ArrayList<>();

        try {
            InputStream is = context.getAssets().open("movies.json");
            int size = is.available();

            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String json = new String(buffer, "UTF-8");

            JSONArray array = new JSONArray(json);

            for (int i = 0; i < array.length(); i++) {
                try {
                    JSONObject obj = array.getJSONObject(i);

                    String title = obj.optString("title", null);
                    String year = obj.optString("year", null);
                    String genre = obj.optString("genre", null);
                    String poster = obj.optString("poster", null);

                    // invalid year kontrolü
                    if (year != null) {
                        try {
                            Integer.parseInt(year);
                        } catch (Exception e) {
                            year = "Invalid Year";
                        }
                    }

                    movieList.add(new Movie(title, year, genre, poster));

                } catch (Exception e) {
                    // tek movie bozuksa atla
                    e.printStackTrace();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return movieList;
    }
}