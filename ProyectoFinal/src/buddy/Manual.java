/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buddy;
import java.awt.*; //Abstract Window Toolkit - una de las primeras herramientas, ya casi no se usa

//para los mensajes
//Depende de la plataforma (SO) (en cuanto a controles)
import javax.swing.*;//javax significa extension - Independente de la plataforma
import java.awt.event.*;
import java.io.IOException;
import javax.swing.event.*;//accion con el mouse, este se pone porque java.swing tambien tiene un event

import static java.lang.System.exit;//para el boton salir
//import static javax.swing.WindowConstants.EXIT_ON_CLOSE;//para que se cierre el programa si se cierra la pestaña
import java.util.Random;//para las cantidades aleatorias, en este caso como es el modo manual solo se usara para los colores
import java.util.ArrayList;//para los procesos
import java.text.DecimalFormat;//para mostrar la fragmentacion con solo dos numeros despues del punto
/**
 *
 * @author victo
 */
public class Manual extends JFrame implements KeyListener, ChangeListener, ActionListener{//se implementan algunas interfaces que nos permiten interactuar por medio de botones, etc
    //atributos
    JPanel panel, panel2, panel3;
    JTextArea taN1, taN2;//text area
    JTextField tf;
    JSlider deslizante;//para la cantidad quie ocupara el proceso
    JButton insertar, quitar;
    JComboBox<String> aquitar;//jcombobox para las opciones a eliminar
    static Manual marco;//para crear la ventana del tipo de la clase
    //variables para el sistema manual
    Random rnd = new Random();
    static int memoriamanual;
    double frag=0;//total de fragmentacion
    DecimalFormat formato = new DecimalFormat("#.##");
    int identificacion=1;//esta ira avanzando para que las id no se repitan, empiezan en 1 ya que cuando los bloques no estan ocupados usan el 0
    int tamaños[];//para saber que tamaños estan disponibles
    int canttamaños[];//para saber cuantos bloques hay de determinado tamaño
    int ocupados[];
    int tam[];//para saber el tamaño de cada bloque
    //para los colores
    int R[];
    int G[];
    int B[];
    //array para saber que posicion de x tendra el bloque a añadir o a borrar asi sera mas facil
    int x[];
    //lista de procesos en memoria
    ArrayList <Procesobuddy> Procesos = new ArrayList<>();//arraylist del tipo de la clase de los procesos
    //cola de espera
    ArrayList <Procesobuddy> Esperacorta = new ArrayList<>();//arraylist del tipo de la clase de los procesos
    ArrayList <Procesobuddy> Esperamediana = new ArrayList<>();//arraylist del tipo de la clase de los procesos
    ArrayList <Procesobuddy> Esperalarga = new ArrayList<>();//arraylist del tipo de la clase de los procesos
    //lista del total de procesos creados
    ArrayList <Procesobuddy> totalprocesos = new ArrayList<>();//arraylist del tipo de la clase de los procesos
    public Manual(){//constructor vacio
        
    }
    public void inicio(){//para la memoria etc.
        memoriamanual = solicitarmemoria();//se manda llamar un metodo que pedira la cantidad de memoria
        if(memoriamanual==5000){//si se retorno 5000
            //se hace el proceso de regresar al menu principal
            marco.dispose();
            marco.dispose();//se quita la ventana para que al ir de nuevo a el menu principal no se cree una aparte
            Buddy obj = new Buddy();//se crea un objeto de la clase principal para volver al inicio
            obj.sistemabuddy();//se usa el metodo sistemabuddy para empezar de nuevo en el menu
        }
        int numdiv = divisiones(memoriamanual);//se consigue el numero de veces que se puede dividir entre 2
        tamaños = new int[numdiv];//se le asigna el tamaño de las divisiones
        canttamaños = new int[numdiv];//se le asigna el tamaño de las divisiones
        llenartamaños();
    }
    
    public void buddymanual(){//metodo para la creacion de la ventana
        //Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();//ver que tamaño tiene la ventana
        marco = new Manual();//se crea el objeto      
        //marco.setExtendedState(JFrame.MAXIMIZED_BOTH);
        marco.setTitle("Buddy");// metodo de JFrame
        marco.setUndecorated(true);///para que me deje cambiarle el color al fondo
        marco.setBackground(new Color(0,0,0,200));//solo pude cambiarlo con este formato que proporciona una ligera trasparencia
        //marco.setExtendedState(JFrame.MAXIMIZED_BOTH);
        marco.setSize(1400,850);
        marco.setLocationRelativeTo(null);//para centrar la ventana
        marco.setVisible(true);//mostrar la ventana
        marco.inicio();
        marco.memoria();//se añaden las cosas a la ventana (panel)
    }
    
