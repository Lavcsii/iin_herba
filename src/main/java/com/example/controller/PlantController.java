/*
* File: PlantController.java
* Author: Fazekas Laura
* Copyright: 2026, Fazekas Laura
* Group: Szoft II-N
* Date: 2026.01.11
* Github: https://github.com/Lavcsii/
* Licenc: MIT
 */

package com.example.controller;

import java.util.List;

import com.example.model.Plant;
import com.example.service.ApiService;
import com.example.view.PlantView;

public class PlantController {

    private final ApiService service;
    private final PlantView view;

    public PlantController() {
        service = new ApiService();
        view = new PlantView();
    }

    public void run() {
        try {
            List<Plant> plants = service.getPlants();
            view.showPlants(plants);
        } catch (Exception e) {
            view.showError(e.getMessage());
        }
    }
}
