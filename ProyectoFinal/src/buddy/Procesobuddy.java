/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buddy;

/**
 *
 * @author victo
 */
public class Procesobuddy {//para que los procesos sean identificables entre si usare objetos
    int tamaño;
    int id;
    int bloq;//para saber el tamaño del bloque en el que se ecuentra
    int posbloq;//para saber cual bloque de ese tamaño es el que ocupa
    double fragmentacion;//para guardar el espacio sobrante de cada proceso
}