    public void memoria(){
        setDefaultCloseOperation(EXIT_ON_CLOSE); //EXIT_ON_CLOSE Es una enumeracion, es para que deje de correr el programa (termina la ejecucion al cerrar la ventana)
        Container ventana = getContentPane();
        ventana.setLayout(new FlowLayout());//ADMINISTRADOR DE CONTENIDO, FlowLayout los acomoda como van llegando donde caben
        //Colocar los objtos en la ventana.
        //PANEL
        panel = new Fondo();//ahora el panel se crea de forma diferente usando una clase creada por mi que esta en la parte de hasta abajo de esta clase();
        panel.setPreferredSize(new Dimension(1400,300));//tamaño del panel
        panel.setOpaque(false);//para que no se vea
        ventana.add(panel);//se añade a la ventana
        
        addKeyListener(this);//toda la ventana se suscribe al keylistener
        //para el jtextarea
        taN1 = new JTextArea(20,25);//cantidad de columnas (anchura) y cantidad de renglones (altura)
        JScrollPane scrollPane = new JScrollPane(taN1);
        ventana.add(scrollPane);//se añade
        taN1.setFocusable(false);//para que no afecte el keylistener
        taN1.setBackground(Color.black);
        taN1.setForeground(Color.white);
        taN2 = new JTextArea(20,25);//cantidad de columnas (anchura) y cantidad de renglones (altura)
        JScrollPane scrollPane2 = new JScrollPane(taN2);
        ventana.add(scrollPane2);//se añade
        taN2.setFocusable(false);//para que no afecte el keylistener
        taN2.setBackground(Color.black);
        taN2.setForeground(Color.pink);
        panel2 = new JPanel();
        panel2.setPreferredSize(new Dimension(800,320));
        panel2.setOpaque(false);
        ventana.add(panel2);
        //panel adicional para hacer una divicion en la ventana y comenzar con las herramientas que permitiran que el procedimiento sea manal
        panel3 = new JPanel();
        panel3.setPreferredSize(new Dimension(1400,50));
        panel3.setOpaque(false);
        ventana.add(panel3);
        //CONFIGURACION DEL DESLIZANTE
        deslizante = new JSlider(JSlider.HORIZONTAL,2,memoriamanual,memoriamanual);//como valor predeterminado tendra la mitad de la memoria y como minimo 2 kb
        ventana.add(deslizante);//se añade a la ventana
        deslizante.addChangeListener(this);//se suscribe
        deslizante.setPaintLabels(true);
        deslizante.setPreferredSize(new Dimension(400,50));
        deslizante.setForeground(Color.white);
        deslizante.setBackground(Color.black);//lo pongo de color negro para que no resalte tanto
        if(memoriamanual<=50){deslizante.setLabelTable(deslizante.createStandardLabels(5));}//las divisiones del deslizante van de 5 en 5
        if(memoriamanual>50 && memoriamanual<=100){deslizante.setLabelTable(deslizante.createStandardLabels(10));}//las divisiones del deslizante van de 10 en 10
        if(memoriamanual>100 && memoriamanual<=500){deslizante.setLabelTable(deslizante.createStandardLabels(100));}//si es mayor iran de 100 en 100
        if(memoriamanual>500){deslizante.setLabelTable(deslizante.createStandardLabels(200));}//si es muy grande iran de 200 a 200
        //el jtextfield que mostrara el valor del deslizante
        tf = new JTextField(5);
        ventana.add(tf);//se añade a la ventana
        tf.setText(deslizante.getValue()+" kb");
        tf.setForeground(Color.white);
        Font font = new Font("Arial", Font.BOLD, 16);
        tf.setFont(font);//tipo de letra del textfield
        tf.setBackground(Color.black);//para que no resalte
        tf.setFocusable(false);//para que no afecte el keylistener
        deslizante.setFocusable(false);//para que no afecte el keylistener
        insertar = new JButton("insertar");
        ventana.add(insertar);//se añade
        insertar.addActionListener(this);
        insertar.setFocusable(false);//para que no afecte el keylistener
        aquitar = new JComboBox();
        aquitar.setBackground(Color.white);
        aquitar.setFocusable(false);//para que no afecte el keylistener
        aquitar.setPreferredSize(new Dimension(100,25));
        ventana.add(aquitar);//añado el combobox
        quitar = new JButton("Quitar");
        ventana.add(quitar);//se añade
        quitar.addActionListener(this);
        quitar.setFocusable(false);//para que no afecte el keylistener
    }

    //metodos para las teclas (para la pausa)
    public void keyPressed(KeyEvent event){
        Graphics papel = panel.getGraphics();//devuelve un objeto de tipo grafics que se guarda en el objeto papel
        int key = event.getKeyCode();
        
        if(key==27){//si es la tecla escape el juego se pausara y se mostraran algunas opciones
            Object[] opciones = { "Continuar", "Reiniciar", "Resporte" ,"Menu Principal", "Salir"};//opciones del menu
            //se guarda laopcion en otro objeto
            int seleccionado=JOptionPane.showOptionDialog(null, "Escoge una opcion", "Pausa",JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,null, opciones, opciones[0]);
            if(seleccionado==0){
                //no hace nada jaja solo se quita el joptionpane
            }
            if(seleccionado==1){
                reiniciar();
            }
            if(seleccionado==2){
                reporte();
            }
            if(seleccionado==3){
                //se hace el proceso de regresar al menu principal
                marco.dispose();//se quita la ventana para que al ir de nuevo a el menu principal no se cree una aparte
                Buddy obj = new Buddy();//se crea un objeto de la clase principal para volver al inicio
                obj.sistemabuddy();//se usa el metodo sistemabuddy para empezar de nuevo en el menu
            }
            if(seleccionado==4){
                try{//para parar el tiempo unos cuantos milisegundos
                    Thread.sleep(600);
                }catch(InterruptedException e){
                    System.out.println("Error"+e);
                }
                exit(0);//terminar el programa
            }
        }
    }
    
    //estos metodos los puse nomas porque al implementar keylistsner era obligatorio ponerlos
    public void keyReleased(KeyEvent event){}
    public void keyTyped(KeyEvent event){}

