package pe.edu.cibertec.gui;

import pe.edu.cibertec.entity.Inventory;

import javax.persistence.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ListadoVenturaGUI extends JFrame {

    private JTable table;

    public ListadoVenturaGUI() {

        setTitle("Listado de Inventarios");
        setSize(600, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        table = new JTable();
        JScrollPane scroll = new JScrollPane(table);
        add(scroll);

        listarInventarios();
    }

    private void listarInventarios() {

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Fecha");
        model.addColumn("Producto");
        model.addColumn("ID Categoría");
        model.addColumn("Costo");

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("LP2PU");
        EntityManager em = emf.createEntityManager();

        List<Inventory> lista =
                em.createQuery("SELECT i FROM Inventory i", Inventory.class)
                  .getResultList();

        for (Inventory i : lista) {
            model.addRow(new Object[]{
                    i.getIdInv(),
                    i.getFecha(),
                    i.getProduct().getNomProd(),
                    i.getProduct().getCategory().getIdCat(),
                    i.getCostoIngreso()
            });
        }

        table.setModel(model);
        em.close();
        emf.close();
    }

    public static void main(String[] args) {
        new ListadoVenturaGUI().setVisible(true);
    }
}
