/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.carrera;

import java.time.Duration;
import javax.swing.JTextArea;


public class ThreadRunner extends Thread{
    private Runner corredor;
    private JTextArea resultados;
    private int posicion=1;
    public ThreadRunner(Runner pCorredor, JTextArea pResultado){
        setNombre(pCorredor);
        setResultados(pResultado);
        
    }

    public Runner getCorredor() {
        return corredor;
    }

    public void setNombre(Runner corredor) {
        this.corredor = corredor;
    }

    public JTextArea getResultados() {
        return resultados;
    }

    public void setResultados(JTextArea resultados) {
        this.resultados = resultados;
    }
    @Override
    public void run(){
        try{
            Thread.sleep(corredor.getSpeed()*1000);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        resultados.setText(posicion + ".- " + corredor.getName() + " Tiempo: " + corredor.getSpeed() + " segundos ");
    }
}
