/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package buddy;
//importaciones
import Ajustes.AjustesV;
import Ajustes.Bloques;
import java.awt.*; //Abstract Window Toolkit - una de las primeras herramientas, ya casi no se usa
//Depende de la plataforma (SO) (en cuanto a controles)
import javax.swing.*;//javax significa extension - Independente de la plataforma
import java.awt.event.*;//accion con el mouse, este se pone porque java.swing tambien tiene un event
import static java.lang.System.exit;//para el boton salir
//para los mensajes
import javax.swing.JOptionPane;
/**
 *
 * @author victo
 */
public class Buddy extends JFrame implements ActionListener, KeyListener{//se implementan algunas interfaces que nos permiten interactuar por medio de botones, etc
    JPanel panel; // J - indica que es de Swing
    JButton inicio, salir;//botones
    static int ans=0;//respuesta para saber a que metodo dirigirse
    //para que los joptionpane solo se muestren una vez
    static boolean control1=false;
    static boolean control2=false;
    static boolean control3=false;
    static boolean control4=false;
    static boolean control5=false;
    static Buddy marco;//para crear la ventana del tipo de la clase
    
    public Buddy(){//constructor
        ans=0;//para que al regresar a el inicio pero que no se meta directamente a el sistema buddy ya que cuando regresa regresa con ans = 1
    }
    
    public static void main(String[] args) {
        sistemabuddy();//se llama a juego el cual es el que crea todo
    }
    
    public static void sistemabuddy(){//esto por lo regular va en el main pero si lo hago en un metodo aparte puedo llamarlo cuando quiera
        marco = new Buddy();//se crea el objeto
        marco.setExtendedState(JFrame.MAXIMIZED_BOTH);
        marco.setTitle("Sistema buddy");// metodo de JFrame
        marco.setLocationRelativeTo(null);//para centrar la ventana
        marco.setBackground(Color.black);
        marco.setVisible(true);//mostrar la ventana
        marco.menus();//se añaden las cosas a la ventana (panel, botones, etc)
    }
    
    //metodos para los menus
    
