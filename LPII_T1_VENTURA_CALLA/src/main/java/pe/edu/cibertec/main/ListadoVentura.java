package pe.edu.cibertec.main;

import pe.edu.cibertec.entity.Inventory;

import javax.persistence.*;
import java.util.List;

public class ListadoVentura {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("LP2PU");
        EntityManager em = emf.createEntityManager();

        try {
            TypedQuery<Inventory> query =
                    em.createQuery("SELECT i FROM Inventory i", Inventory.class);

            List<Inventory> lista = query.getResultList();

            for (Inventory i : lista) {
                System.out.println("N° Inventario: " + i.getIdInv());
                System.out.println("Fecha: " + i.getFecha());
                System.out.println("Producto: " + i.getProduct().getNomProd());
                System.out.println("ID Categoría: " +
                        i.getProduct().getCategory().getIdCat());
                System.out.println("Costo ingreso: " + i.getCostoIngreso());
                System.out.println("--------------------------------");
            }

        } catch (Exception e) {
            System.out.println("❌ Error al listar inventarios");
        } finally {
            em.close();
            emf.close();
        }
    }
}
