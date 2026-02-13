/**
 * "Visual Paradigm: DO NOT MODIFY THIS FILE!"
 * 
 * This is an automatic generated file. It will be regenerated every time 
 * you generate persistence class.
 * 
 * Modifying its content may cause the program not work, or your work may lost.
 */

/**
 * Licensee: raulm(University of Almeria)
 * License Type: Academic
 */
package basededatos;

import java.io.Serializable;
import javax.persistence.*;
@Entity
@org.hibernate.annotations.Proxy(lazy=false)
@Table(name="Contenido")
public class Contenido implements Serializable {
	public Contenido() {
	}
	
	private void this_setOwner(Object owner, int key) {
		if (key == ORMConstants.KEY_CONTENIDO_PUBLICADO_EN) {
			this.publicado_en = (basededatos.Publicacion) owner;
		}
		
		else if (key == ORMConstants.KEY_CONTENIDO_ES_P_DE) {
			this.es_p_de = (basededatos.Usuario) owner;
		}
		
		else if (key == ORMConstants.KEY_CONTENIDO_ES_F_DE) {
			this.es_f_de = (basededatos.Usuario) owner;
		}
	}
	
	@Transient	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public void setOwner(Object owner, int key) {
			this_setOwner(owner, key);
		}
		
	};
	
	@Column(name="Id_contenido", nullable=false, length=10)	
	@Id	
	@GeneratedValue(generator="BASEDEDATOS_CONTENIDO_ID_CONTENIDO_GENERATOR")	
	@org.hibernate.annotations.GenericGenerator(name="BASEDEDATOS_CONTENIDO_ID_CONTENIDO_GENERATOR", strategy="native")	
	private int id_contenido;
	
	@ManyToOne(targetEntity=basededatos.Publicacion.class, fetch=FetchType.LAZY)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.LOCK})	
	@JoinColumns(value={ @JoinColumn(name="PublicacionId_publicacion", referencedColumnName="Id_publicacion") }, foreignKey=@ForeignKey(name="FKContenido859861"))	
	@org.hibernate.annotations.LazyToOne(value=org.hibernate.annotations.LazyToOneOption.NO_PROXY)	
	private basededatos.Publicacion publicado_en;
	
	@Column(name="Url", nullable=true, length=255)	
	private String url;
	
	@Column(name="Tipo", nullable=true, length=255)	
	private String tipo;
	
	@OneToOne(mappedBy="tiene_fPerfil", targetEntity=basededatos.Usuario.class, fetch=FetchType.LAZY)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyToOne(value=org.hibernate.annotations.LazyToOneOption.NO_PROXY)	
	private basededatos.Usuario es_p_de;
	
	@OneToOne(mappedBy="tiene_fFondo", targetEntity=basededatos.Usuario.class, fetch=FetchType.LAZY)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyToOne(value=org.hibernate.annotations.LazyToOneOption.NO_PROXY)	
	private basededatos.Usuario es_f_de;
	
	private void setId_contenido(int value) {
		this.id_contenido = value;
	}
	
	public int getId_contenido() {
		return id_contenido;
	}
	
	public int getORMID() {
		return getId_contenido();
	}
	
	public void setUrl(String value) {
		this.url = value;
	}
	
	public String getUrl() {
		return url;
	}
	
	public void setTipo(String value) {
		this.tipo = value;
	}
	
	public String getTipo() {
		return tipo;
	}
	
	public void setPublicado_en(basededatos.Publicacion value) {
		if (publicado_en != null) {
			publicado_en.contiene.remove(this);
		}
		if (value != null) {
			value.contiene.add(this);
		}
	}
	
	public basededatos.Publicacion getPublicado_en() {
		return publicado_en;
	}
	
	/**
	 * This method is for internal use only.
	 */
	public void setORM_Publicado_en(basededatos.Publicacion value) {
		this.publicado_en = value;
	}
	
	private basededatos.Publicacion getORM_Publicado_en() {
		return publicado_en;
	}
	
	public void setEs_p_de(basededatos.Usuario value) {
		if (this.es_p_de != value) {
			basededatos.Usuario les_p_de = this.es_p_de;
			this.es_p_de = value;
			if (value != null) {
				es_p_de.setTiene_fPerfil(this);
			}
			if (les_p_de != null && les_p_de.getTiene_fPerfil() == this) {
				les_p_de.setTiene_fPerfil(null);
			}
		}
	}
	
	public basededatos.Usuario getEs_p_de() {
		return es_p_de;
	}
	
	public void setEs_f_de(basededatos.Usuario value) {
		if (this.es_f_de != value) {
			basededatos.Usuario les_f_de = this.es_f_de;
			this.es_f_de = value;
			if (value != null) {
				es_f_de.setTiene_fFondo(this);
			}
			if (les_f_de != null && les_f_de.getTiene_fFondo() == this) {
				les_f_de.setTiene_fFondo(null);
			}
		}
	}
	
	public basededatos.Usuario getEs_f_de() {
		return es_f_de;
	}
	
	public String toString() {
		return String.valueOf(getId_contenido());
	}
	
}
