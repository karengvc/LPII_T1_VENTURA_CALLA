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

	public int getIdInv() {
		return idInv;
	}

	public void setIdInv(int idInv) {
		this.idInv = idInv;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public double getCostoIngreso() {
		return costoIngreso;
	}

	public void setCostoIngreso(double costoIngreso) {
		this.costoIngreso = costoIngreso;
	}

	public String getMotivoIngreso() {
		return motivoIngreso;
	}

	public void setMotivoIngreso(String motivoIngreso) {
		this.motivoIngreso = motivoIngreso;
	}

	public int getEstado() {
		return estado;
	}

	public void setEstado(int estado) {
		this.estado = estado;
	}
    
}
