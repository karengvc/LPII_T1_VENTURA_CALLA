package pe.edu.cibertec.entity;

import javax.persistence.*;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prod")
    private int idProd;

    @Column(name = "nom_prod", nullable = false, length = 50)
    private String nomProd;

    @ManyToOne
    @JoinColumn(name = "id_cat")
    private Category category;

    @Column(name = "stock_actual")
    private int stockActual;
}
