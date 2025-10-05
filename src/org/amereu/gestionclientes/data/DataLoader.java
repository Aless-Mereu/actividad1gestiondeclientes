package org.amereu.gestionclientes.data;

import org.amereu.gestionclientes.model.Pedido;
import org.amereu.gestionclientes.model.Cliente;

import java.util.ArrayList;

public class DataLoader {

    public static ArrayList<Cliente> cargarClientes() {
        ArrayList<Cliente> clientes = new ArrayList<>();
        clientes.add (new Cliente(1, "Alessandro", "Mereu", "alessandro.rossi@example.com"));
        clientes.add (new Cliente(2, "Laura", "Martinez", "laura.martinez@example.com"));
        clientes.add (new Cliente(3, "Carlos", "Gomez", "carlos.gomez@example.com"));
        clientes.add (new Cliente(4, "Marta", "Lopez", "marta.lopez@example.com"));
        clientes.add (new Cliente(5, "David", "Fernandez", "david.fernandez@example.com"));
        return clientes;
    }

    public static ArrayList<Pedido> cargarPedidos(ArrayList<Cliente> clientes) {
        ArrayList<Pedido> pedidos = new ArrayList<>();
        // Crear pedidos (solo usando id del cliente)
        pedidos.add(new Pedido(101, clientes.get(0).getId(), "Compra de reactivos químicos", 4));
        pedidos.add(new Pedido(102, clientes.get(1).getId(), "Material de laboratorio", 18));
        pedidos.add(new Pedido(103, clientes.get(2).getId(), "Equipos de protección", 9));
        pedidos.add(new Pedido(104, clientes.get(3).getId(), "Instrumental de vidrio", 31));
        pedidos.add(new Pedido(105, clientes.get(4).getId(), "Disolventes orgánicos", 42));
        return pedidos;
    }
}
