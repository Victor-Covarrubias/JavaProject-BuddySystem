/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ajustes;

//import java.awt.Color;
//import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
//import java.util.logging.Level;
//import java.util.logging.Logger;
import javax.swing.JOptionPane;
//import javax.swing.text.Document;


/**
 *
 * @author victo
 */
public class Bloques {
    //Estos tres arreglos guardan la información de los bloques para primer ajuste
    //Se almacena el tamaño del bloque, el espacio usado, el espacio libre y la partición
    public static int[] tamanio1 = new int[10];
    public static int[] usado1 = new int[10];
    public static float[] libre1 = new float[10];
    public static float[] partition1 = new float[10];
    //Esto guarda lo mismo pero para el proximo ajuste
    public static int[] tamanio2 = new int[10];
    public static int[] usado2 = new int[10];
    public static float[] libre2 = new float[10];
    public static float[] partition2 = new float[10];
    //Esto guarda para el mejor ajuste
    public static int[] tamanio3 = new int[10];
    public static int[] usado3 = new int[10];
    public static float[] libre3 = new float[10];
    public static float[] partition3 = new float[10];
    
    
    
    //Almacenamos un contador para los ids de los procesos y el total de espacio en la memoria
    public static int ids = 0;
    public static int total = 0;
    //Aqui almacenamos los procesos que son creados en cada ajuste
    public static ArrayList<Proceso> procesosPri = new ArrayList<>();
    public static ArrayList<Proceso> procesosM = new ArrayList<>();
    public static ArrayList<Proceso> procesosProx = new ArrayList<>();
    //public static ArrayList<Proceso> cola = new ArrayList<>();
    
    public static void BloquesAsignacion(){
        Random rnd = new Random();
        //Inicializamos los tamaños de los bloques en aleatorio
        //Elespacio libre sera igual al tamaño en un principio
        //y el espacio usado sera de 0
        tamanio1[0] = rnd.nextInt(81)+20;
        tamanio1[1] = rnd.nextInt(81)+20;
        tamanio1[2] = rnd.nextInt(81)+20;
        tamanio1[3] = rnd.nextInt(81)+20;
        tamanio1[4] = rnd.nextInt(81)+20;
        tamanio1[5] = rnd.nextInt(81)+20;
        tamanio1[6] = rnd.nextInt(81)+20;
        tamanio1[7] = rnd.nextInt(81)+20;
        tamanio1[8] = rnd.nextInt(81)+20;
        tamanio1[9] = rnd.nextInt(81)+20;
        for (int i = 0; i < 10; i++) {
            total += tamanio1[i];
        }
        
        
        for (int i = 0; i < 10; i++) {
           usado1[i] = 0;
           libre1[i] = tamanio1[i];
        }
        for (int i = 0; i < 10; i++) {
            tamanio2[i]=tamanio1[i];
            tamanio3[i]=tamanio1[i];
        }
        
        for (int i = 0; i < 10; i++) {
            usado2[i]=0;
            libre2[i]=tamanio2[i];
        }
        for (int i = 0; i < 10; i++) {
            usado3[i]=0;
            libre3[i]=tamanio3[i];
        }
        
        AjustesV.jLabel1.setText(Integer.toString(tamanio1[0]));
        AjustesV.jLabel2.setText(Integer.toString(tamanio1[1]));
        AjustesV.jLabel3.setText(Integer.toString(tamanio1[2]));
        AjustesV.jLabel4.setText(Integer.toString(tamanio1[3]));
        AjustesV.jLabel5.setText(Integer.toString(tamanio1[4]));
        AjustesV.jLabel6.setText(Integer.toString(tamanio1[5]));
        AjustesV.jLabel7.setText(Integer.toString(tamanio1[6]));
        AjustesV.jLabel8.setText(Integer.toString(tamanio1[7]));
        AjustesV.jLabel9.setText(Integer.toString(tamanio1[8]));
        AjustesV.jLabel10.setText(Integer.toString(tamanio1[9]));
        
        AjustesV.jLabel13.setText(Integer.toString(tamanio1[0]));
        AjustesV.jLabel14.setText(Integer.toString(tamanio1[1]));
        AjustesV.jLabel15.setText(Integer.toString(tamanio1[2]));
        AjustesV.jLabel16.setText(Integer.toString(tamanio1[3]));
        AjustesV.jLabel17.setText(Integer.toString(tamanio1[4]));
        AjustesV.jLabel18.setText(Integer.toString(tamanio1[5]));
        AjustesV.jLabel19.setText(Integer.toString(tamanio1[6]));
        AjustesV.jLabel20.setText(Integer.toString(tamanio1[7]));
        AjustesV.jLabel21.setText(Integer.toString(tamanio1[8]));
        AjustesV.jLabel22.setText(Integer.toString(tamanio1[9]));
        
        AjustesV.jLabel23.setText(Integer.toString(tamanio1[0]));
        AjustesV.jLabel24.setText(Integer.toString(tamanio1[1]));
        AjustesV.jLabel25.setText(Integer.toString(tamanio1[2]));
        AjustesV.jLabel26.setText(Integer.toString(tamanio1[3]));
        AjustesV.jLabel27.setText(Integer.toString(tamanio1[4]));
        AjustesV.jLabel28.setText(Integer.toString(tamanio1[5]));
        AjustesV.jLabel29.setText(Integer.toString(tamanio1[6]));
        AjustesV.jLabel30.setText(Integer.toString(tamanio1[7]));
        AjustesV.jLabel31.setText(Integer.toString(tamanio1[8]));
        AjustesV.jLabel32.setText(Integer.toString(tamanio1[9]));
        
        
    }
    
