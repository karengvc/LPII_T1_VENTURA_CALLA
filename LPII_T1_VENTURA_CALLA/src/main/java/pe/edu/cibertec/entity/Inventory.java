package pe.edu.cibertec.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_inv")
    private int idInv;

    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date fecha;

    @ManyToOne
    @JoinColumn(name = "id_prod")
    private Product product;

    @Column(name = "costo_ingreso", nullable = false)
    private double costoIngreso;

    @Column(name = "motivo_ingreso", nullable = false, length = 100)
    private String motivoIngreso;

    private int estado;
}
