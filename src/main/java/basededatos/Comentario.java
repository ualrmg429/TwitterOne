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
@Table(name="Comentario")
@Inheritance(strategy=InheritanceType.JOINED)
@PrimaryKeyJoinColumn(name="PublicacionId_publicacion", referencedColumnName="Id_publicacion")
public class Comentario extends basededatos.Publicacion implements Serializable {
	public Comentario() {
	}
	
	private void this_setOwner(Object owner, int key) {
		if (key == ORMConstants.KEY_COMENTARIO_COMENTADO_EN) {
			this.comentado_en = (basededatos.Tweet) owner;
		}
	}
	
	@Transient	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public void setOwner(Object owner, int key) {
			this_setOwner(owner, key);
		}
		
	};
	
	@ManyToOne(targetEntity=basededatos.Tweet.class, fetch=FetchType.LAZY)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.LOCK})	
	@JoinColumns(value={ @JoinColumn(name="TweetPublicacionId_publicacion", referencedColumnName="PublicacionId_publicacion", nullable=false) }, foreignKey=@ForeignKey(name="FKComentario790323"))	
	@org.hibernate.annotations.LazyToOne(value=org.hibernate.annotations.LazyToOneOption.NO_PROXY)	
	private basededatos.Tweet comentado_en;
	
	public void setComentado_en(basededatos.Tweet value) {
		if (comentado_en != null) {
			comentado_en.recibido.remove(this);
		}
		if (value != null) {
			value.recibido.add(this);
		}
	}
	
	public basededatos.Tweet getComentado_en() {
		return comentado_en;
	}
	
	/**
	 * This method is for internal use only.
	 */
	public void setORM_Comentado_en(basededatos.Tweet value) {
		this.comentado_en = value;
	}
	
	private basededatos.Tweet getORM_Comentado_en() {
		return comentado_en;
	}
	
	public String toString() {
		return super.toString();
	}
	
}