    public static int Busqueda(int espacio){
        //En esta función recivimos un valor el cual es el espacio que ocupara el nuevo proceso a ingresar
        //Recorremos todos los bloques y si encuentra uno en el cual el tamaño es mayor al espacio y
        //el libre es mayor al espacio entonces lo asignaremos y retornaremos el bloque en el cual se almacenara
        //También modificamos los contenedores del espacio libre y usado del bloque en especifico
        int pos=0;
        for (int i = 0; i < 10; i++) {
            if(espacio<=tamanio1[i]){
                if(espacio<=libre1[i]){
                    pos = i;
                    libre1[i]-=espacio;
                    usado1[i]+=espacio;
                    break;
                }
            }
        }
        return pos;
    }
    
    public static int Busqueda2(int espacio){
        //En esta función recivimos un valor el cual es el espacio que ocupara el nuevo proceso a ingresar
        //Recorremos todos los bloques y si encuentra uno en el cual el tamaño es mayor al espacio y
        //el libre es mayor al espacio entonces lo asignaremos y retornaremos el bloque en el cual se almacenara
        //En esta ocación no se modifica los contenedores de espacio y libre, solamente es para saber si se puede insertar el bloque
        int pos=10;
        for (int i = 0; i < 10; i++) {
            if(espacio<=tamanio1[i]){
                if(espacio<=libre1[i]){
                    pos = i;
                    break;
                }
            }
        }
        return pos;
    }
    
    public static int BusquedaProximo(int espacio){
        //En esta función buscaremos el bloque para el proximo ajuste
        //Aqui buscamos en el arraylist de proximos el ultimo proceso ingresado
        //e iniciamos un for que recorra desde esa posición hasta menor de 10
        //Aqui si ajustamos los contenedores de memoria
        int pos = 0;
        Proceso fpos=null;
        for (Proceso p : procesosProx) {
            fpos = p;
        }
        
        if(fpos == null){
            for (int i = 0; i < 10; i++) {
                if(espacio<=tamanio2[i]){
                    if(espacio<=libre2[i]){
                        pos = i;
                        libre2[i]-=espacio;
                        usado2[i]+=espacio;
                        break;
                    }
                }
            }
            
        }else{
            for(int i=fpos.bloque;i<10;i++) {
                if(espacio<=tamanio2[i]){
                    if(espacio<=libre2[i]){
                        pos = i;
                        libre2[i]-=espacio;
                        usado2[i]+=espacio;
                        break;
                    }
                }
            }
        }
        
        
        return pos;
    }
    
