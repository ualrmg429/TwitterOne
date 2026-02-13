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
@Table(name="Publicacion")
@Inheritance(strategy=InheritanceType.JOINED)
public class Publicacion implements Serializable {
	public Publicacion() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == ORMConstants.KEY_PUBLICACION_CONTIENE) {
			return ORM_contiene;
		}
		else if (key == ORMConstants.KEY_PUBLICACION_RECIBE_ME_GUSTA_DE) {
			return ORM_recibe_me_gusta_de;
		}
		
		return null;
	}
	
	private void this_setOwner(Object owner, int key) {
		if (key == ORMConstants.KEY_PUBLICACION_ES_DE) {
			this.es_de = (basededatos.Usuario) owner;
		}
	}
	
	@Transient	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public java.util.Set getSet(int key) {
			return this_getSet(key);
		}
		
		public void setOwner(Object owner, int key) {
			this_setOwner(owner, key);
		}
		
	};
	
	@Column(name="Id_publicacion", nullable=false, length=10)	
	@Id	
	@GeneratedValue(generator="BASEDEDATOS_PUBLICACION_ID_PUBLICACION_GENERATOR")	
	@org.hibernate.annotations.GenericGenerator(name="BASEDEDATOS_PUBLICACION_ID_PUBLICACION_GENERATOR", strategy="native")	
	private int id_publicacion;
	
	@ManyToOne(targetEntity=basededatos.Usuario.class, fetch=FetchType.LAZY)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.LOCK})	
	@JoinColumns(value={ @JoinColumn(name="UsuarioAutenticadoId_autenticado", referencedColumnName="AutenticadoId_autenticado", nullable=false) }, foreignKey=@ForeignKey(name="FKPublicacio172053"))	
	@org.hibernate.annotations.LazyToOne(value=org.hibernate.annotations.LazyToOneOption.NO_PROXY)	
	private basededatos.Usuario es_de;
	
	@Column(name="Fecha_publicacion", nullable=true)	
	@Temporal(TemporalType.DATE)	
	private java.util.Date fecha_publicacion;
	
	@Column(name="Texto", nullable=true, length=255)	
	private String texto;
	
	@OneToMany(mappedBy="publicado_en", targetEntity=basededatos.Contenido.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_contiene = new java.util.HashSet();
	
	@ManyToMany(mappedBy="ORM_da_me_gusta_a", targetEntity=basededatos.Usuario.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_recibe_me_gusta_de = new java.util.HashSet();
	
	private void setId_publicacion(int value) {
		this.id_publicacion = value;
	}
	
	public int getId_publicacion() {
		return id_publicacion;
	}
	
	public int getORMID() {
		return getId_publicacion();
	}
	
	public void setFecha_publicacion(java.util.Date value) {
		this.fecha_publicacion = value;
	}
	
	public java.util.Date getFecha_publicacion() {
		return fecha_publicacion;
	}
	
	public void setTexto(String value) {
		this.texto = value;
	}
	
	public String getTexto() {
		return texto;
	}
	
	private void setORM_Contiene(java.util.Set value) {
		this.ORM_contiene = value;
	}
	
	private java.util.Set getORM_Contiene() {
		return ORM_contiene;
	}
	
	@Transient	
	public final basededatos.ContenidoSetCollection contiene = new basededatos.ContenidoSetCollection(this, _ormAdapter, ORMConstants.KEY_PUBLICACION_CONTIENE, ORMConstants.KEY_CONTENIDO_PUBLICADO_EN, ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	public void setEs_de(basededatos.Usuario value) {
		if (es_de != null) {
			es_de.publica.remove(this);
		}
		if (value != null) {
			value.publica.add(this);
		}
	}
	
	public basededatos.Usuario getEs_de() {
		return es_de;
	}
	
	/**
	 * This method is for internal use only.
	 */
	public void setORM_Es_de(basededatos.Usuario value) {
		this.es_de = value;
	}
	
	private basededatos.Usuario getORM_Es_de() {
		return es_de;
	}
	
	private void setORM_Recibe_me_gusta_de(java.util.Set value) {
		this.ORM_recibe_me_gusta_de = value;
	}
	
	private java.util.Set getORM_Recibe_me_gusta_de() {
		return ORM_recibe_me_gusta_de;
	}
	
	@Transient	
	public final basededatos.UsuarioSetCollection recibe_me_gusta_de = new basededatos.UsuarioSetCollection(this, _ormAdapter, ORMConstants.KEY_PUBLICACION_RECIBE_ME_GUSTA_DE, ORMConstants.KEY_USUARIO_DA_ME_GUSTA_A, ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	public String toString() {
		return String.valueOf(getId_publicacion());
	}
	
}
