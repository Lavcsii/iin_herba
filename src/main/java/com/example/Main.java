/*
* File: Main.java
* Author: Fazekas Laura
* Copyright: 2026, Fazekas Laura
* Group: Szoft II-N
* Date: 2026.01.11
* Github: https://github.com/Lavcsii/
* Licenc: MIT
 */

package com.example;

import com.example.controller.PlantController;

public class Main {
    public static void main(String[] args) {
        System.out.println("Herba");
        PlantController controller = new PlantController();
        controller.run();
    }
}