    //para dibujar el movimiento en las colas
    public void dibujarcolas(Graphics papel2){
        //dibujos de colas
        papel2.setColor(Color.white);
        papel2.fillRect(30, 50, 700, 30);//se dibujara la memoria completa
        papel2.fillRect(30, 140, 700, 30);//se dibujara la memoria completa
        papel2.fillRect(30, 220, 700, 30);//se dibujara la memoria completa
        Font font = new Font("Arial", Font.BOLD, 12);
        Font font2= new Font("Arial", Font.BOLD, 9);
        //cola corta
        int espacio;
        int bloq, pos=0;//para los colores
        for (int i = 0; i < Esperacorta.size(); i++) {//se recorre el arraylist de cola corta
            bloq=Esperacorta.get(i).bloq;//se checa el tamaño
            for (int j = 0; j < tam.length; j++) {//se busca el tamaño y con ello sabremos como en que posicion quedaria
                if(bloq==tam[j]){
                    pos=j;//al saber la posicion tendremos el color del bloque
                }
            }
            if(i<23){//como nomas caben 23 procesos en las colas se checa si llega a esta cantidad
                espacio=30;
                papel2.setFont(font);
                papel2.setColor(new Color(R[pos],G[pos],B[pos]));//uso los arrays de colores para que se vea mejor
                papel2.fillRect(30+(espacio*i), 50, 25, 30);
                papel2.setColor(Color.white);
                papel2.drawString(""+letra(Esperacorta.get(i).id),40+(espacio*i), 70);
            }else{
                espacio=12;
                if(i==23){//se limpia y se imprimen todos los procesos que ya estaban en la cola
                    papel2.fillRect(30, 50, 700, 30);//se dibujara la memoria completa
                    for (int j = 0; j < 23; j++) {//se busca el tamaño y con ello sabremos como en que posicion quedaria
                        papel2.setFont(font2);
                        papel2.setColor(new Color(R[pos],G[pos],B[pos]));//uso los arrays de colores para que se vea mejor
                        papel2.fillRect(30+(espacio*j), 50, 10, 30);
                        papel2.setColor(Color.white);
                        papel2.drawString(""+letra(Esperacorta.get(j).id),30+(espacio*j), 70);
                    }
                }
                papel2.setFont(font2);
                papel2.setColor(new Color(R[pos],G[pos],B[pos]));//uso los arrays de colores para que se vea mejor
                papel2.fillRect(30+(espacio*i), 50, 10, 30);
                papel2.setColor(Color.white);
                papel2.drawString(""+letra(Esperacorta.get(i).id),30+(espacio*i), 70);
            }
        }
        //cola mediana
        for (int i = 0; i < Esperamediana.size(); i++) {//se recorre el arraylist de cola mediana
            bloq=Esperamediana.get(i).bloq;//se checa el tamaño
            for (int j = 0; j < tam.length; j++) {//se busca el tamaño y con ello sabremos como en que posicion quedaria
                if(bloq==tam[j]){
                    pos=j;//al saber la posicion tendremos el color del bloque
                }
            }
            if(i<23){//como nomas caben 23 procesos en las colas se checa si llega a esta cantidad
                espacio=30;
                papel2.setFont(font);
                papel2.setColor(new Color(R[pos],G[pos],B[pos]));//uso los arrays de colores para que se vea mejor
                papel2.fillRect(30+(espacio*i), 140, 25, 30);
                papel2.setColor(Color.white);
                papel2.drawString(""+letra(Esperamediana.get(i).id),40+(espacio*i), 160);
            }else{
                espacio=12;
                if(i==23){//se limpia y se imprimen todos los procesos que ya estaban en la cola
                    papel2.fillRect(30, 140, 700, 30);//se dibujara la memoria completa
                    for (int j = 0; j < 23; j++) {//se busca el tamaño y con ello sabremos como en que posicion quedaria
                        papel2.setFont(font2);
                        papel2.setColor(new Color(R[pos],G[pos],B[pos]));//uso los arrays de colores para que se vea mejor
                        papel2.fillRect(30+(espacio*j), 140, 10, 30);
                        papel2.setColor(Color.white);
                        papel2.drawString(""+letra(Esperamediana.get(j).id),30+(espacio*j), 160);
                    }
                }
                papel2.setFont(font2);
                papel2.setColor(new Color(R[pos],G[pos],B[pos]));//uso los arrays de colores para que se vea mejor
                papel2.fillRect(30+(espacio*i), 140, 10, 30);
                papel2.setColor(Color.white);
                papel2.drawString(""+letra(Esperamediana.get(i).id),30+(espacio*i), 160);
            }
        }
        //cola larga
        for (int i = 0; i < Esperalarga.size(); i++) {//se recorre el arraylist de cola larga
            bloq=Esperalarga.get(i).bloq;//se checa el tamaño
            for (int j = 0; j < tam.length; j++) {//se busca el tamaño y con ello sabremos como en que posicion quedaria
                if(bloq==tam[j]){
                    pos=j;//al saber la posicion tendremos el color del bloque
                }
            }
            if(i<23){//como nomas caben 23 procesos en las colas se checa si llega a esta cantidad
                espacio=30;
                papel2.setFont(font);
                papel2.setColor(new Color(R[pos],G[pos],B[pos]));//uso los arrays de colores para que se vea mejor
                papel2.fillRect(30+(espacio*i), 220, 25, 30);
                papel2.setColor(Color.white);
                papel2.drawString(""+letra(Esperalarga.get(i).id),40+(espacio*i), 240);
            }else{
                espacio=12;
                if(i==23){
                    papel2.fillRect(30, 220, 700, 30);//se dibujara la memoria completa
                    for (int j = 0; j < 23; j++) {//se busca el tamaño y con ello sabremos como en que posicion quedaria
                        papel2.setFont(font2);
                        papel2.setColor(new Color(R[pos],G[pos],B[pos]));//uso los arrays de colores para que se vea mejor
                        papel2.fillRect(30+(espacio*j), 220, 10, 30);
                        papel2.setColor(Color.white);
                        papel2.drawString(""+letra(Esperalarga.get(j).id),30+(espacio*j), 240);
                    }
                }
                papel2.setFont(font2);
                papel2.setColor(new Color(R[pos],G[pos],B[pos]));//uso los arrays de colores para que se vea mejor
                papel2.fillRect(30+(espacio*i), 220, 10, 30);
                papel2.setColor(Color.white);
                papel2.drawString(""+letra(Esperalarga.get(i).id),30+(espacio*i), 240);
            }
        }
        papel2.setColor(Color.white);
        Font font4 = new Font("Arial", Font.BOLD, 12);
        papel2.setFont(font4);
        papel2.drawString("Cola corto plazo",330, 40);//tamaño de memoria total
        papel2.drawString("Cola mediano plazo",320, 130);//tamaño de memoria total
        papel2.drawString("Cola largo plazo",330, 210);//tamaño de memoria total
    }
    //funciones para el comienzo del programa, establcecer los tamaños,etc.
    int divisiones(int tam){//metodo para saber cuantas veces se puede dividir una cantidad entre 2
        int division = tam;
        int contdiv = 0;
        while(division != 0){//se checa que sea uno ya que se ira dividiendo de dos en dos hasta que ya no se pueda
            division/=2;//se divide entre 2
            contdiv++;//para saber cuantas veces el total de memoria se puede dividir entre dos
        }
        return contdiv;
    }
    
