package org.amereu.gestionclientes.main;

import org.amereu.gestionclientes.data.DataLoader;
import org.amereu.gestionclientes.service.FileManager;

import javax.swing.*;

public class MainMenu {
    public static void main(String[] args) {

        int option;
        do {
            String menu = """
                    ===MENU===
                    0. Salir
                    1. Exportar cliente fichero a .csv
                    2. Exportar pedido a .csv
                    3. Leer fichero.csv de cliente
                    4. Leer fichero.csv de pedido
                    5. Exportar objeto cliente a .dat
                    6. Exportar objeto pedido a .dat
                    7. Leer objeto cliente
                    8. Leer objeto pedido    
                    """;

            option = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (option) {
                case 0 -> System.exit(0);
                case 1 -> FileManager.exportarCliente("src/org/amereu/gestionclientes/clientes.csv");
                case 2 -> FileManager.exportarPedido("src/org/amereu/gestionclientes/pedidos.csv", DataLoader.cargarClientes());
                case 3 -> FileManager.lecturaFichero("src/org/amereu/gestionclientes/clientes.csv");
                case 4 -> FileManager.lecturaFichero("src/org/amereu/gestionclientes/pedidos.csv");
                case 5 -> FileManager.escribirObjeto("src/org/amereu/gestionclientes/objetosClientes.dat", DataLoader.cargarClientes());
                case 6 -> FileManager.escribirObjeto("src/org/amereu/gestionclientes/objetosPedidos.dat", DataLoader.cargarPedidos(DataLoader.cargarClientes()));
                case 7 -> FileManager.leerObjetoCliente("src/org/amereu/gestionclientes/objetosClientes.dat");
                case 8 -> FileManager.leerObjetoPedido("src/org/amereu/gestionclientes/objetosPedidos.dat");
                default -> JOptionPane.showMessageDialog(null,
                        "Opcion no permitida, por favor ingrese una valida");

            }
        } while (true);

    }

}
