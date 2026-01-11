/*
* File: PlantView.java
* Author: Fazekas Laura
* Copyright: 2026, Fazekas Laura
* Group: Szoft II-N
* Date: 2026.01.11
* Github: https://github.com/Lavcsii/
* Licenc: MIT
 */

package com.example.view;

import java.util.List;
import com.example.model.Plant;

public class PlantView {

    public void showPlants(List<Plant> plants) {
        System.out.println("ID | Név");
        System.out.println("------------------");

        for (Plant p : plants) {
            System.out.println(p.getId() + " | " + p.getName());
        }
    }

    public void showError(String message) {
        System.out.println("Hiba: " + message);
    }
}