    public void llenartamaños(){//funcion para llenar los arreglos
        int div = memoriamanual;
        int contbloq=0, cont=0;//para contar
        int divisiones=1280;//variable que se ira dividiendo comienza como el tamaño total de la barrita que simula la memoria
        for (int i = 0; i < tamaños.length; i++){
            tamaños[i] = div;
            canttamaños[i] = (int)Math.pow(2, i);//para saber cuasntos bloques existen de esa cantidad
            contbloq += (int)Math.pow(2, i);
            div/=2;
        }
        //se les asigna una longitud del tamaño de la sumatoria de bloques existentes
        ocupados = new int[contbloq];
        tam = new int[contbloq];
        R = new int[contbloq];
        G = new int[contbloq];
        B = new int[contbloq];
        x = new int[contbloq];
        for (int i = 0; i < ocupados.length; i++) {//para inicializar ocupados
            ocupados[i] = 0;//se inicializan en 0, lo que significa que no estan siendo usados, si son usados entonces se les pondra la id del proceso que los ocupa
        }
        for (int i = 0; i < canttamaños.length; i++) {//uso el arreglo canttamaños ya que este tiene las veces que se repite cada bloque
            //los colores color1 = r, color2 = g, color3 = b
            //es del 0 al 254 porque es el total de posibles en los rgb sin el 255 ya que si llegan a salir todos en 255 se hara blanco y no se vera la fragmentacion
            int color1 = rnd.nextInt(254 - 0 + 1)+ 0;
            int color2 = rnd.nextInt(254 - 0 + 1)+ 0;
            int color3 = rnd.nextInt(254 - 0 + 1)+ 0;
            for (int j = 0; j < canttamaños[i]; j++) {//de 0 hasta la cantidad de bloques de ese tamaño
                tam[cont] = memoriamanual/canttamaños[i];//por ejemplo cuando i es 0 el valor es 1 por lo que el primer elemento de tan se queda con la memoria completa
                //llenado de rgb se hara aqui para que cada bloque de un mismo tamaño tenga el mismo color
                x[cont]=40+(divisiones*j);//la barra que se dibuja para simular la memoria total tiene como 40 el valor de x po lo que ahi empiezan a dibujarse los bloques, y al multiplicarse la division por j se le ira sumando cada vez mas a este valor dependiendo del bloque 
                R[cont]=color1;
                G[cont]=color2;
                B[cont]=color3;
                cont++;//aumenta el contador
            }
            divisiones/=2;//se divide entre dos
        }
    }
    //funciones para meter y quitar procesos
    public void ocupar(int proceso, Graphics papel){//se pone como ocupado el bloque usado y los que sean divisiones de este ya que no se podrian usar tampoco
        Procesobuddy obj = new Procesobuddy();//se crea el objeto ya que se metera en memoria o en la cola de espera
        boolean control=false;
        //se ponen los atributos que ya conocemos
        obj.id=identificacion;
        obj.tamaño = proceso;
        identificacion++;//aumenta para que no se repita
        if(proceso <= (memoriamanual-memocupada())){//si el proceso menor o igual al espacio sobrante entonces se puede acomodar
            for (int i = 0; i < tamaños.length-1; i++) {//se checa en que bloque se acomodaria
                if(proceso<=tamaños[i]&& proceso>tamaños[i+1]){//se busca el tamaño del bloque a usar
                    obj.bloq = tamaños[i];
                    obj.fragmentacion=(((obj.bloq-obj.tamaño)*100)/obj.bloq)*(0.1);//se saca el porcentaje
                }
            }
            for (int j = 0; j < ocupados.length; j++){
                if(tam[j]==obj.bloq && ocupados[j]==0){//se checa que un bloque de ese tamaño este desocupado
                    if(estansubocupados(j,obj.bloq)==false){//se checa si algun subbloque a ese este ocupado ya que si es asi entonces ese no se puede usar y tendria que usar el siguiente
                        //si cumplio con todo se añade de una vez
                        ocupados[j]=obj.id;//el bloque se ocupa y se le asigna la id del proceso
                        subocupar(j, obj.id, obj.bloq);//tambien se ocupan los bloques de menor valor
                        obj.posbloq = j;//se añade la posicion del bloque a ocupar, lo cual es el ultimo atributo
                        //escritura en el jtextarea
                        taN1.append(" "+letra(obj.id)+" ("+obj.tamaño+"kb) > "+obj.bloq+"kb - sobrante: "+(obj.bloq-obj.tamaño)+"\n");//se escribe en el textarea
                        Procesos.add(obj);//si se cumple todo entonces se añade el proceso a la memoria
                        totalprocesos.add(obj);//este arraylist es para el reporte
                        frag+=obj.fragmentacion;
                        //proceso de dibujo
                        int ancho = (obj.bloq*1280)/memoriamanual;//regla de tres contando como 100% el ancho original de la memoria
                        int anchoproc = ancho-(int)obj.fragmentacion;
                        papel.setColor(new Color(R[obj.posbloq],G[obj.posbloq],B[obj.posbloq]));//aqui como indice de cada uno de los arrays de colores uso la posicion del bloque ya que coinicden los indices del array ocupados con los de R, G  y B
                        papel.fillRect(x[obj.posbloq], 60, anchoproc, 150);
                        //contorno del bloque
                        papel.setColor(Color.black);
                        papel.drawRect(x[obj.posbloq]+1, 61, ancho-2, 148);
                        papel.setColor(Color.white);
                        //nombre del proceso, tamaño del bloque y que porcion del total es ese bloque
                        Font font = new Font("Arial", Font.BOLD, 13);
                        papel.setFont(font);
                        papel.drawString(String.valueOf(letra(obj.id)),x[obj.posbloq]+(anchoproc/2), 110);//la posicion en x es la posicion inicial en x del bloque mas un poco mas dado por el ancho del mismo bloque
                        font = new Font("Arial", Font.ITALIC, 11);
                        papel.setFont(font);
                        papel.drawString(Integer.toString(obj.bloq),x[obj.posbloq]+(anchoproc/2)-5, 170);//la posicion en x es la posicion inicial en x del bloque mas un poco mas dado por el ancho del mismo bloque
                        papel.drawString("kb",x[obj.posbloq]+(anchoproc/2)-5, 190);//la posicion en x es la posicion inicial en x del bloque mas un poco mas dado por el ancho del mismo bloque
                        papel.drawString("T/"+totalentre(obj.bloq),x[obj.posbloq]+(anchoproc/2)-9, 150);//la posicion en x es la posicion inicial en x del bloque mas un poco mas dado por el ancho del mismo bloque
                        control=true;//si cumplio con todo
                        break;//para que ya no se repita el for
                    }
                }
            }
        }
        if(control==false){//si no se pudo acomodar debido a que no habia espacio o que si lo habia no era del bloque necesario para el proceso
            for (int i = 0; i < tamaños.length-1; i++) {//se checa en que bloque se acomodaria, se hace aunque no quepan
                if(proceso<=tamaños[i]&& proceso>tamaños[i+1]){//se busca el tamaño del bloque a usar
                    obj.bloq = tamaños[i];
                    obj.fragmentacion=(((obj.bloq-obj.tamaño)*100)/obj.bloq)*(0.1);//se saca el porcentaje
                }
            }
            if(proceso<memoriamanual/16){//si el proceso cabe un un bloque de 1/16 de la memoria principal o menor entonces se va a la cola de espera corta
                taN1.append(" "+letra(obj.id)+" ("+proceso+"kb) > cola corta\n");//se escribe en el textarea
                Esperacorta.add(obj);
            }else{
                if(proceso<memoriamanual/4){//si el proceso cabe en un bloque de 1/4 o de 1/8
                    taN1.append(" "+letra(obj.id)+" ("+proceso+"kb) > cola mediana\n");//se escribe en el textarea
                    Esperamediana.add(obj);
                }else{//si no es tan pequeño el proceso se va a la de espera larga (1/2 o  toda la memoria)
                    taN1.append(" "+letra(obj.id)+" ("+proceso+"kb) > cola larga\n");//se escribe en el textarea
                    Esperalarga.add(obj);
                }
            }
        }
    }
    
