/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.carrera;

import java.util.Random;


public class Runner{
    private String name;
    private int speed;
    
    public Runner(String pName){
        setName(pName);
        Random random = new Random();
        int velocidad = random.nextInt(31); 
        setSpeed(velocidad);
    }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getSpeed() {
            return speed;
        }

        public void setSpeed(int speed) {
            this.speed = speed;
        }
    
   
}
