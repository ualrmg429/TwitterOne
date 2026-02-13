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
@Table(name="Tweet")
@Inheritance(strategy=InheritanceType.JOINED)
@PrimaryKeyJoinColumn(name="PublicacionId_publicacion", referencedColumnName="Id_publicacion")
public class Tweet extends basededatos.Publicacion implements Serializable {
	public Tweet() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == ORMConstants.KEY_TWEET_RECIBIDO) {
			return ORM_recibido;
		}
		else if (key == ORMConstants.KEY_TWEET_ETIQUETA) {
			return ORM_etiqueta;
		}
		else if (key == ORMConstants.KEY_TWEET_RETWEETEADO_POR) {
			return ORM_retweeteado_por;
		}
		else if (key == ORMConstants.KEY_TWEET_MENCIONA_A) {
			return ORM_menciona_a;
		}
		else if (key == ORMConstants.KEY_TWEET_RETWEET_DE) {
			return ORM_retweet_de;
		}
		
		return null;
	}
	
	private void this_setOwner(Object owner, int key) {
		if (key == ORMConstants.KEY_TWEET_RETWEETEADO) {
			this.retweeteado = (basededatos.Tweet) owner;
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
	
	@ManyToOne(targetEntity=basededatos.Tweet.class, fetch=FetchType.LAZY)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.LOCK})	
	@JoinColumns(value={ @JoinColumn(name="TweetPublicacionId_publicacion", referencedColumnName="PublicacionId_publicacion") }, foreignKey=@ForeignKey(name="FKTweet778416"))	
	@org.hibernate.annotations.LazyToOne(value=org.hibernate.annotations.LazyToOneOption.NO_PROXY)	
	private basededatos.Tweet retweeteado;
	
	@OneToMany(mappedBy="comentado_en", targetEntity=basededatos.Comentario.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_recibido = new java.util.HashSet();
	
	@ManyToMany(mappedBy="ORM_tiene", targetEntity=basededatos.Hashtag.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_etiqueta = new java.util.HashSet();
	
	@ManyToMany(mappedBy="ORM_hace_retweet_de", targetEntity=basededatos.Usuario.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_retweeteado_por = new java.util.HashSet();
	
	@ManyToMany(mappedBy="ORM_mencionado_en", targetEntity=basededatos.Usuario.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_menciona_a = new java.util.HashSet();
	
	@OneToMany(mappedBy="retweeteado", targetEntity=basededatos.Tweet.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_retweet_de = new java.util.HashSet();
	
	public void setRetweeteado(basededatos.Tweet value) {
		if (retweeteado != null) {
			retweeteado.retweet_de.remove(this);
		}
		if (value != null) {
			value.retweet_de.add(this);
		}
	}
	
	public basededatos.Tweet getRetweeteado() {
		return retweeteado;
	}
	
	/**
	 * This method is for internal use only.
	 */
	public void setORM_Retweeteado(basededatos.Tweet value) {
		this.retweeteado = value;
	}
	
	private basededatos.Tweet getORM_Retweeteado() {
		return retweeteado;
	}
	
	private void setORM_Recibido(java.util.Set value) {
		this.ORM_recibido = value;
	}
	
	private java.util.Set getORM_Recibido() {
		return ORM_recibido;
	}
	
	@Transient	
	public final basededatos.ComentarioSetCollection recibido = new basededatos.ComentarioSetCollection(this, _ormAdapter, ORMConstants.KEY_TWEET_RECIBIDO, ORMConstants.KEY_COMENTARIO_COMENTADO_EN, ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	private void setORM_Etiqueta(java.util.Set value) {
		this.ORM_etiqueta = value;
	}
	
	private java.util.Set getORM_Etiqueta() {
		return ORM_etiqueta;
	}
	
	@Transient	
	public final basededatos.HashtagSetCollection etiqueta = new basededatos.HashtagSetCollection(this, _ormAdapter, ORMConstants.KEY_TWEET_ETIQUETA, ORMConstants.KEY_HASHTAG_TIENE, ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Retweeteado_por(java.util.Set value) {
		this.ORM_retweeteado_por = value;
	}
	
	private java.util.Set getORM_Retweeteado_por() {
		return ORM_retweeteado_por;
	}
	
	@Transient	
	public final basededatos.UsuarioSetCollection retweeteado_por = new basededatos.UsuarioSetCollection(this, _ormAdapter, ORMConstants.KEY_TWEET_RETWEETEADO_POR, ORMConstants.KEY_USUARIO_HACE_RETWEET_DE, ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Menciona_a(java.util.Set value) {
		this.ORM_menciona_a = value;
	}
	
	private java.util.Set getORM_Menciona_a() {
		return ORM_menciona_a;
	}
	
	@Transient	
	public final basededatos.UsuarioSetCollection menciona_a = new basededatos.UsuarioSetCollection(this, _ormAdapter, ORMConstants.KEY_TWEET_MENCIONA_A, ORMConstants.KEY_USUARIO_MENCIONADO_EN, ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Retweet_de(java.util.Set value) {
		this.ORM_retweet_de = value;
	}
	
	private java.util.Set getORM_Retweet_de() {
		return ORM_retweet_de;
	}
	
	@Transient	
	public final basededatos.TweetSetCollection retweet_de = new basededatos.TweetSetCollection(this, _ormAdapter, ORMConstants.KEY_TWEET_RETWEET_DE, ORMConstants.KEY_TWEET_RETWEETEADO, ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	public String toString() {
		return super.toString();
	}
	
}