    public void subocupar(int posbloqocupado, int id, int tama){//para ocupar los bloques que estan por dejabo del bloque ocupado
        //por ejemplo si el que se ocupa es el bloque 1 se ocuparan el bloque (3,4), (7,8,9,10), (15,16,17..22)
        //se nota que la diferencia entre 1 y 3 es 2 osea la posicion mas 1 y luego la diferencia entre los siguientes es el doble de la anterior
        //bueno no en si el doble, lo que se duplic es la difeencia entre las diferencias
        //la diferencia entre 1 y 3 es 2, entre 4 y 7 es 3, entre 10 y 15 es 5
        //la diferencia entre 2 y 3 es 1, entre 3 y 5 es dos y esta se ira duplicando, eso es lo que usare para saber cuales ocupar
        //y la primera difeencia de las diferencias siempre es la posicion ocupada
        int pos = posbloqocupado+(posbloqocupado+1);//ejemplo bloque 4 la primera posicion sera = 4+5 = 9, porque si se ocupa el 4 se ocupan los bloques (9,10), (19,20,21,22), etc
        int cont=1;//contador que se ira duplicando
        int contbloq = 2;//este contador comenzara con el 2 y se ira aumentando ya que si se ocupa un bloque se ocupan dos por debajo y abajo de esos dos se ocupan 4 y asi
        int longitud = divisiones(tama);//se cuentan las veces que se puede dividir el bloque en 2 para saber cuantas veces repetir el ciclo for
        for (int i = 0; i < longitud-1; i++) {
            for (int j = 0; j < contbloq; j++) {//comienza siendo dos veces, luego 4 y asi
                ocupados[j+pos]= id;//a los bloques ocupados se les asigna la id
            }
            pos+=(posbloqocupado+1)*(2*cont);// asi si por ejemplo la posicion era 9, entonces pasara a ser 19 y luego a 39 etc
            cont*=2;//se duplica
            contbloq*=2;//se ducplica para que a la siguiente se ocupen el doble haci hasta llegar al final del arreglo
        }
    }
    
    public boolean estansubocupados(int posicionaocupar, int tam){//para saber si unos subbloques al que se quiere ocupar estan siendo ocupados
        //se haria el mismo proceso que con subocupar solo que en lugar de ocupar se checara si ya tienen algo diferente a 0 ya que las id empiezan en 1
        int pos = posicionaocupar+(posicionaocupar+1);//ejemplo bloque 4 la primera posicion sera = 4+5 = 9, porque si se ocupa el 4 se ocupan los bloques (9,10), (19,20,21,22), etc
        int cont=1;//contador que se ira duplicando
        int contbloq = 2;//este contador comenzara con el 2 y se ira aumentando ya que si se ocupa un bloque se ocupan dos por debajo y abajo de esos dos se ocupan 4 y asi
        int longitud = divisiones(tam);//se cuentan las veces que se puede dividir el bloque en 2 para saber cuantas veces repetir el ciclo for
        for (int i = 0; i < longitud-1; i++) {
            for (int j = 0; j < contbloq; j++) {//comienza siendo dos veces, luego 4 y asi
                if(ocupados[j+pos]!=0){
                    return true;//se retorna que si esta siendo ocupado un subbloque por lo que se debera a comodar en otra parte
                }
            }
            pos+=(posicionaocupar+1)*(2*cont);// asi si por ejemplo la posicion era 9, entonces pasara a ser 19 y luego a 39 etc
            cont*=2;//se duplica
            contbloq*=2;//se ducplica para que a la siguiente se ocupen el doble haci hasta llegar al final del arreglo
        }
        return false;//si no hubo ids encontradas entonces se retorna falso para dar a entender que no hay nada ocupado
    }
    
