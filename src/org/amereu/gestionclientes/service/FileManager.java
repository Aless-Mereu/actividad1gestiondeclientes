package org.amereu.gestionclientes.service;

import org.amereu.gestionclientes.data.DataLoader;
import org.amereu.gestionclientes.model.Cliente;
import org.amereu.gestionclientes.model.Pedido;


import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {

    public static void exportarCliente(String path) {
        File file = new File(path);
        PrintWriter pw = null;

        try {
            pw = new PrintWriter(new FileWriter(file, true));
            pw.println("id,nombre,apellido,email");
            for (Cliente c : DataLoader.cargarClientes()) {
                pw.println(c.getId() + "," + c.getNombre() + ","
                        + c.getApellido() + "," + c.getEmail());
            }
        } catch (IOException e) {
            System.out.println("Error al exportar el archivo" + e.getMessage());
        } finally {
            pw.close();
        }
    }

    public static void exportarPedido(String path, ArrayList<Cliente> clientes) {
        File file = new File(path);
        PrintWriter pw = null;

        try {
            pw = new PrintWriter(new FileWriter(file, true));
            pw.println("id,idCliente,descripcion,cantidad");
            for (Pedido p : DataLoader.cargarPedidos(clientes)) {
                pw.println(p.getId() + "," + p.getIdCliente() + ","
                        + p.getDescripcion() + "," + p.getCantidad());
            }
        } catch (IOException e) {
            System.out.println("Error al exportar el archivo" + e.getMessage());
        } finally {
            pw.close();
        }
    }

    public static void lecturaFichero(String path) {
        File file = new File(path);
        FileReader fileReader = null;

        try {
            fileReader = new FileReader(file);
            int lectorCodigo;
            while ((lectorCodigo = fileReader.read()) != -1) {
                System.out.print((char) lectorCodigo);
            }

        } catch (FileNotFoundException e) {
            System.out.println("No se puede realizar la lectura");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo");
        } finally {
            try {
                fileReader.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar el archivo");
            }
        }
    }

    public static void escribirObjeto(String path, Object objeto) {
        Scanner lector = new Scanner(System.in);
        File file = new File(path);
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        boolean fallo = false;
        do {
            try {
                fos = new FileOutputStream(file);
                oos = new ObjectOutputStream(fos);
                oos.writeObject(objeto);
            } catch (FileNotFoundException e) {
                System.out.println("El fichero no existe. Quieres crearlo?");
                boolean crear = lector.nextBoolean();
                if (crear) {
                    fallo = true;
                    try {
                        file.createNewFile();
                    } catch (IOException ex) {
                        System.out.println("Error al crear el fichero.");
                    }
                }
            } catch (IOException e) {
                System.out.println("Error al escribir el fichero.");
            }
        } while (fallo);

    }

    public static void leerObjetoCliente(String path) {
        File file = new File(path);
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(file);
            ois = new ObjectInputStream(fis);
            ArrayList<Cliente> clientes = (ArrayList<Cliente>) ois.readObject();
            System.out.println("Clientes encontrados:");
            for (Cliente c : clientes) {
                System.out.println(c);
            }
        } catch (FileNotFoundException e) {
            System.out.println("el fichero no existe");
        } catch (IOException e) {
            System.out.println("No tienes permiso de lectura");
        } catch (ClassNotFoundException | ClassCastException e) {
            System.out.println("Error en la clase de lectura");
        } finally {
            try {
                fis.close();
            } catch (IOException | NullPointerException e) {
                System.out.println("Error al cerrar el archivo");
            }
        }
    }

    public static void leerObjetoPedido(String path) {
        File file = new File(path);
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(file);
            ois = new ObjectInputStream(fis);
            ArrayList<Pedido> pedidos = (ArrayList<Pedido>) ois.readObject();
            System.out.println("Pedidos encontrados:");
            for (Pedido p : pedidos) {
                System.out.println(p);
            }
        } catch (FileNotFoundException e) {
            System.out.println("el fichero no existe");
        } catch (IOException e) {
            System.out.println("No tienes permiso de lectura");
        } catch (ClassNotFoundException | ClassCastException e) {
            System.out.println("Error en la clase de lectura");
        } finally {
            try {
                fis.close();
            } catch (IOException | NullPointerException e) {
                System.out.println("Error al cerrar el archivo");
            }
        }
    }




}
