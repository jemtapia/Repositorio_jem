/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package buffer.expocision;

import java.io.File;
import java.io.IOException;

// Importamos las nuevas clases para el Buffer
import java.io.FileOutputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.util.Scanner;

/**
 *
 * @author Pole
 */
public class BufferDatos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        // Mantenemos la lógica de creación del archivo de la clase pasada
        try {
            File myfile = new File("C:\\Users\\SALASC\\Desktop\\Buffer expocision\\archivoDatos.txt");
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
        try (BufferedOutputStream calle2 = new BufferedOutputStream(new FileOutputStream("C:\\Users\\SALASC\\Desktop\\Buffer expocision\\archivoDatos.txt", false))) {

            System.out.println("Ingrese nombre:");
            String nombre = entrada.nextLine();
            byte b[] = nombre.getBytes();
            System.out.println("Ingrese apellido:");
            String apellido = entrada.nextLine();
            byte c[] = apellido.getBytes();
            String reporte = String.format("Nombre: %s\nApellido: %s\n", nombre,apellido);
            byte a[] = reporte.getBytes();
            calle2.write(a);
            calle2.close();
            

        } catch (IOException e) {
            System.out.println("error de escritura");
        }

        try (BufferedInputStream calle2 = new BufferedInputStream(new FileInputStream("C:\\Users\\SALASC\\Desktop\\Buffer expocision\\archivoDatos.txt"))) {

            int byteleido;
            StringBuilder contenido = new StringBuilder();
            while ((byteleido = calle2.read()) != -1) {
                contenido.append((char) byteleido);
            }
            System.out.println(contenido);
        } catch (IOException e) {
            System.out.println("error de lectura");
        }
    }

}
