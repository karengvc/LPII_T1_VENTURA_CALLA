package pe.edu.cibertec.gui;

import pe.edu.cibertec.entity.Inventory;
import pe.edu.cibertec.entity.Product;

import javax.persistence.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.Date;

public class RegistroVenturaGUI extends JFrame {

    private JTextField txtCosto;
    private JTextField txtMotivo;
    private JButton btnRegistrar;

    public RegistroVenturaGUI() {

        setTitle("Registro de Inventario");
        setSize(300, 200);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblCosto = new JLabel("Costo Ingreso:");
        lblCosto.setBounds(20, 20, 100, 25);
        add(lblCosto);

        txtCosto = new JTextField();
        txtCosto.setBounds(130, 20, 120, 25);
        add(txtCosto);

        JLabel lblMotivo = new JLabel("Motivo:");
        lblMotivo.setBounds(20, 60, 100, 25);
        add(lblMotivo);

        txtMotivo = new JTextField();
        txtMotivo.setBounds(130, 60, 120, 25);
        add(txtMotivo);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(80, 110, 120, 30);
        add(btnRegistrar);

        btnRegistrar.addActionListener(e -> registrarInventario());
    }

    private void registrarInventario() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("LP2PU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Product producto = em.find(Product.class, 1);

            Inventory inv = new Inventory();
            inv.setFecha(new Date());
            inv.setProduct(producto);
            inv.setCostoIngreso(Double.parseDouble(txtCosto.getText()));
            inv.setMotivoIngreso(txtMotivo.getText());
            inv.setEstado(1);

            em.persist(inv);
            em.getTransaction().commit();

            JOptionPane.showMessageDialog(this,
                    "Inventario registrado correctamente");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al registrar inventario");
        } finally {
            em.close();
            emf.close();
        }
    }

    public static void main(String[] args) {
        new RegistroVenturaGUI().setVisible(true);
    }
}
