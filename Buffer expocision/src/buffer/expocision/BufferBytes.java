/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package buffer.expocision;

import java.io.File;
import java.io.IOException;

// Importamos las nuevas clases para el Buffer
import java.io.FileReader;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.BufferedOutputStream;
import java.io.BufferedInputStream;
import java.io.FileInputStream;

/**
 *
 * @author Pole
 */
public class BufferBytes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Mantenemos la lógica de creación del archivo de la clase pasada
        try {
            File myfile = new File("C:\\Users\\SALASC\\Desktop\\Buffer expocision\\archivoBb.txt");
            if (myfile.createNewFile()) {
                System.out.println("Archivo creado: " + myfile.getName());
            } else {
                System.out.println("El archivo ya existe");
            }
        } catch (IOException e) {
            System.out.println("Error al crear el archivo");
        }

        // --- ESCRITURA CON BUFFER ---
        // "Envolvemos" el FileWriter dentro de un BufferedWriter
        try (BufferedOutputStream calle2 = new BufferedOutputStream(new FileOutputStream("C:\\Users\\SALASC\\Desktop\\Buffer expocision\\archivoBb.txt", false))) {

            String data = "\nBuenos dias\n";
            byte b[] = data.getBytes();
            calle2.write(b);
            
            String data1 = "Trabajando\n";
            byte c[] = data1.getBytes();
            calle2.write(c);


            String data2 = "Con BYTES\n";
            byte d[] = data2.getBytes();
            calle2.write(d);
            calle2.close();

        } catch (IOException e) {
            System.out.println("error de escritura");
        }

        // --- LECTURA CON BUFFER ---
        // "Envolvemos" el FileReader dentro de un BufferedReader
        try (BufferedInputStream calle2 = new BufferedInputStream(new FileInputStream("C:\\Users\\SALASC\\Desktop\\Buffer expocision\\archivoBb.txt"))) {

            int byteleido;
            StringBuilder contenido = new StringBuilder();
            while ((byteleido = calle2.read()) != -1) {
                contenido.append((char)byteleido);
            }
            System.out.println("Contenido:"+ contenido);
        } catch (IOException e) {
            System.out.println("error de lectura");
        }
    }

}
