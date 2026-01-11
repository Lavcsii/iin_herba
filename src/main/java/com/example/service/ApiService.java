/*
* File: ApiService.java
* Author: Fazekas Laura
* Copyright: 2026, Fazekas Laura
* Group: Szoft II-N
* Date: 2026.01.11
* Github: https://github.com/Lavcsii/
* Licenc: MIT
 */

package com.example.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import com.example.model.Plant;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;

public class ApiService {

    private static final String API_URL = "http://localhost:8000/api/herbs";

    public List<Plant> getPlants() throws Exception {
        URL url = new URL(API_URL);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream())
        );

        StringBuilder response = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            response.append(line);
        }

        br.close();

        Gson gson = new Gson();

        JsonObject root = gson.fromJson(response.toString(), JsonObject.class);
        return gson.fromJson(
                root.getAsJsonArray("data"),
                new TypeToken<List<Plant>>(){}.getType()
        );
    }
}
