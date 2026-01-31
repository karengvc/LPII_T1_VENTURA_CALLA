package pe.edu.cibertec.main;

import pe.edu.cibertec.entity.Inventory;
import pe.edu.cibertec.entity.Product;

import javax.persistence.*;
import java.util.Date;

public class RegistroVentura {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("LP2PU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Product producto = em.find(Product.class, 1);

            if (producto == null) {
                System.out.println("❌ Producto no existe");
                return;
            }

            Inventory inv = new Inventory();
            inv.setFecha(new Date());
            inv.setProduct(producto);
            inv.setCostoIngreso(1200.50);
            inv.setMotivoIngreso("Ingreso por compra");
            inv.setEstado(1);

            em.persist(inv);
            em.getTransaction().commit();

            System.out.println("✅ Inventario registrado correctamente");

        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("❌ Error al registrar inventario");
        } finally {
            em.close();
            emf.close();
        }
    }
}
