/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Ajustes;

import static Ajustes.Bloques.tamanio1;
import buddy.Buddy;
import java.io.IOException;
import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author victo
 */
public class AjustesV extends javax.swing.JFrame {
    
    public static DefaultTableModel dtm = new DefaultTableModel();
    public static DefaultTableModel dtm2 = new DefaultTableModel();
    public static DefaultTableModel dtm3 = new DefaultTableModel();
    public static DefaultTableModel dtm4 = new DefaultTableModel();
    /**
     * Creates new form primerAjusteV
     */
    public AjustesV() {
        //En esta parte inicializamos la tabla 1 la cual contiene un reporte de los bloques que son ingresados
        initComponents();
        String[] titulo = new String[]{"Id", "Tamaño", "Bloque Primer", "Bloque Proximo", "Bloque Mejor", "Estado"};
        String[] titulo2 = new String[]{"Bloque", "Tamaño", "Libre", "Ocupado", "Particion"};
        dtm.setColumnIdentifiers(titulo);
        dtm2.setColumnIdentifiers(titulo2);
        dtm3.setColumnIdentifiers(titulo2);
        dtm4.setColumnIdentifiers(titulo2);
        jTable.setModel(dtm);
        
        jTable1.setModel(dtm2);
        jTable2.setModel(dtm3);
        jTable3.setModel(dtm4);
        
    }
    public static void agregar(int tamanio, int bloque1, int bloque2, int bloque3, int id, boolean activo){
        String activo2;
        
        if(activo){
            activo2="Activo";
        }else{
            activo2="Inactivo";
        }
        if(bloque1 == 100){
           dtm.addRow(new Object[]{
              Integer.toString(id), Integer.toString(tamanio), "x", "x", "x", "Espera"
           }); 
        }else{
            dtm.addRow(new Object[]{
                Integer.toString(id), Integer.toString(tamanio), Integer.toString(bloque1), Integer.toString(bloque2), Integer.toString(bloque3), activo2
            });
        }
        
    }
    public static void bloquesInicio(){
        for (int i = 0; i < 10; i++) {
            dtm2.addRow(new Object[]{
                Integer.toString(i), Integer.toString(Bloques.tamanio1[i]), Float.toString(Bloques.libre1[i]), Float.toString(Bloques.usado1[i]), Float.toString(Bloques.partition1[i])
            });
        }
        for (int i = 0; i < 10; i++) {
            dtm3.addRow(new Object[]{
                Integer.toString(i), Integer.toString(Bloques.tamanio2[i]), Float.toString(Bloques.libre2[i]), Float.toString(Bloques.usado2[i]), Float.toString(Bloques.partition2[i])
            });
        }
        for (int i = 0; i < 10; i++) {
            dtm4.addRow(new Object[]{
                Integer.toString(i), Integer.toString(Bloques.tamanio3[i]), Float.toString(Bloques.libre3[i]), Float.toString(Bloques.usado3[i]), Float.toString(Bloques.partition3[i])
            });
        }
        float total2=0,total3=0, total4=0;
        
        dtm2.addRow(new Object[]{
            "Total", "", "", "", total2
        });
        dtm3.addRow(new Object[]{
            "Total", "", "", "", total3
        });
        dtm4.addRow(new Object[]{
            "Total", "", "", "", total4
        });
    }
    public static void modificarBloques(){
        float total2=0, total3=0, total4=0;
        while(dtm2.getRowCount()>0){
            dtm2.removeRow(0);
        }
        while(dtm3.getRowCount()>0){
            dtm3.removeRow(0);
        }
        while(dtm4.getRowCount()>0){
            dtm4.removeRow(0);
        }
        
        for (int i = 0; i < 10; i++) {
            dtm2.addRow(new Object[]{
                Integer.toString(i), Integer.toString(Bloques.tamanio1[i]), Float.toString(Bloques.libre1[i]), Float.toString(Bloques.usado1[i]), Float.toString(Bloques.partition1[i])
            });
            total2+=Bloques.partition1[i];
        }
        for (int i = 0; i < 10; i++) {
            dtm3.addRow(new Object[]{
                Integer.toString(i), Integer.toString(Bloques.tamanio2[i]), Float.toString(Bloques.libre2[i]), Float.toString(Bloques.usado2[i]), Float.toString(Bloques.partition2[i])
            });
            total3+=Bloques.partition2[i];
        }
        for (int i = 0; i < 10; i++) {
            dtm4.addRow(new Object[]{
                Integer.toString(i), Integer.toString(Bloques.tamanio3[i]), Float.toString(Bloques.libre3[i]), Float.toString(Bloques.usado3[i]), Float.toString(Bloques.partition3[i])
            });
            total4+=Bloques.partition3[i];
        }
        
        dtm2.addRow(new Object[]{
            "Total", "", "", "", total2
        });
        dtm3.addRow(new Object[]{
            "Total", "", "", "", total3
        });
        dtm4.addRow(new Object[]{
            "Total", "", "", "", total4
        });
    }
    
    
    public static void borrarTabla(int id, int tamanio, int bloque, boolean activo){
        int fila = id-1;
        dtm.setValueAt(id, fila, 0);
        dtm.setValueAt(tamanio, fila, 1);
        dtm.setValueAt(bloque, fila, 2);
        dtm.setValueAt(activo, fila, 5);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel2 = new javax.swing.JPanel();
        jProgressBar0 = new javax.swing.JProgressBar();
        jProgressBar1 = new javax.swing.JProgressBar();
        jProgressBar2 = new javax.swing.JProgressBar();
        jProgressBar3 = new javax.swing.JProgressBar();
        jProgressBar4 = new javax.swing.JProgressBar();
        jProgressBar5 = new javax.swing.JProgressBar();
        jProgressBar6 = new javax.swing.JProgressBar();
        jProgressBar7 = new javax.swing.JProgressBar();
        jProgressBar8 = new javax.swing.JProgressBar();
        jProgressBar9 = new javax.swing.JProgressBar();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jProgressBar10 = new javax.swing.JProgressBar();
        jProgressBar11 = new javax.swing.JProgressBar();
        jProgressBar12 = new javax.swing.JProgressBar();
        jProgressBar13 = new javax.swing.JProgressBar();
        jProgressBar14 = new javax.swing.JProgressBar();
        jProgressBar15 = new javax.swing.JProgressBar();
        jProgressBar16 = new javax.swing.JProgressBar();
        jProgressBar17 = new javax.swing.JProgressBar();
        jProgressBar18 = new javax.swing.JProgressBar();
        jProgressBar19 = new javax.swing.JProgressBar();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jProgressBar20 = new javax.swing.JProgressBar();
        jProgressBar21 = new javax.swing.JProgressBar();
        jProgressBar22 = new javax.swing.JProgressBar();
        jProgressBar23 = new javax.swing.JProgressBar();
        jProgressBar24 = new javax.swing.JProgressBar();
        jProgressBar25 = new javax.swing.JProgressBar();
        jProgressBar26 = new javax.swing.JProgressBar();
        jProgressBar27 = new javax.swing.JProgressBar();
        jProgressBar28 = new javax.swing.JProgressBar();
        jProgressBar29 = new javax.swing.JProgressBar();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable = new javax.swing.JTable();
        jLabel36 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel37 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        jLabel38 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton6 = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jLabel39 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Ajustes");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setMinimumSize(new java.awt.Dimension(100, 250));
        setPreferredSize(new java.awt.Dimension(1250, 926));
        setSize(getPreferredSize());
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jProgressBar0.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar0.setName(""); // NOI18N
        jProgressBar0.setStringPainted(true);
        jPanel2.add(jProgressBar0, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 30, 100));