    public static int BusquedaMejor(int espacio){
        //Aqui buscamos el mejor ajuste, recorremos una vez todo el arreglo
        //Para buscar un bloque en el cual se desperdicie menos memoria
        //Despues recorremos nuevamente el arreglo para llegar a esa posición y 
        //En ese momento reajustamos los espacios en memoria 
        int pos = 0;
        float menor = Integer.MAX_VALUE;
        for (int i = 0; i < 10; i++) {
            if(espacio<=tamanio3[i]){
                if(espacio<=libre3[i]){
                    if(menor>(libre3[i]-espacio)){
                        menor = libre3[i]-espacio;
                    }
                }
            }
        }
        
        for (int i = 0; i < 10; i++) {
            if(menor == libre3[i]-espacio){
                pos = i;
                libre3[i]-=espacio;
                usado3[i]+=espacio;
                break;
            }
        }
        return pos;
    }
    
    
    
    public static void Borrar(int id){
        //Para borrar una función recibimos un id, con un for recorremos todos los objetos en la lista procesosPri
        //si el id del proceso coincide con el id recibido y el boleano "activo" es true entonces realizamos la modificación
        //modificamos los bloques de memoria, desactivamos la opción "activo" y reajustamos los valores en las progress bar
        //también mandamos llamar la función borrarTabla
        boolean encontrado = false;
        for (Proceso p : procesosPri) {
            if(p.id==id && p.activo==true){
                
                encontrado=true;
                usado1[p.bloque]-=p.tamanio;
                libre1[p.bloque]+=p.tamanio;
                p.activo=false;
                
                float value=Bloques.usado1[p.bloque];
                
                AjustesV.borrarTabla(p.id, p.tamanio, p.bloque, p.activo);
                
                switch(p.bloque){
                    case 0:
                        value = (value/20)*100;
                        
                        AjustesV.jProgressBar0.setValue((int)value);
                        break;
                    case 1:
                        value = (value/20)*100;
                        
                        AjustesV.jProgressBar1.setValue((int)value);
                        break;
                    case 2:
                        value = (value/30)*100;
                        
                        AjustesV.jProgressBar2.setValue((int)value);
                        break;
                    case 3:
                        value = (value/40)*100;
                        
                        AjustesV.jProgressBar3.setValue((int)value);
                        break;
                    case 4:
                        value = (value/50)*100;
                        
                        AjustesV.jProgressBar4.setValue((int)value);
                        break;
                    case 5:
                        value = (value/60)*100;
                        
                        AjustesV.jProgressBar5.setValue((int)value);
                        break;
                    case 6:
                        value = (value/80)*100;
                        
                        AjustesV.jProgressBar6.setValue((int)value);
                        break;
                    case 7:
                        value = (value/90)*100;
                       
                        AjustesV.jProgressBar7.setValue((int)value);
                        break;
                    case 8:
                        value = (value/100)*100;
                        
                        AjustesV.jProgressBar8.setValue((int)value);
                        break;
                    case 9:
                        value = (value/110)*100;
                        
                        AjustesV.jProgressBar9.setValue((int)value);
                        break;
                    default:
                        break;
                }
                
            }
            
        }
        if(!encontrado){
                JOptionPane.showMessageDialog(null, "El proceso con id "+id+" no existe o esta inactivo", "Alerta", 
            JOptionPane.ERROR_MESSAGE);
        }
    
    }
    