    public void ocupardesdedecola(int cola, Procesobuddy obj, Graphics papel){//esta funcion agrega los procesos,  el parametro cola sirve para saber de que cola proviene, si es 0 viene de la corta
        boolean control=false;
        for (int j = 0; j < ocupados.length; j++){
            if(tam[j]==obj.bloq && ocupados[j]==0){//se checa que un bloque de ese tamaño este desocupado
                if(estansubocupados(j,obj.bloq)==false){//se checa si algun subbloque a ese este ocupado ya que si es asi entonces ese no se puede usar y tendria que usar el siguiente
                    //si cumplio con todo se añade de una vez
                    ocupados[j]=obj.id;//el bloque se ocupa y se le asigna la id del proceso
                    subocupar(j, obj.id, obj.bloq);//tambien se ocupan los bloques de menor valor
                    obj.posbloq = j;//se añade la posicion del bloque a ocupar, lo cual es el ultimo atributo
                    //escritura en el jtextarea
                    taN1.append(" "+letra(obj.id)+" ("+obj.tamaño+"kb) > "+obj.bloq+"kb - sobrante: "+(obj.bloq-obj.tamaño)+"\n");//se escribe en el textarea
                    Procesos.add(obj);//si se cumple todo entonces se añade el proceso a la memoria
                    totalprocesos.add(obj);//este arraylist es para el reporte
                    frag+=obj.fragmentacion;
                    //proceso de dibujo
                    int ancho = (obj.bloq*1280)/memoriamanual;//regla de tres contando como 100% el ancho original de la memoria
                    int anchoproc = ancho-(int)obj.fragmentacion;
                    papel.setColor(new Color(R[obj.posbloq],G[obj.posbloq],B[obj.posbloq]));//aqui como indice de cada uno de los arrays de colores uso la posicion del bloque ya que coinicden los indices del array ocupados con los de R, G  y B
                    papel.fillRect(x[obj.posbloq], 60, anchoproc, 150);
                    //contorno del bloque
                    papel.setColor(Color.black);
                    papel.drawRect(x[obj.posbloq]+1, 61, ancho-2, 148);
                    papel.setColor(Color.white);
                    //nombre del proceso, tamaño del bloque y que porcion del total es ese bloque
                    Font font = new Font("Arial", Font.BOLD, 13);
                    papel.setFont(font);
                    //use la funcion de valueof para convertir el char en Sring
                    papel.drawString(String.valueOf(letra(obj.id)),x[obj.posbloq]+(anchoproc/2), 110);//la posicion en x es la posicion inicial en x del bloque mas un poco mas dado por el ancho del mismo bloque
                    font = new Font("Arial", Font.ITALIC, 11);
                    papel.setFont(font);
                    papel.drawString(Integer.toString(obj.bloq),x[obj.posbloq]+(anchoproc/2)-5, 170);//la posicion en x es la posicion inicial en x del bloque mas un poco mas dado por el ancho del mismo bloque
                    papel.drawString("kb",x[obj.posbloq]+(anchoproc/2)-5, 190);//la posicion en x es la posicion inicial en x del bloque mas un poco mas dado por el ancho del mismo bloque
                    papel.drawString("T/"+totalentre(obj.bloq),x[obj.posbloq]+(anchoproc/2)-9, 150);//la posicion en x es la posicion inicial en x del bloque mas un poco mas dado por el ancho del mismo bloque
                    //eliminaciones de colas
                    if(cola==0){//se checa de cque cola es ya que se eliminara el primero de la cola
                        Esperacorta.remove(0);//se quita el primero
                        taN2.append("Se quito de cola corta: "+letra(obj.id)+" ("+obj.tamaño+"kb)\n");//se escribe en el textarea
                    }else{
                        if(cola==1){//si es la cola mediana
                            Esperamediana.remove(0);//se quita el primero
                            taN2.append("Se quito de cola mediana: "+letra(obj.id)+" ("+obj.tamaño+"kb)\n");//se escribe en el textarea
                        }else{//si es la cola larga
                            Esperalarga.remove(0);//se quita el primero
                            taN2.append("Se quito de cola larga: "+letra(obj.id)+" ("+obj.tamaño+"kb)\n");//se escribe en el textarea
                        }
                    }
                    control=true;//si cumplio con todo
                    break;//para que ya no se repita el for
                }
            }
        }
        if(control==false){
            System.out.println("proceso seguira en cola");
        }
    }
    
    public void quitar(int quitproc, Graphics papel){//eesta funcion quita los procesos
        for (int i = 0; i < Procesos.size(); i++) {//se busca el proceso que tenga exacatmente esa id
            if(Procesos.get(i).id == quitproc){//si el proceso i tiene la id que queremos quitar
                desocupar(0,i, papel);//se le envia la posicion que ocupa en el arraylist a desocupar
            }
        }
    }
    
    public void desocupar(int todo, int pos, Graphics papel){//se pone como desocupado los bloques que ya no se usaran, el parametro todo sirve para desocupar todo sin importar el proceso el borrado total se hace si vale 1
        if(todo==1){//borrar todo
            for (int i = 0; i < ocupados.length; i++) {
                ocupados[i]=0;//se desocupa
            }
        }else{//funcion normal
            //se guardan los atributos del proceso a eliminar para liberar bloques, etc.
            int tam = Procesos.get(pos).tamaño;
            int tambloq = Procesos.get(pos).bloq;
            int posbloq = Procesos.get(pos).posbloq;
            int id = Procesos.get(pos).id;
            //la desocupacion es mucho mas facil gracias a las id
            for (int i = 0; i < ocupados.length; i++) {
                if(ocupados[i]==id){//si coincide con la id del proceso
                    ocupados[i]=0;//se desocupa
                }
            }
            //escritura en el jtextarea
            taN2.append(" "+letra(Procesos.get(pos).id)+" ("+tam+"kb) <<< "+tambloq+"kb\n");//se escribe en el textarea
            frag-=Procesos.get(pos).fragmentacion;//se resta la fragmentacion del proceso que ya no esta en memoria principal
            //proceso de borrado
            int ancho = (tambloq*1280)/memoriamanual;//regla de tres contando como 100% el ancho original de la memoria
            papel.setColor(Color.white);//es blanco porque es para borrar
            papel.fillRect(x[Procesos.get(pos).posbloq], 60, ancho, 150);
            papel.drawRect(40, 60, 1280, 150);//se dibujara la memoria completa
            Procesos.remove(pos);//se quita el proceso de la memoria

            //despues de eliminar se agrega uno de los procesos que estan en cola
            if(Esperacorta.size()>0){//si hay procesos en la cola crta tienen prioridad asi que primero pasan ellos
                ocupardesdedecola(0,Esperacorta.get(0),papel);//se encia con 0
            }else{
                if(Esperamediana.size()>0){//luego en la mediana
                    ocupardesdedecola(1,Esperamediana.get(0),papel);//se encia con 0
                }else{
                    if(Esperalarga.size()>0){//aunque no haya en la corta ni en la mediana se debe checar el tamaño de la larga para saber si tampoco esta vacia
                        ocupardesdedecola(2,Esperalarga.get(0),papel);//se envia con 1
                    }
                }
            }
        }
    }
    
