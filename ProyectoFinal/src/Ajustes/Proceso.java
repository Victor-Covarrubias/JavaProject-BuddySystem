/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ajustes;

//import java.awt.BorderLayout;
//import java.awt.Color;
//import java.awt.Graphics;
//import javax.swing.JPanel;


/**
 *
 * @author victo
 */
public class Proceso {
    //Clase para ejecutar un objeto de procesos
    int tamanio=0;
    int bloque;
    int id;
    boolean activo;
    int ajuste;
    boolean cola = false;
    
    //Como variables tenemos el tamanño, el bloque, la id, un boleano de activo o inactivo
    //un valor del ajuste en el cual esta
    //y un booleano de si se encuentra en cola
    
    public void insertarPri(){
        //En esta función insertamos el proceso en la arraylist procesosPri y despues modificamos las progressbar
        //relacionadas al bloque de memoria de primer ajuste
        Bloques.procesosPri.add(this);
        ajuste = 1;
        float value=Bloques.usado1[bloque];
        
        
        switch(bloque){
            case 0:
                //a la progressBar le tenemos que asignar un valor para mostrarlo en pantalla
                //este valor lo sacamos del bloque en el que se encuentra el proceso, 
                //y el valor lo dividimos entre el tamaño del bloque y lo multiplicamos por 100
                //esto igual para los demas insercciones 
                value = (value/Bloques.tamanio1[0])*100;
                
                AjustesV.jProgressBar0.setValue((int)value);
                break;
            case 1:
                value = (value/Bloques.tamanio1[1])*100;
                
                AjustesV.jProgressBar1.setValue((int)value);
                break;
            case 2:
                value = (value/Bloques.tamanio1[2])*100;
                
                AjustesV.jProgressBar2.setValue((int)value);
                break;
            case 3:
                value = (value/Bloques.tamanio1[3])*100;
                
                AjustesV.jProgressBar3.setValue((int)value);
                break;
            case 4:
                value = (value/Bloques.tamanio1[4])*100;
                
                AjustesV.jProgressBar4.setValue((int)value);
                break;
            case 5:
                value = (value/Bloques.tamanio1[5])*100;
                
                AjustesV.jProgressBar5.setValue((int)value);
                break;
            case 6:
                value = (value/Bloques.tamanio1[6])*100;
                
                AjustesV.jProgressBar6.setValue((int)value);
                break;
            case 7:
                value = (value/Bloques.tamanio1[7])*100;
                
                AjustesV.jProgressBar7.setValue((int)value);
                break;
            case 8:
                value = (value/Bloques.tamanio1[8])*100;
                
                AjustesV.jProgressBar8.setValue((int)value);
                break;
            case 9:
                value = (value/Bloques.tamanio1[9])*100;
                
                AjustesV.jProgressBar9.setValue((int)value);
                break;
            default:
                break;
        }
    }
    
    public void insertarPro(){
        //En esta función insertamos el proceso en la arraylist procesoProx y despues modificamos las progressbar
        //relacionadas al bloque de memoria de proximo ajuste
        
        Bloques.procesosProx.add(this);
        ajuste = 2;
        float value=Bloques.usado2[bloque];
        
        
        switch(bloque){
            case 0:
                value = (value/Bloques.tamanio1[0])*100;
                
                AjustesV.jProgressBar10.setValue((int)value);
                break;
            case 1:
                value = (value/Bloques.tamanio1[1])*100;
                
                AjustesV.jProgressBar11.setValue((int)value);
                break;
            case 2:
                value = (value/Bloques.tamanio1[2])*100;
                
                AjustesV.jProgressBar12.setValue((int)value);
                break;
            case 3:
                value = (value/Bloques.tamanio1[3])*100;
                
                AjustesV.jProgressBar13.setValue((int)value);
                break;
            case 4:
                value = (value/Bloques.tamanio1[4])*100;
                
                AjustesV.jProgressBar14.setValue((int)value);
                break;
            case 5:
                value = (value/Bloques.tamanio1[5])*100;
                
                AjustesV.jProgressBar15.setValue((int)value);
                break;
            case 6:
                value = (value/Bloques.tamanio1[6])*100;
                
                AjustesV.jProgressBar16.setValue((int)value);
                break;
            case 7:
                value = (value/Bloques.tamanio1[7])*100;
                
                AjustesV.jProgressBar17.setValue((int)value);
                break;
            case 8:
                value = (value/Bloques.tamanio1[8])*100;
                
                AjustesV.jProgressBar18.setValue((int)value);
                break;
            case 9:
                value = (value/Bloques.tamanio1[9])*100;
                
                AjustesV.jProgressBar19.setValue((int)value);
                break;
            default:
                break;
        }
        
        
    }
    
    public void insertarM(){
        //En esta función insertamos el proceso en la arraylist procesosM y despues modificamos las progressbar
        //relacionadas al bloque de memoria de mejor ajuste
        Bloques.procesosM.add(this);
        ajuste = 3;
        float value=Bloques.usado3[bloque];
        
        
        switch(bloque){
            case 0:
                value = (value/Bloques.tamanio1[0])*100;
                
                AjustesV.jProgressBar20.setValue((int)value);
                break;
            case 1:
                value = (value/Bloques.tamanio1[1])*100;
               
                AjustesV.jProgressBar21.setValue((int)value);
                break;
            case 2:
                value = (value/Bloques.tamanio1[2])*100;
                
                AjustesV.jProgressBar22.setValue((int)value);
                break;
            case 3:
                value = (value/Bloques.tamanio1[3])*100;
                
                AjustesV.jProgressBar23.setValue((int)value);
                break;
            case 4:
                value = (value/Bloques.tamanio1[4])*100;
                
                AjustesV.jProgressBar24.setValue((int)value);
                break;
            case 5:
                value = (value/Bloques.tamanio1[5])*100;
                
                AjustesV.jProgressBar25.setValue((int)value);
                break;
            case 6:
                value = (value/Bloques.tamanio1[6])*100;
                
                AjustesV.jProgressBar26.setValue((int)value);
                break;
            case 7:
                value = (value/Bloques.tamanio1[7])*100;
                
                AjustesV.jProgressBar27.setValue((int)value);
                break;
            case 8:
                value = (value/Bloques.tamanio1[8])*100;
                
                AjustesV.jProgressBar28.setValue((int)value);
                break;
            case 9:
                value = (value/Bloques.tamanio1[9])*100;
                
                AjustesV.jProgressBar29.setValue((int)value);
                break;
            default:
                break;
        }
    }
    
}
