package view;

import controller.ControladorPedidos;
import model.Pedido;

import javax.swing.*;
import java.awt.*;

public class RegistroPedido extends JFrame {

    private JTextField txtId;
    private JTextField txtDireccion;
    private JComboBox<String> comboTipo;
    private ControladorPedidos controlador;

    public RegistroPedido(ControladorPedidos controlador) {
        this.controlador = controlador;

        setTitle("Registrar Pedido");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 5, 5));

        add(new JLabel("ID:"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel("Dirección:"));
        txtDireccion = new JTextField();
        add(txtDireccion);

        add(new JLabel("Tipo:"));
        comboTipo = new JComboBox<>(new String[]{"Comida", "Encomienda", "Express"});
        add(comboTipo);

        JButton btnGuardar = new JButton("Guardar");
        add(new JLabel());
        add(btnGuardar);

        btnGuardar.addActionListener(e -> guardarPedido());
    }

    private void guardarPedido() {
        String id = txtId.getText().trim();
        String direccion = txtDireccion.getText().trim();
        String tipo = (String) comboTipo.getSelectedItem();

        if (id.isEmpty() || direccion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
            return;
        }

        Pedido pedido = new Pedido(id, direccion, tipo);
        controlador.agregarPedido(pedido);

        JOptionPane.showMessageDialog(this, "Pedido registrado correctamente.");
        dispose();
    }
}