    public int totalentre(int tam){//se manda un tamaño y se checa cuantas veces se debe dividir la memoria total para llegar a ese tamaño
        int division = memoriamanual;
        boolean bandera = false;
        int cont = 0;
        int contdiv=0;
        while(bandera==false){//se checa si la bandera esta en falso
            if(division==tam){//se checa si division s igual aal tamaño mandado
                bandera=true;//se cumle la condicion y se sale
            }
            division/=2;//se divide entre 2
            contdiv=(int)Math.pow(2, cont);
            cont++;//para saber cuantas veces el total de memoria se puede dividir entre dos
        }
        return contdiv;
    }
    public void reiniciar(){//para reiniciar todo
        Graphics papel = panel.getGraphics();//devuelve un objeto de tipo grafics que se guarda en el objeto papel
        Graphics papel2 = panel2.getGraphics();//devuelve un objeto de tipo grafics que se guarda en el objeto papel
        //se limpian los arraylist
        Procesos.clear();
        totalprocesos.clear();
        Esperacorta.clear();
        Esperamediana.clear();
        Esperalarga.clear();
        desocupar(1,0,papel);//se manda a llamar desocupar con todo como 1 para que se limpie todo, la posicion del proceso no importa
        //se limpian los text area
        taN1.setText("");
        taN2.setText("");
        //se limpia el combobox
        aquitar.removeAllItems();
        //reinicio de variables
        frag=0;//se reincia a 0
        identificacion=1;//de nuevo vale 1
        //se vuelve a hacer el primer proceso de dibujo
        papel.setColor(Color.white);
        papel.drawRect(30, 50, 1300, 170);//se dibujara la memoria completa
        papel.setColor(Color.white);
        papel.fillRect(40, 60, 1280, 150);//se dibujara la memoria completa
        //titulos colas
        papel2.setColor(Color.white);
        Font font4 = new Font("Arial", Font.BOLD, 12);
        papel2.setFont(font4);
        papel2.drawString("Cola corto plazo",330, 40);//tamaño de memoria total
        papel2.drawString("Cola mediano plazo",320, 130);//tamaño de memoria total
        papel2.drawString("Cola largo plazo",330, 210);//tamaño de memoria total
        papel.drawRect(40, 60, 1280, 150);//se dibujara la memoria completa
        //tamaño
        Font font = new Font("Arial", Font.BOLD, 15);
        papel.setFont(font);
        papel.drawString(Integer.toString(memoriamanual)+"kb",655, 30);//tamaño de memoria total
        Font font2 = new Font("Arial", Font.ITALIC, 14);
        papel.setFont(font2);
        papel.setColor(Color.black);//para modificar la cantidad
        papel.fillRect(40, 240, 1280, 20);
        papel.setColor(Color.white);//para el texto
        papel.drawString("PROCESOS EN MEM: "+Procesos.size(),40, 250);//tamaño de memoria total
        papel.drawString("PROCESOS EN ESPERA: "+(Esperacorta.size()+Esperamediana.size()+Esperalarga.size()),400, 250);//numero de procesos que se encuentran en las colas de espera
        papel.drawString("FRAGMENTACION: "+formato.format(frag)+" %",1000, 250);//tamaño de memoria total
        Font font3 = new Font("Arial", Font.BOLD, 12);
        papel.setFont(font3);
        papel.drawString("Entrando",140, 290);//tamaño de memoria total
        papel.drawString("Saliendo",395, 290);//tamaño de memoria total
        papel.drawString("Colas de Espera",880, 290);//tamaño de memoria total
        dibujarcolas(papel2);
    }
    public char letra(int id){//recibe la id del proceso y regresa la letra
        int letra;
        if(id<=
                26){//hasta la Z mayuscula
            letra = id+64;//se le suma 64 ya que los caracteres del abecedario empiezan en el numero 65 en el ascii
        }else{
            letra = id+70;//se le suma 64 ya que los caracteres del abecedario empiezan en el numero 65 en el ascii
        }
        
        char caracter = (char)letra;//lo convierto en caracter haciendo uso del casting
        return caracter;
    }
    
    public void reporte(){//para generar el reporte
        Excel obj;//objeto de la clase excel
        try{
            obj = new Excel();
            obj.exportarExcel(totalprocesos,Esperacorta,Esperamediana,Esperalarga);//se envian los arraylist para hacer las tablas en excel
        }catch(IOException ex) {
            System.out.println("Error: " + ex);//como puede arrojar una excepcion el metodo exportarexcel se pone el try - catch
        }
    }
    
    public int memocupada(){//para saber el total de tamaño que se esta ocupando y saber si otro proceso se puede meter
        int sum=0;
        for (int i = 0; i < Procesos.size(); i++) {
            sum+=Procesos.get(i).bloq;
        }
        return sum;
    }
    public int solicitarmemoria(){
        int mem;//para checar que la cantidad sea adecuada para la memoria
        boolean bandera=false;
        String entrada;//para recibir lo que se escribio en el joptionpane
        while(bandera==false){//para que se solicite la memoria de nuevo en caso de que no se pueda
            entrada = JOptionPane.showInputDialog("Cantidad de memoria\nCantidad entre 10 y 2000");//recibe lo que escribe el usuario
           
            if(entrada == null){//si presiono cancelar entonces se regresara al menu principal
                JOptionPane.showMessageDialog(null, "Cancelo la accion, regresara al menu principal.");
                return 5000;//se retorna un numero que es mucho mayor al rango solo para que no entre en conflicto con el deslizante
            }
            try{
                mem = Integer.parseInt(entrada);//con parseint se pasa de string a entero

                if(mem >= 10 && mem <= 2000){//puse este rango para la memoria porque no debia ser muy pequeño ni muy grande
                    bandera=true;//solo se hace veerdadera en esta parte
                    return mem;//si esta en el rango se le asigna ese valor
                }else{
                    JOptionPane.showMessageDialog(null, "La cantidad debe estar entre 10 y 2000. Inténtalo de nuevo.");
                }
            }catch(Exception e){//si se lanza la excepcion
                JOptionPane.showMessageDialog(null, "Debe ser una cantidad adecuada para la memoria.");
            }
        }
        return 5000;//se retorna un numero que es mucho mayor al rango solo para que no entre en conflicto con el deslizante
    }
    
    public void rellenarlista(){//para rellenar el combobox
        for (int i = 0; i < Procesos.size(); i++) {
            aquitar.addItem(""+letra(Procesos.get(i).id));
        }
    }
    @Override
    public void stateChanged(ChangeEvent event){//para elo deslizante
        tf.setText(deslizante.getValue()+" kb");//cada vez que se mueva el deslizante se acrualizara el jtextfield
    }
    