    private void menus(){
        setDefaultCloseOperation(EXIT_ON_CLOSE); //EXIT_ON_CLOSE Es una enumeracion, es para que deje de correr el programa (termina la ejecucion al cerrar la ventana)
        Container ventana = getContentPane();
        ventana.setLayout(new FlowLayout());//ADMINISTRADOR DE CONTENIDO, flowlayout los acomoda como van llegando donde caben
        
        //Colocar los objtos en la ventana.
        //PANEL
        panel = new Fondo();//ahora el panel se crea de forma diferente usando una clase creada por mi que esta en la parte de hasta abajo de esta clase
        panel.setPreferredSize(new Dimension(800,700));
        ventana.add(panel);
        addKeyListener(this);//toda la ventana se suscribe al keylistener
        inicio = new JButton("inicio");//boton para regresar al menu prinicipal
        inicio.addActionListener(this);//suscribir el boton al listener
        ventana.add(inicio);//se agrega el boton
        inicio.setFocusable(false);//para que sirvan los botones junto al keylistsner
        salir = new JButton("salir");//BOTON para terminar el programa
        salir.addActionListener(this);//suscribir el boton al listener
        ventana.add(salir);//se agrega el boton
        salir.setFocusable(false);//para que sirvan los botones junto al keylistsner
        while(control1==false){
            JOptionPane.showInternalMessageDialog(null, "Para moverte por el menu se usan las teclas de flecha arriba y flecha abajo.\nPara seleccionar una opcion se usa el enter.","Menu principal", JOptionPane.INFORMATION_MESSAGE);
            control1= true;//para que no vuelva a entrar y no se este repitiendo el mensaje a cada rato
        }
    }
    //variables para el menu
    int x=100;
    int y=180;
    //variable para el menu de buddy
    int y2=180;
    //metodos para el funcionamiento de las teclas
    public void keyPressed(KeyEvent event){//aqui estara la mayoria del programa
        Graphics papel = panel.getGraphics();//devuelve un objeto de tipo grafics que se guarda en el objeto papel
        int key = event.getKeyCode();
        if(ans==0){//si es el menu principal
            ImageIcon img0 = new ImageIcon(getClass().getResource("/imagenes/menu.png"));//imagen del menu principal
            papel.drawImage(img0.getImage(), 50, 0,700,700, this);
            papel.setColor(Color.MAGENTA);///cambio de color para el circulo que se mueve con las teclas de flecha
            if(key==38){
                if(y>180)y-=250;//si la tecla es la flecha arriba se disminuye y solo si no es la primera opcion
            }
            if(key==40){
                if(y<430)y+=250;//si la tecla es la flecha abajo se aumenta y solo si no es la ultima opcion
            }
            if(key==10){//si se presiona enter
                if(y==180)ans=1;//menu buddy
                if(y==430)ans=2;//menu ajustes
                //se les da el valor inicial para que cuando se vuelva al menu esta este de manera correcta
                y=180;
                y2=180;
            }
            papel.fillOval(x, y, 50, 50);//se imprime el circulo
        }
        if(ans==1){//si se selecciono sistema buddy
            while(control2==false){//para saber si es la primera vez que se muestra la info
                JOptionPane.showInternalMessageDialog(null, "Para moverte por el menu se usan las teclas de flecha arriba y flecha abajo.\nPara seleccionar una opcion se usa el espacio.","Menu Buddy", JOptionPane.INFORMATION_MESSAGE);
                control2= true;//para que no vuelva a entrar
            }
            ImageIcon img2 = new ImageIcon(getClass().getResource("/imagenes/menubuddy.png"));
            papel.drawImage(img2.getImage(), 50, 0,700,700, this);
            papel.setColor(Color.MAGENTA);//cambiar color
            if(key==38){
                if(y2>180)y2-=250;//si la tecla es la flecha arriba se disminuye y solo si no es la primera opcion
            }
            if(key==40){
                if(y2<430)y2+=250;//si la tecla es la flecha abajo se aumenta y solo si no es la ultima opcion
            }
            if(key==32){//si se presiona la tecla espacio
                if(y2==180){//si es el modo automatico
                    while(control3==false){//para saber si es la primera vez que se muestra la info
                        JOptionPane.showInternalMessageDialog(null, "Se seleccionara un tamaño al azar para la memoria.\nEl proceso avanzara si presiona espacio.\nPresiona ESC para pausar.","Automatico", JOptionPane.INFORMATION_MESSAGE);
                        control3= true;//para que no vuelva a entrar
                    }
                    Automatico n1 = new Automatico();
                    marco.dispose();//se quita la ventana para que no haya dos
                    n1.buddy();
                }
                if(y2==430){//si es el modo manual
                    while(control4==false){//para saber si es la primera vez que se muestra la info
                        JOptionPane.showInternalMessageDialog(null, "Eligiras un espacio de memoria.\nSeleccionaras la cantidad de memoria a ocupar para cada proceso.\nPresiona ESC para pausar.","Manual", JOptionPane.INFORMATION_MESSAGE);
                        control4= true;//para que no vuelva a entrar
                    }
                    Manual n2 = new Manual();
                    marco.dispose();//se quita la ventana para que no haya dos
                    n2.buddymanual();
                }
            }
            papel.fillOval(x, y2, 50, 50);//se imprime el circulo
        }
        if(ans==2){//si es ajustes
            while(control5 == false){
                control5 = true;
            }
            new AjustesV().setVisible(true);
            marco.dispose();
            Bloques.BloquesAsignacion();
        }
    }
    //estos dos metodos los puse nomas porque al implementar keylistsner era obligatorio ponerlos
    public void keyTyped(KeyEvent event){}
    public void keyReleased(KeyEvent event){}
    
    //metodo para los botones
    public void actionPerformed(ActionEvent event){//event objeto de la clase Actionevent
        Graphics papel = panel.getGraphics();//devuelve un objeto de tipo grafics que se guarda en el objeto papel
        if(inicio == event.getSource()){//esto boton sirve para regresar al menu principal
            ans=0;//se le da el valor de 0
            marco.dispose();//se quita la ventana para que al ir de nuevo a el menu principal no se cree una aparte
            sistemabuddy();//simplemente se regresa a el principio
        }
        if(salir == event.getSource()){//este boton sirve para finalizar el programa (juego)
            //limpieza
            papel.setColor(Color.BLACK);//cambiar color
            papel.fillRect(0, 0, 800, 700);//imprimir rectangulo
            ImageIcon img4 = new ImageIcon(getClass().getResource("/imagenes/salir.png"));//imagen de despedida
            papel.drawImage(img4.getImage(), 50, 0,700,700, this);
            try{//para parar el tiempo unos cuantos milisegundos
                Thread.sleep(600);
            }catch(InterruptedException e){
                System.out.println("Error"+e);
            }
            exit(0);//terminar el programa
        }
    }
    //clase para que el jpanel inicie ya con el fondo, no tenga que esperar un click en este caso el fondo es el menu principal
    class Fondo extends javax.swing.JPanel{//funcion creada para que se cambie el fondo del panel
        private java.awt.Image menu;//se crea una variable para la imagen del fondo
        @Override//viene de JFrame por eso se sobreescribio
        public void paint(java.awt.Graphics g){//funcion que recibe graficos y sirve para cambiar fondos
            menu = new javax.swing.ImageIcon(getClass().getResource("/imagenes/menu.png")).getImage();
            g.drawImage(menu, 50, 0, 700,700, this);//se dibuja la imagen
            setOpaque(false);//para que se vea
            super.paint(g);//se usa el metodo de la clase padre con super
        }
    }
    
}
