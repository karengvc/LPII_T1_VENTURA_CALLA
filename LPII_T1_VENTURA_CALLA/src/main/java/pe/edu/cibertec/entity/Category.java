package pe.edu.cibertec.entity;

import javax.persistence.*;
import pe.edu.cibertec.enums.FrecuenciaCompra;

@Entity
@Table(name = "category")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cat")
    private int idCat;

    @Column(nullable = false, length = 50)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(name = "frecuencia_compra", nullable = false)
    private FrecuenciaCompra frecuenciaCompra;

	public int getIdCat() {
		return idCat;
	}

	public void setIdCat(int idCat) {
		this.idCat = idCat;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public FrecuenciaCompra getFrecuenciaCompra() {
		return frecuenciaCompra;
	}

	public void setFrecuenciaCompra(FrecuenciaCompra frecuenciaCompra) {
		this.frecuenciaCompra = frecuenciaCompra;
	}
    
    

}