    public static void Borrar2(int id){
        //Para borrar una función recibimos un id, con un for recorremos todos los objetos en la lista procesos prox
        //si el id del proceso coincide con el id recibido y el boleano "activo" es true entonces realizamos la modificación
        //modificamos los bloques de memoria, desactivamos la opción "activo" y reajustamos los valores en las progress bar
        //también mandamos llamar la función borrarTabla
        boolean encontrado = false;
        for (Proceso p : procesosProx) {
            if(p.id==id && p.activo==true){
                
                encontrado=true;
                usado2[p.bloque]-=p.tamanio;
                libre2[p.bloque]+=p.tamanio;
                p.activo=false;
                
                float value=Bloques.usado2[p.bloque];
                
                AjustesV.borrarTabla(p.id, p.tamanio, p.bloque, p.activo);
                
                switch(p.bloque){
                    case 0:
                        value = (value/20)*100;
                        
                        AjustesV.jProgressBar10.setValue((int)value);
                        break;
                    case 1:
                        value = (value/20)*100;
                        
                        AjustesV.jProgressBar11.setValue((int)value);
                        break;
                    case 2:
                        value = (value/30)*100;
                        
                        AjustesV.jProgressBar12.setValue((int)value);
                        break;
                    case 3:
                        value = (value/40)*100;
                        
                        AjustesV.jProgressBar13.setValue((int)value);
                        break;
                    case 4:
                        value = (value/50)*100;
                        
                        AjustesV.jProgressBar14.setValue((int)value);
                        break;
                    case 5:
                        value = (value/60)*100;
                        
                        AjustesV.jProgressBar15.setValue((int)value);
                        break;
                    case 6:
                        value = (value/80)*100;
                        
                        AjustesV.jProgressBar16.setValue((int)value);
                        break;
                    case 7:
                        value = (value/90)*100;
                        
                        AjustesV.jProgressBar17.setValue((int)value);
                        break;
                    case 8:
                        value = (value/100)*100;
                        
                        AjustesV.jProgressBar18.setValue((int)value);
                        break;
                    case 9:
                        value = (value/110)*100;
                        
                        AjustesV.jProgressBar19.setValue((int)value);
                        break;
                    default:
                        break;
                }
                
            }
            
        }
        
    
    }
    
    public static void Borrar3(int id){
        //Para borrar una función recibimos un id, con un for recorremos todos los objetos en la lista procesosM
        //si el id del proceso coincide con el id recibido y el boleano "activo" es true entonces realizamos la modificación
        //modificamos los bloques de memoria, desactivamos la opción "activo" y reajustamos los valores en las progress bar
        //también mandamos llamar la función borrarTabla
        boolean encontrado = false;
        for (Proceso p : procesosM) {
            if(p.id==id && p.activo==true){
                
                encontrado=true;
                usado3[p.bloque]-=p.tamanio;
                libre3[p.bloque]+=p.tamanio;
                p.activo=false;
                
                float value=Bloques.usado3[p.bloque];
                
                AjustesV.borrarTabla(p.id, p.tamanio, p.bloque, p.activo);
                
                switch(p.bloque){
                    case 0:
                        value = (value/20)*100;
                        
                        AjustesV.jProgressBar20.setValue((int)value);
                        break;
                    case 1:
                        value = (value/20)*100;
                        
                        AjustesV.jProgressBar21.setValue((int)value);
                        break;
                    case 2:
                        value = (value/30)*100;
                        
                        AjustesV.jProgressBar22.setValue((int)value);
                        break;
                    case 3:
                        value = (value/40)*100;
                        
                        AjustesV.jProgressBar23.setValue((int)value);
                        break;
                    case 4:
                        value = (value/50)*100;
                        
                        AjustesV.jProgressBar24.setValue((int)value);
                        break;
                    case 5:
                        value = (value/60)*100;
                        
                        AjustesV.jProgressBar25.setValue((int)value);
                        break;
                    case 6:
                        value = (value/80)*100;
                       
                        AjustesV.jProgressBar26.setValue((int)value);
                        break;
                    case 7:
                        value = (value/90)*100;
                        
                        AjustesV.jProgressBar27.setValue((int)value);
                        break;
                    case 8:
                        value = (value/100)*100;
                        
                        AjustesV.jProgressBar28.setValue((int)value);
                        break;
                    case 9:
                        value = (value/110)*100;
                        
                        AjustesV.jProgressBar29.setValue((int)value);
                        break;
                    default:
                        break;
                }
                
            }
            
        }
        
    
    }

}
