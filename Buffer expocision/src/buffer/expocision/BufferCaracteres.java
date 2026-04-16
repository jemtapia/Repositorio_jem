/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package buffer.expocision;

import java.io.File;
import java.io.IOException;

// Importamos las nuevas clases para el Buffer
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
/**
 *
 * @author Pole
 */
public class BufferCaracteres {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Mantenemos la lógica de creación del archivo de la clase pasada
        try {
            File myfile = new File("C:\\Users\\SALASC\\Desktop\\Buffer expocision\\archivoBc.txt");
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
        try (BufferedWriter calle1 = new BufferedWriter(new FileWriter("C:\\Users\\SALASC\\Desktop\\Buffer expocision\\archivoBc.txt", false))) {
            
            calle1.write("Practica");
            calle1.newLine(); // Método propio del Buffer para saltar de línea
            
            calle1.write("usando");
            calle1.newLine();
            
            calle1.write("caracteres");
            calle1.newLine();
            
            // calle1.close(); // No es necesario cerrar manualmente con try-with-resources
            System.out.println("El archivo ha sido escrito con Buffer");
            
        } catch (IOException e) {
            System.out.println("error de escritura");
        }

        // --- LECTURA CON BUFFER ---
        // "Envolvemos" el FileReader dentro de un BufferedReader
        try (BufferedReader calle2 = new BufferedReader(new FileReader("C:\\Users\\SALASC\\Desktop\\Buffer expocision\\archivoBc.txt"))) {
            
            String linea; // Usamos un String en lugar de un int (carácter)
            
            // readLine() lee una línea completa hasta encontrar un salto de línea
            // Es mucho más cómodo que leer letra por letra
            while ((linea = calle2.readLine()) != null) {
                System.out.println(linea);
            }

        } catch (IOException e) {
            System.out.println("error de lectura");
        }
    }
    
}
