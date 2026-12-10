/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buddy;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
/**
 *
 * @author victo
 */
public class Excel {
    public void exportarExcel(ArrayList <Procesobuddy> totalprocesos, ArrayList <Procesobuddy> Esperacorta, ArrayList <Procesobuddy> Esperamediana, ArrayList <Procesobuddy> Esperalarga) throws IOException {
        JFileChooser chooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Archivos de excel", "xls");
        chooser.setFileFilter(filter);
        chooser.setDialogTitle("Guardar archivo");
        chooser.setAcceptAllFileFilterUsed(false);
        if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
            String ruta = chooser.getSelectedFile().toString().concat(".xls");
            try {
                File archivoXLS = new File(ruta);
                if (archivoXLS.exists()) {
                    archivoXLS.delete();
                }
                archivoXLS.createNewFile();
                Workbook libro = new HSSFWorkbook();
                FileOutputStream archivo = new FileOutputStream(archivoXLS);
                //hoja para los procesos que fueron entrando a memoria a lo largo de el programa
                Sheet hoja = libro.createSheet("Procesos en memoria");
                hoja.setDisplayGridlines(false);
                for (int f = 0; f < totalprocesos.size(); f++) {
                    Row fila = hoja.createRow(f);
                    for (int c = 0; c < 4; c++) {
                        Cell celda = fila.createCell(c);
                        if (f == 0 && c==0) {
                            celda.setCellValue("ID");
                        }
                        if (f == 0 && c==1) {
                            celda.setCellValue("Tamaño proceso");
                        }
                        if (f == 0 && c==2) {
                            celda.setCellValue("Tamaño bloque");
                        }
                        if (f == 0 && c==3) {
                            celda.setCellValue("fragmentacion");
                        }
                    }
                }
                int filaInicio = 1;
                for (int f = 0; f < totalprocesos.size(); f++) {
                    Row fila = hoja.createRow(filaInicio);
                    filaInicio++;
                    for (int c = 0; c < 4; c++) {
                        Cell celda = fila.createCell(c);
                        if(c==0){
                            celda.setCellValue(totalprocesos.get(f).id);
                        }
                        if(c==1){
                            celda.setCellValue(totalprocesos.get(f).tamaño);
                        }
                        if(c==2){
                            celda.setCellValue(totalprocesos.get(f).bloq);
                        }
                        if(c==3){
                            celda.setCellValue(totalprocesos.get(f).fragmentacion);
                        }
                    }
                }
                //hoja para los procesos que fueron entrando a la cola corta a lo largo de el programa
                Sheet hoja1 = libro.createSheet("Procesos en cola corta");
                hoja1.setDisplayGridlines(false);
                for (int f = 0; f < Esperacorta.size(); f++) {
                    Row fila = hoja1.createRow(f);
                    for (int c = 0; c < 4; c++) {
                        Cell celda = fila.createCell(c);
                        if (f == 0 && c==0) {
                            celda.setCellValue("ID");
                        }
                        if (f == 0 && c==1) {
                            celda.setCellValue("Tamaño proceso");
                        }
                        if (f == 0 && c==2) {
                            celda.setCellValue("Tamaño bloque");
                        }
                        if (f == 0 && c==3) {
                            celda.setCellValue("fragmentacion");
                        }
                    }
                }
                filaInicio = 1;//se reinicia
                for (int f = 0; f < Esperacorta.size(); f++) {
                    Row fila = hoja1.createRow(filaInicio);
                    filaInicio++;
                    for (int c = 0; c < 4; c++) {
                        Cell celda = fila.createCell(c);
                        if(c==0){
                            celda.setCellValue(Esperacorta.get(f).id);
                        }
                        if(c==1){
                            celda.setCellValue(Esperacorta.get(f).tamaño);
                        }
                        if(c==2){
                            celda.setCellValue(Esperacorta.get(f).bloq);
                        }
                        if(c==3){
                            celda.setCellValue(Esperacorta.get(f).fragmentacion);
                        }
                    }
                }
                //hoja para los procesos que fueron entrando a la cola mediana a lo largo de el programa
                Sheet hoja2 = libro.createSheet("Procesos en cola mediana");
                hoja2.setDisplayGridlines(false);
                for (int f = 0; f < Esperamediana.size(); f++) {
                    Row fila = hoja2.createRow(f);
                    for (int c = 0; c < 4; c++) {
                        Cell celda = fila.createCell(c);
                        if (f == 0 && c==0) {
                            celda.setCellValue("ID");
                        }
                        if (f == 0 && c==1) {
                            celda.setCellValue("Tamaño proceso");
                        }
                        if (f == 0 && c==2) {
                            celda.setCellValue("Tamaño bloque");
                        }
                        if (f == 0 && c==3) {
                            celda.setCellValue("fragmentacion");
                        }
                    }
                }
                filaInicio = 1;//se reinicia
                for (int f = 0; f < Esperamediana.size(); f++) {
                    Row fila = hoja2.createRow(filaInicio);
                    filaInicio++;
                    for (int c = 0; c < 4; c++) {
                        Cell celda = fila.createCell(c);
                        if(c==0){
                            celda.setCellValue(Esperamediana.get(f).id);
                        }
                        if(c==1){
                            celda.setCellValue(Esperamediana.get(f).tamaño);
                        }
                        if(c==2){
                            celda.setCellValue(Esperamediana.get(f).bloq);
                        }
                        if(c==3){
                            celda.setCellValue(Esperamediana.get(f).fragmentacion);
                        }
                    }
                }
                //hoja para los procesos que fueron entrando a la cola larga a lo largo de el programa
                Sheet hoja3 = libro.createSheet("Procesos en cola larga");
                hoja3.setDisplayGridlines(false);
                for (int f = 0; f < Esperalarga.size(); f++) {
                    Row fila = hoja3.createRow(f);
                    for (int c = 0; c < 4; c++) {
                        Cell celda = fila.createCell(c);
                        if (f == 0 && c==0) {
                            celda.setCellValue("ID");
                        }
                        if (f == 0 && c==1) {
                            celda.setCellValue("Tamaño proceso");
                        }
                        if (f == 0 && c==2) {
                            celda.setCellValue("Tamaño bloque");
                        }
                        if (f == 0 && c==3) {
                            celda.setCellValue("fragmentacion");
                        }
                    }
                }
                filaInicio = 1;//se reinicia
                for (int f = 0; f < Esperalarga.size(); f++) {
                    Row fila = hoja3.createRow(filaInicio);
                    filaInicio++;
                    for (int c = 0; c < 4; c++) {
                        Cell celda = fila.createCell(c);
                        if(c==0){
                            celda.setCellValue(Esperalarga.get(f).id);
                        }
                        if(c==1){
                            celda.setCellValue(Esperalarga.get(f).tamaño);
                        }
                        if(c==2){
                            celda.setCellValue(Esperalarga.get(f).bloq);
                        }
                        if(c==3){
                            celda.setCellValue(Esperalarga.get(f).fragmentacion);
                        }
                    }
                }
                libro.write(archivo);
                archivo.close();
                Desktop.getDesktop().open(archivoXLS);
            } catch (IOException | NumberFormatException e) {
                throw e;
            }
        }
    }
}
