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
@Table(name="Hashtag")
public class Hashtag implements Serializable {
	public Hashtag() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == ORMConstants.KEY_HASHTAG_TIENE) {
			return ORM_tiene;
		}
		
		return null;
	}
	
	@Transient	
	org.orm.util.ORMAdapter _ormAdapter = new org.orm.util.AbstractORMAdapter() {
		public java.util.Set getSet(int key) {
			return this_getSet(key);
		}
		
	};
	
	@Column(name="Id_hashtag", nullable=false, length=10)	
	@Id	
	@GeneratedValue(generator="BASEDEDATOS_HASHTAG_ID_HASHTAG_GENERATOR")	
	@org.hibernate.annotations.GenericGenerator(name="BASEDEDATOS_HASHTAG_ID_HASHTAG_GENERATOR", strategy="native")	
	private int id_hashtag;
	
	@Column(name="Nombre_hashtag", nullable=true, length=255)	
	private String nombre_hashtag;
	
	@ManyToMany(targetEntity=basededatos.Tweet.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinTable(name="Tweet_Hashtag", joinColumns={ @JoinColumn(name="HashtagId_hashtag") }, inverseJoinColumns={ @JoinColumn(name="TweetPublicacionId_publicacion") })	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_tiene = new java.util.HashSet();
	
	private void setId_hashtag(int value) {
		this.id_hashtag = value;
	}
	
	public int getId_hashtag() {
		return id_hashtag;
	}
	
	public int getORMID() {
		return getId_hashtag();
	}
	
	public void setNombre_hashtag(String value) {
		this.nombre_hashtag = value;
	}
	
	public String getNombre_hashtag() {
		return nombre_hashtag;
	}
	
	private void setORM_Tiene(java.util.Set value) {
		this.ORM_tiene = value;
	}
	
	private java.util.Set getORM_Tiene() {
		return ORM_tiene;
	}
	
	@Transient	
	public final basededatos.TweetSetCollection tiene = new basededatos.TweetSetCollection(this, _ormAdapter, ORMConstants.KEY_HASHTAG_TIENE, ORMConstants.KEY_TWEET_ETIQUETA, ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	public String toString() {
		return String.valueOf(getId_hashtag());
	}
	
}