        jProgressBar1.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar1.setStringPainted(true);
        jPanel2.add(jProgressBar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 30, 100));

        jProgressBar2.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar2.setStringPainted(true);
        jPanel2.add(jProgressBar2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 60, 30, 100));

        jProgressBar3.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar3.setStringPainted(true);
        jPanel2.add(jProgressBar3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 60, 40, 100));

        jProgressBar4.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar4.setStringPainted(true);
        jPanel2.add(jProgressBar4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 60, 50, 100));

        jProgressBar5.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar5.setStringPainted(true);
        jPanel2.add(jProgressBar5, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 60, 60, 100));

        jProgressBar6.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar6.setStringPainted(true);
        jPanel2.add(jProgressBar6, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 60, 80, 100));

        jProgressBar7.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar7.setStringPainted(true);
        jPanel2.add(jProgressBar7, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 60, 90, 100));

        jProgressBar8.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar8.setStringPainted(true);
        jPanel2.add(jProgressBar8, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 60, 100, 100));

        jProgressBar9.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar9.setFont(new java.awt.Font("Century Gothic", 1, 10)); // NOI18N
        jProgressBar9.setForeground(new java.awt.Color(51, 51, 51));
        jProgressBar9.setToolTipText("");
        jProgressBar9.setBorder(null);
        jProgressBar9.setStringPainted(true);
        jPanel2.add(jProgressBar9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 60, 110, 100));

        jTextField1.setColumns(10);
        jTextField1.setToolTipText("");
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jPanel2.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 240, -1, 23));

        jButton1.setText("Insertar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 240, -1, -1));

        jButton3.setText("Borrar");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 300, -1, -1));

        jLabel11.setFont(new java.awt.Font("Century Gothic", 1, 18)); // NOI18N
        jLabel11.setText("Mejor Ajuste");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 350, -1, -1));

        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });
        jPanel2.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 300, 120, -1));

        jLabel12.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel12.setText("ID a borrar");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 280, -1, -1));

        jLabel1.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel1.setText("20");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, -1, -1));

        jLabel2.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel2.setText("20");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, -1, -1));

        jLabel3.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel3.setText("30");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, -1, -1));

        jLabel4.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel4.setText("40");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 40, -1, -1));

        jLabel5.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel5.setText("50");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 40, -1, -1));

        jLabel6.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel6.setText("60");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 40, -1, -1));

        jLabel7.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel7.setText("80");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 40, -1, -1));

        jLabel8.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel8.setText("90");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 40, -1, -1));

        jLabel9.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel9.setText("100");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 40, -1, -1));

        jLabel10.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel10.setText("110");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 40, -1, -1));

        jProgressBar10.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar10.setName(""); // NOI18N
        jProgressBar10.setStringPainted(true);
        jPanel2.add(jProgressBar10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 30, 100));

        jProgressBar11.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar11.setStringPainted(true);
        jPanel2.add(jProgressBar11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, 30, 100));

        jProgressBar12.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar12.setStringPainted(true);
        jPanel2.add(jProgressBar12, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 230, 30, 100));

        jProgressBar13.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar13.setStringPainted(true);
        jPanel2.add(jProgressBar13, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 230, 40, 100));

        jProgressBar14.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar14.setStringPainted(true);
        jPanel2.add(jProgressBar14, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 230, 50, 100));

        jProgressBar15.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar15.setStringPainted(true);
        jPanel2.add(jProgressBar15, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 230, 60, 100));

        jProgressBar16.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar16.setStringPainted(true);
        jPanel2.add(jProgressBar16, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 230, 80, 100));

        jProgressBar17.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar17.setStringPainted(true);
        jPanel2.add(jProgressBar17, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 230, 90, 100));

        jProgressBar18.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar18.setStringPainted(true);
        jPanel2.add(jProgressBar18, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 230, 100, 100));

        jProgressBar19.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar19.setToolTipText("");
        jProgressBar19.setStringPainted(true);
        jPanel2.add(jProgressBar19, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 230, 110, 100));

        jLabel13.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel13.setText("20");
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 210, -1, -1));

        jLabel14.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel14.setText("20");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, -1, -1));

        jLabel15.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel15.setText("30");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 210, -1, -1));

        jLabel16.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel16.setText("40");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 210, -1, -1));

        jLabel17.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel17.setText("50");
        jPanel2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 210, -1, -1));

        jLabel18.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel18.setText("60");
        jPanel2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 210, -1, -1));

        jLabel19.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel19.setText("80");
        jPanel2.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 210, -1, -1));

        jLabel20.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel20.setText("90");
        jPanel2.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 210, -1, -1));

        jLabel21.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel21.setText("100");
        jPanel2.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 210, -1, -1));

        jLabel22.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel22.setText("110");
        jPanel2.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 210, -1, -1));

        jProgressBar20.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar20.setName(""); // NOI18N
        jProgressBar20.setStringPainted(true);
        jPanel2.add(jProgressBar20, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 420, 30, 100));

        jProgressBar21.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar21.setStringPainted(true);
        jPanel2.add(jProgressBar21, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 420, 30, 100));

        jProgressBar22.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar22.setStringPainted(true);
        jPanel2.add(jProgressBar22, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 420, 30, 100));

        jProgressBar23.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar23.setStringPainted(true);
        jPanel2.add(jProgressBar23, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 420, 40, 100));

        jProgressBar24.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar24.setStringPainted(true);
        jPanel2.add(jProgressBar24, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 420, 50, 100));

        jProgressBar25.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar25.setStringPainted(true);
        jPanel2.add(jProgressBar25, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 420, 60, 100));

        jProgressBar26.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar26.setStringPainted(true);
        jPanel2.add(jProgressBar26, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 420, 80, 100));

        jProgressBar27.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar27.setStringPainted(true);
        jPanel2.add(jProgressBar27, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 420, 90, 100));

        jProgressBar28.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar28.setStringPainted(true);
        jPanel2.add(jProgressBar28, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 420, 100, 100));

        jProgressBar29.setBackground(new java.awt.Color(204, 204, 204));
        jProgressBar29.setToolTipText("");
        jProgressBar29.setStringPainted(true);
        jPanel2.add(jProgressBar29, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 420, 110, 100));

        jLabel23.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel23.setText("20");
        jPanel2.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 400, -1, -1));

        jLabel24.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel24.setText("20");
        jPanel2.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 400, -1, -1));

        jLabel25.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel25.setText("30");
        jPanel2.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 400, -1, -1));

        jLabel26.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel26.setText("40");
        jPanel2.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 400, -1, -1));

        jLabel27.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel27.setText("50");
        jPanel2.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 400, -1, -1));

        jLabel28.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel28.setText("60");
        jPanel2.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 400, -1, -1));

        jLabel29.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel29.setText("80");
        jPanel2.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 400, -1, -1));

        jLabel30.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel30.setText("90");
        jPanel2.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 400, -1, -1));

        jLabel31.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel31.setText("100");
        jPanel2.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 400, -1, -1));

        jLabel32.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel32.setText("110");
        jPanel2.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 400, -1, -1));

        jLabel33.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel33.setText("Tamaño de memoria");
        jPanel2.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 220, -1, -1));

        jLabel34.setFont(new java.awt.Font("Century Gothic", 1, 18)); // NOI18N
        jLabel34.setText("Primer Ajuste");
        jPanel2.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 10, -1, -1));

        jLabel35.setFont(new java.awt.Font("Century Gothic", 1, 18)); // NOI18N
        jLabel35.setText("Proximo Ajuste");
        jPanel2.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 170, -1, -1));

        jButton4.setText("Insertar Aleatorio");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 350, 140, 20));

        jTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Hola",  new Double(1263.0), "25/05/2022", "Hola"},
                {"texto",  new Double(123456.0), "25/05/2022", "Mundo"},
                {"normal",  new Double(1.0), "30/05/2022", "Monkeys "},
                {"sin formato",  new Double(4.56789789E8), "20/05/2022", "Technology"}
            },
            new String [] {
                "Palabras", "Numeros", "Fechas", "Texto"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Double.class, java.lang.Object.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 210, 375, 275));

        jLabel36.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel36.setText("Procesos");
        jPanel2.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 190, -1, -1));

        jButton2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton2.setText("Exportar a excel");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 490, 160, 30));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Hola",  new Double(1263.0), "25/05/2022", "Hola"},
                {"texto",  new Double(123456.0), "25/05/2022", "Mundo"},
                {"normal",  new Double(1.0), "30/05/2022", "Monkeys "},
                {"sin formato",  new Double(4.56789789E8), "20/05/2022", "Technology"}
            },
            new String [] {
                "Palabras", "Numeros", "Fechas", "Texto"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Double.class, java.lang.Object.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jTable1);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 590, 375, 275));

        jLabel37.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel37.setText("Primer Ajuste Particion");
        jPanel2.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 570, -1, -1));

        jButton5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton5.setText("Exportar a excel");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 870, 160, 30));

        jLabel38.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel38.setText("Mejor Ajuste Particion");
        jPanel2.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 570, -1, -1));

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Hola",  new Double(1263.0), "25/05/2022", "Hola"},
                {"texto",  new Double(123456.0), "25/05/2022", "Mundo"},
                {"normal",  new Double(1.0), "30/05/2022", "Monkeys "},
                {"sin formato",  new Double(4.56789789E8), "20/05/2022", "Technology"}
            },
            new String [] {
                "Palabras", "Numeros", "Fechas", "Texto"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Double.class, java.lang.Object.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane3.setViewportView(jTable2);

        jPanel2.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 590, 375, 275));

        jButton6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton6.setText("Exportar a excel");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 870, 160, 30));

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Hola",  new Double(1263.0), "25/05/2022", "Hola"},
                {"texto",  new Double(123456.0), "25/05/2022", "Mundo"},
                {"normal",  new Double(1.0), "30/05/2022", "Monkeys "},
                {"sin formato",  new Double(4.56789789E8), "20/05/2022", "Technology"}
            },
            new String [] {
                "Palabras", "Numeros", "Fechas", "Texto"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Double.class, java.lang.Object.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane4.setViewportView(jTable3);

        jPanel2.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 590, 375, 275));

        jLabel39.setFont(new java.awt.Font("Century Gothic", 3, 12)); // NOI18N
        jLabel39.setText("Proximo Ajuste Particion");
        jPanel2.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 570, -1, -1));

        jButton7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton7.setText("Exportar a excel");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 870, 160, 30));

        jButton8.setText("Menu Principal");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 380, -1, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1260, 920));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int valor;
        //Para ingresar un proceso realizamos lo siguiente:
        try{
            
            valor = Integer.valueOf(jTextField1.getText());//Leemos el valor que ingresa el usuario
            if(Bloques.Busqueda2(valor)!=10){//Mandamos un testeo para comprobar que exista un bloque el cual se pueda ingresar 
                Proceso P = new Proceso();//Creamos un proceso
                P.tamanio = valor;//Asignamos tamaño
                P.bloque = Bloques.Busqueda(valor);//Buscamos el bloque en el cual se asignara
                Bloques.ids++;//aumentamos el contador de los ids
                P.id = Bloques.ids;//y asignamos el id al proceso
                P.activo = true;//Le asignamos true
                P.insertarPri();//y mandamos llamar la función para insertarlo en su posición
                Bloques.partition1[P.bloque] = Bloques.libre1[P.bloque]/Bloques.total*100;//Ajustamos la partición del bloque donode se ingreso
                //Esto en base al tamaño total del bloque y lo multiplicamos por 100 para que quede en porcentaje
                
                
                //Realizamos lo mismo que en las lineas anteriores solo que esta vez lo asignamos para el segundo bloque de memoria
                //el cual es el bloque de proximo ajuste
                Proceso P2 = new Proceso();
                P2.tamanio = valor;
                P2.bloque = Bloques.BusquedaProximo(valor);
                P2.id = Bloques.ids;
                P2.activo = true;
                P2.insertarPro();
                Bloques.partition2[P2.bloque] = Bloques.libre1[P2.bloque]/Bloques.total*100;

                
                //Lo realizamos una ultima vez pero aqui ingresamos al bloque de memoria del mejor ajuste
                Proceso P3 = new Proceso();
                P3.tamanio = valor;
                P3.bloque = Bloques.BusquedaMejor(valor);
                P3.id = Bloques.ids;
                P3.activo = true;
                Bloques.partition3[P3.bloque] = Bloques.libre1[P3.bloque]/Bloques.total*100;
                P3.insertarM();
                
                
                //Agregamos el proceso en la tabla de usuarios
                
                //Lo agregamos a la tabla del reporte
                agregar(P.tamanio, P.bloque, P2.bloque, P3.bloque, P.id, P.activo);
                //mandamos llamar la función para modificar los valores de los bloques que se muestran en las tablas de reportes
                modificarBloques();
            }else{
                //En caso de que no encuentre un bloque en el cual se puede asignar crearemos de igual manera el proceso
                //pero esta vez le asignaremos un valor true en el valor cola, para saber que esta en espera para ser asignado
                
                Proceso P = new Proceso();
                P.tamanio = valor;
                
                Bloques.ids++;
                P.id = Bloques.ids;
                P.activo = true;
                Bloques.procesosPri.add(P);
                P.cola=true;

                Proceso P2 = new Proceso();
                P2.tamanio = valor;
                P2.id = Bloques.ids;
                P2.activo = true;
                Bloques.procesosProx.add(P2);
                P2.cola=true;

                Proceso P3 = new Proceso();
                P3.tamanio = valor;
                P3.id = Bloques.ids;
                P3.activo = true;
                Bloques.procesosM.add(P3);
                P3.cola=true;
                
                
                agregar(P.tamanio, 100, 100, 100, P.id, P.activo);
                modificarBloques();
            }
            
            
        }catch(NumberFormatException e ){
            JOptionPane.showMessageDialog(null, "Ingresa Valores Enteros", "Alerta", 
            JOptionPane.ERROR_MESSAGE);
        }
        
        
        
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        
        try{
            //En esta parte realizaremos el borrado de un proceso
            int index = Integer.parseInt(jTextField2.getText())-1;//Buscamos el index del proceso
            if(Bloques.procesosM.get(index).cola == true){
                System.out.println("El proceso se encuentra en la cola");
            }else{
                //mandamos llamar las funciones de borrar 1, 2 y 3 con el index
                Bloques.Borrar(Integer.parseInt(jTextField2.getText()));
                Bloques.Borrar2(Integer.parseInt(jTextField2.getText()));
                Bloques.Borrar3(Integer.parseInt(jTextField2.getText()));
                //Una vez borrado el proceso buscaremos alguno que este en la cola, en caso de estar
                //se buscara la forma de insertarlo en un bloque.
                for (Proceso p : Bloques.procesosPri) {
                    if(p.cola==true){
                        index = p.id-1;
                        int valor = Bloques.procesosPri.get(index).tamanio;
                        
                        
                        Proceso P = new Proceso();
                        P.tamanio = valor;
                        P.bloque = Bloques.Busqueda(valor);
                        Bloques.ids++;
                        P.id = Bloques.ids;
                        P.activo = true;
                        P.insertarPri();
                        Bloques.partition1[P.bloque] = Bloques.libre1[P.bloque]/Bloques.total*100;
                        


                        Proceso P2 = new Proceso();
                        P2.tamanio = valor;
                        P2.bloque = Bloques.BusquedaProximo(valor);
                        P2.id = Bloques.ids;
                        P2.activo = true;
                        P2.insertarPro();
                        Bloques.partition2[P2.bloque] = Bloques.libre1[P2.bloque]/Bloques.total*100;

                        Proceso P3 = new Proceso();
                        P3.tamanio = valor;
                        P3.bloque = Bloques.BusquedaMejor(valor);
                        P3.id = Bloques.ids;
                        P3.activo = true;
                        Bloques.partition3[P3.bloque] = Bloques.libre1[P3.bloque]/Bloques.total*100;
                        P3.insertarM();
                        
                        
                        
                        agregar(P.tamanio, P.bloque, P2.bloque, P3.bloque, P.id, P.activo);
                        modificarBloques();
                    }
                }
                
            }
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, "Ingresa Valores Enteros", "Alerta", 
            JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        int valor = 0;
        Random rnd = new Random();
        valor = rnd.nextInt(81)+20;
        //En esta parte realizamos lo mismo que al ingresar un proceso, con la diferencia que aqui el valor sera aleatorio
        
        if(Bloques.Busqueda2(valor)!=10){
            Proceso P = new Proceso();
            P.tamanio = valor;
            P.bloque = Bloques.Busqueda(valor);
            Bloques.ids++;
            P.id = Bloques.ids;
            P.activo = true;
            P.insertarPri();
            Bloques.partition1[P.bloque] = Bloques.libre1[P.bloque]/Bloques.total*100;

            Proceso P2 = new Proceso();
            P2.tamanio = valor;
            P2.bloque = Bloques.BusquedaProximo(valor);
            P2.id = Bloques.ids;
            P2.activo = true;
            P2.insertarPro();
            Bloques.partition2[P2.bloque] = Bloques.libre1[P2.bloque]/Bloques.total*100;

            Proceso P3 = new Proceso();
            P3.tamanio = valor;
            P3.bloque = Bloques.BusquedaMejor(valor);
            P3.id = Bloques.ids;
            P3.activo = true;
            Bloques.partition3[P3.bloque] = Bloques.libre1[P3.bloque]/Bloques.total*100;
            P3.insertarM();
            //int tamanio, int bloque1, int bloque2, int bloque3, int id, boolean activo
           
            agregar(P.tamanio, P.bloque, P2.bloque, P3.bloque, P.id, P.activo);
            
            modificarBloques();
        }else{
            Proceso P = new Proceso();
            P.tamanio = valor;

            Bloques.ids++;
            P.id = Bloques.ids;
            P.activo = true;
            Bloques.procesosPri.add(P);
            P.cola=true;

            Proceso P2 = new Proceso();
            P2.tamanio = valor;
            P2.id = Bloques.ids;
            P2.activo = true;
            Bloques.procesosProx.add(P2);
            P2.cola=true;

            Proceso P3 = new Proceso();
            P3.tamanio = valor;
            P3.id = Bloques.ids;
            P3.activo = true;
            Bloques.procesosM.add(P3);
            P3.cola=true;

            
            agregar(P.tamanio, 100, 100, 100, P.id, P.activo);
            modificarBloques();
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        ExportarExcel obj;

        try {
            obj = new ExportarExcel();
            obj.exportarExcel(jTable);
        } catch (IOException ex) {
            System.out.println("Error: " + ex);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        ExportarExcel obj;

        try {
            obj = new ExportarExcel();
            obj.exportarExcel(jTable1);
        } catch (IOException ex) {
            System.out.println("Error: " + ex);
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        ExportarExcel obj;

        try {
            obj = new ExportarExcel();
            obj.exportarExcel(jTable2);
        } catch (IOException ex) {
            System.out.println("Error: " + ex);
        }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        ExportarExcel obj;

        try {
            obj = new ExportarExcel();
            obj.exportarExcel(jTable3);
        } catch (IOException ex) {
            System.out.println("Error: " + ex);
        }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        this.dispose();
        Buddy obj = new Buddy();
        obj.sistemabuddy();
    }//GEN-LAST:event_jButton8ActionPerformed

    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    public static javax.swing.JLabel jLabel1;
    public static javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    public static javax.swing.JLabel jLabel13;
    public static javax.swing.JLabel jLabel14;
    public static javax.swing.JLabel jLabel15;
    public static javax.swing.JLabel jLabel16;
    public static javax.swing.JLabel jLabel17;
    public static javax.swing.JLabel jLabel18;
    public static javax.swing.JLabel jLabel19;
    public static javax.swing.JLabel jLabel2;
    public static javax.swing.JLabel jLabel20;
    public static javax.swing.JLabel jLabel21;
    public static javax.swing.JLabel jLabel22;
    public static javax.swing.JLabel jLabel23;
    public static javax.swing.JLabel jLabel24;
    public static javax.swing.JLabel jLabel25;
    public static javax.swing.JLabel jLabel26;
    public static javax.swing.JLabel jLabel27;
    public static javax.swing.JLabel jLabel28;
    public static javax.swing.JLabel jLabel29;
    public static javax.swing.JLabel jLabel3;
    public static javax.swing.JLabel jLabel30;
    public static javax.swing.JLabel jLabel31;
    public static javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    public static javax.swing.JLabel jLabel4;
    public static javax.swing.JLabel jLabel5;
    public static javax.swing.JLabel jLabel6;
    public static javax.swing.JLabel jLabel7;
    public static javax.swing.JLabel jLabel8;
    public static javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    public static javax.swing.JProgressBar jProgressBar0;
    public static javax.swing.JProgressBar jProgressBar1;
    public static javax.swing.JProgressBar jProgressBar10;
    public static javax.swing.JProgressBar jProgressBar11;
    public static javax.swing.JProgressBar jProgressBar12;
    public static javax.swing.JProgressBar jProgressBar13;
    public static javax.swing.JProgressBar jProgressBar14;
    public static javax.swing.JProgressBar jProgressBar15;
    public static javax.swing.JProgressBar jProgressBar16;
    public static javax.swing.JProgressBar jProgressBar17;
    public static javax.swing.JProgressBar jProgressBar18;
    public static javax.swing.JProgressBar jProgressBar19;
    public static javax.swing.JProgressBar jProgressBar2;
    public static javax.swing.JProgressBar jProgressBar20;
    public static javax.swing.JProgressBar jProgressBar21;
    public static javax.swing.JProgressBar jProgressBar22;
    public static javax.swing.JProgressBar jProgressBar23;
    public static javax.swing.JProgressBar jProgressBar24;
    public static javax.swing.JProgressBar jProgressBar25;
    public static javax.swing.JProgressBar jProgressBar26;
    public static javax.swing.JProgressBar jProgressBar27;
    public static javax.swing.JProgressBar jProgressBar28;
    public static javax.swing.JProgressBar jProgressBar29;
    public static javax.swing.JProgressBar jProgressBar3;
    public static javax.swing.JProgressBar jProgressBar4;
    public static javax.swing.JProgressBar jProgressBar5;
    public static javax.swing.JProgressBar jProgressBar6;
    public static javax.swing.JProgressBar jProgressBar7;
    public static javax.swing.JProgressBar jProgressBar8;
    public static javax.swing.JProgressBar jProgressBar9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    public static javax.swing.JTable jTable;
    public static javax.swing.JTable jTable1;
    public static javax.swing.JTable jTable2;
    public static javax.swing.JTable jTable3;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
