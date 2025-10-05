package org.amereu.gestionclientes.main;

import org.amereu.gestionclientes.model.Pedido;
import org.amereu.gestionclientes.model.Cliente;
import org.amereu.gestionclientes.data.DataLoader;
import org.amereu.gestionclientes.service.FileManager;

import java.io.File;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {




//        FileManager.exportarCliente("src/org/amereu/gestionclientes/clientes.csv");
//        FileManager.exportarPedido("src/org/amereu/gestionclientes/pedidos.csv",DataLoader.cargarClientes());
//        FileManager.lecturaFichero("src/org/amereu/gestionclientes/pedidos.csv");
//        FileManager.lecturaFichero("src/org/amereu/gestionclientes/clientes.csv");
//        FileManager.escribirObjeto("src/org/amereu/gestionclientes/objetosClientes.dat", DataLoader.cargarClientes());
//        FileManager.escribirObjeto("src/org/amereu/gestionclientes/objetosPedidos.dat", DataLoader.cargarPedidos(DataLoader.cargarClientes()));
//        FileManager.leerObjetoCliente("src/org/amereu/gestionclientes/objetosClientes.dat");
        FileManager.leerObjetoPedido("src/org/amereu/gestionclientes/objetosPedidos.dat");
    }
}