    public void actionPerformed(ActionEvent event){//para los botones, etc
        //dibujo memoria principal
        Graphics papel = panel.getGraphics();//devuelve un objeto de tipo grafics que se guarda en el objeto papel
        Graphics papel2 = panel2.getGraphics();//devuelve un objeto de tipo grafics que se guarda en el objeto papel
        rellenarlista();//para llenar el combobox
        if(insertar == event.getSource()){//si se escoge insertar
            if(identificacion<=52){//como maximo hasta el proceso z minuscula
                int proceso = deslizante.getValue();
                ocupar(proceso, papel);//se añade el proceso, si es que se puede
                aquitar.removeAllItems();//se limpia
            }else{//si ya no hay mas procesos
                Object[] opciones = { "Reiniciar", "Reporte", "Menu Principal", "Salir"};//opciones del menu
                //se guarda laopcion en otro objeto
                int seleccionado=JOptionPane.showOptionDialog(null, "Escoge una opcion", "Pausa",JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,null, opciones, opciones[0]);
                if(seleccionado==0){
                    reiniciar();
                }
                if(seleccionado==1){
                    reporte();
                }
                if(seleccionado==2){
                    //se hace el proceso de regresar al menu principal
                    marco.dispose();//se quita la ventana para que al ir de nuevo a el menu principal no se cree una aparte
                    Buddy obj = new Buddy();//se crea un objeto de la clase principal para volver al inicio
                    obj.sistemabuddy();//se usa el metodo sistemabuddy para empezar de nuevo en el menu
                }
                if(seleccionado==3){
                    try{//para parar el tiempo unos cuantos milisegundos
                        Thread.sleep(600);
                    }catch(InterruptedException e){
                        System.out.println("Error"+e);
                    }
                    exit(0);//terminar el programa
                }
            }
        }
        if(quitar == event.getSource()){//si se escoge quitar
            if(aquitar.getItemCount()!=0){//getitemcount retorna la cantidad de items en la lista, si esta esta vacia pues no se hara nada, no afecta al programa si no se checa pero sale error de que no se elimina nada porque la entrada dqel combovox era nula
                String quitproc=aquitar.getSelectedItem().toString();//se guarda el proceso a borrar como String
                for (int i = 0; i < Procesos.size(); i++) {//asi que solo se entra si no esta vacia
                    if(quitproc.equals(String.valueOf(letra(Procesos.get(i).id)))){//se convierte el id en char para poder compararlo con el String sacado del combobox
                        quitar(Procesos.get(i).id, papel);//se manda a quitar
                        aquitar.removeAllItems();//se limpia
                        break;//para que ya no se repita el for
                    }
                }
            }
        }
        Font font2 = new Font("Arial", Font.ITALIC, 14);
        papel.setFont(font2);
        papel.setColor(Color.black);//para modificar la cantidad
        papel.fillRect(40, 240, 1280, 20);
        papel.setColor(Color.white);//para el texto
        papel.drawString("PROCESOS EN MEM: "+Procesos.size(),40, 250);//tamaño de memoria total
        papel.drawString("PROCESOS EN ESPERA: "+(Esperacorta.size()+Esperamediana.size()+Esperalarga.size()),400, 250);//numero de procesos que se encuentran en las colas de espera
        papel.drawString("FRAGMENTACION: "+formato.format(frag)+" %",1000, 250);//tamaño de memoria total
        dibujarcolas(papel2);
        rellenarlista();//para llenar el combobox
    }
    //clase para que el jpanel inicie ya con el fondo, no tenga que esperar un click en este caso el fondo es el menu principal
    class Fondo extends javax.swing.JPanel{//funcion creada para que se cambie el fondo del panel
        @Override//viene de JFrame por eso se sobreescribio
        public void paint(java.awt.Graphics g){//funcion que recibe graficos y sirve para cambiar fondos
            //dibujo memoria principal
            Graphics papel = panel.getGraphics();//devuelve un objeto de tipo grafics que se guarda en el objeto papel
            Graphics papel2 = panel2.getGraphics();//devuelve un objeto de tipo grafics que se guarda en el objeto papel
            Graphics papel3 = panel3.getGraphics();//devuelve un objeto de tipo grafics que se guarda en el objeto papel
            papel.setColor(Color.white);
            papel.drawRect(30, 50, 1300, 170);//se dibujara la memoria completa
            rellenarlista();//para llenar el combobox
            papel.setColor(Color.white);
            papel.fillRect(40, 60, 1280, 150);//se dibujara la memoria completa
            //titulos colas
            papel2.setColor(Color.white);
            Font font4 = new Font("Arial", Font.BOLD, 12);
            papel2.setFont(font4);
            papel2.drawString("Cola corto plazo",330, 40);//tamaño de memoria total
            papel2.drawString("Cola mediano plazo",320, 130);//tamaño de memoria total
            papel2.drawString("Cola largo plazo",330, 210);//tamaño de memoria total
            papel.drawRect(40, 60, 1280, 150);//se dibujara la memoria completa
            //tamaño
            Font font = new Font("Arial", Font.BOLD, 15);
            papel.setFont(font);
            papel.drawString(Integer.toString(memoriamanual)+"kb",655, 30);//tamaño de memoria total
            Font font2 = new Font("Arial", Font.ITALIC, 14);
            papel.setFont(font2);
            papel.setColor(Color.black);//para modificar la cantidad
            papel.fillRect(40, 240, 1280, 20);
            papel.setColor(Color.white);//para el texto
            papel.drawString("PROCESOS EN MEM: "+Procesos.size(),40, 250);//tamaño de memoria total
            papel.drawString("PROCESOS EN ESPERA: "+(Esperacorta.size()+Esperamediana.size()+Esperalarga.size()),400, 250);//numero de procesos que se encuentran en las colas de espera
            papel.drawString("FRAGMENTACION: "+formato.format(frag)+" %",1000, 250);//tamaño de memoria total
            papel3.setColor(Color.white);//para modificar la cantidad
            papel3.setFont(font2);
            papel3.drawString("Agregar",480, 30);//tamaño de memoria total
            papel3.drawString("Quitar",890, 30);//tamaño de memoria total
            Font font3 = new Font("Arial", Font.BOLD, 12);
            papel.setFont(font3);
            papel.drawString("Entrando",140, 290);//tamaño de memoria total
            papel.drawString("Saliendo",395, 290);//tamaño de memoria total
            papel.drawString("Colas de Espera",880, 290);//tamaño de memoria total
            dibujarcolas(papel2);
            super.paint(g);//se usa el metodo de la clase padre con super
        }
    }
}
