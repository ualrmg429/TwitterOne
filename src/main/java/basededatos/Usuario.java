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
@Table(name="Usuario")
@Inheritance(strategy=InheritanceType.JOINED)
@PrimaryKeyJoinColumn(name="AutenticadoId_autenticado", referencedColumnName="Id_autenticado")
public class Usuario extends basededatos.Autenticado implements Serializable {
	public Usuario() {
	}
	
	private java.util.Set this_getSet (int key) {
		if (key == ORMConstants.KEY_USUARIO_HACE_RETWEET_DE) {
			return ORM_hace_retweet_de;
		}
		else if (key == ORMConstants.KEY_USUARIO_PUBLICA) {
			return ORM_publica;
		}
		else if (key == ORMConstants.KEY_USUARIO_DA_ME_GUSTA_A) {
			return ORM_da_me_gusta_a;
		}
		else if (key == ORMConstants.KEY_USUARIO_SEGUIDO_POR) {
			return ORM_seguido_por;
		}
		else if (key == ORMConstants.KEY_USUARIO_BLOQUEA_A) {
			return ORM_bloquea_a;
		}
		else if (key == ORMConstants.KEY_USUARIO_MENCIONADO_EN) {
			return ORM_mencionado_en;
		}
		else if (key == ORMConstants.KEY_USUARIO_SEGUIDOR_DE) {
			return ORM_seguidor_de;
		}
		else if (key == ORMConstants.KEY_USUARIO_BLOQUEADO_POR) {
			return ORM_bloqueado_por;
		}
		
		return null;
	}
	
	private void this_setOwner(Object owner, int key) {
		if (key == ORMConstants.KEY_USUARIO_TIENE_FPERFIL) {
			this.tiene_fPerfil = (basededatos.Contenido) owner;
		}
		
		else if (key == ORMConstants.KEY_USUARIO_TIENE_FFONDO) {
			this.tiene_fFondo = (basededatos.Contenido) owner;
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
	
	@Column(name="Nick", nullable=true, length=255)	
	private String nick;
	
	@Column(name="Nombre_usuario", nullable=true, length=255)	
	private String nombre_usuario;
	
	@Column(name="Fecha_registro", nullable=true)	
	@Temporal(TemporalType.DATE)	
	private java.util.Date fecha_registro;
	
	@Column(name="Descripcion", nullable=true, length=255)	
	private String descripcion;
	
	@Column(name="TiempoBaneo", nullable=false, length=10)	
	private int tiempoBaneo;
	
	@OneToOne(targetEntity=basededatos.Contenido.class, fetch=FetchType.LAZY)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinColumns(value={ @JoinColumn(name="ContenidoId_contenido2", referencedColumnName="Id_contenido") }, foreignKey=@ForeignKey(name="FKUsuario929212"))	
	@org.hibernate.annotations.LazyToOne(value=org.hibernate.annotations.LazyToOneOption.NO_PROXY)	
	private basededatos.Contenido tiene_fFondo;
	
	@OneToOne(targetEntity=basededatos.Contenido.class, fetch=FetchType.LAZY)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinColumns(value={ @JoinColumn(name="ContenidoId_contenido", referencedColumnName="Id_contenido") }, foreignKey=@ForeignKey(name="FKUsuario252072"))	
	@org.hibernate.annotations.LazyToOne(value=org.hibernate.annotations.LazyToOneOption.NO_PROXY)	
	private basededatos.Contenido tiene_fPerfil;
	
	@ManyToMany(targetEntity=basededatos.Tweet.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinTable(name="Tweet_Usuario", joinColumns={ @JoinColumn(name="UsuarioAutenticadoId_autenticado") }, inverseJoinColumns={ @JoinColumn(name="TweetPublicacionId_publicacion") })	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_hace_retweet_de = new java.util.HashSet();
	
	@OneToMany(mappedBy="es_de", targetEntity=basededatos.Publicacion.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_publica = new java.util.HashSet();
	
	@ManyToMany(targetEntity=basededatos.Publicacion.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinTable(name="Publicacion_Usuario", joinColumns={ @JoinColumn(name="UsuarioAutenticadoId_autenticado") }, inverseJoinColumns={ @JoinColumn(name="PublicacionId_publicacion") })	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_da_me_gusta_a = new java.util.HashSet();
	
	@ManyToMany(targetEntity=basededatos.Usuario.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinTable(name="Usuario_Usuario", joinColumns={ @JoinColumn(name="UsuarioAutenticadoId_autenticado2") }, inverseJoinColumns={ @JoinColumn(name="UsuarioAutenticadoId_autenticado") })	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_seguido_por = new java.util.HashSet();
	
	@ManyToMany(targetEntity=basededatos.Usuario.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinTable(name="Usuario_Usuario2", joinColumns={ @JoinColumn(name="UsuarioAutenticadoId_autenticado2") }, inverseJoinColumns={ @JoinColumn(name="UsuarioAutenticadoId_autenticado") })	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_bloquea_a = new java.util.HashSet();
	
	@ManyToMany(targetEntity=basededatos.Tweet.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@JoinTable(name="Tweet_Usuario2", joinColumns={ @JoinColumn(name="UsuarioAutenticadoId_autenticado") }, inverseJoinColumns={ @JoinColumn(name="TweetPublicacionId_publicacion") })	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_mencionado_en = new java.util.HashSet();
	
	@ManyToMany(mappedBy="ORM_seguido_por", targetEntity=basededatos.Usuario.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_seguidor_de = new java.util.HashSet();
	
	@ManyToMany(mappedBy="ORM_bloquea_a", targetEntity=basededatos.Usuario.class)	
	@org.hibernate.annotations.Cascade({org.hibernate.annotations.CascadeType.SAVE_UPDATE, org.hibernate.annotations.CascadeType.LOCK})	
	@org.hibernate.annotations.LazyCollection(org.hibernate.annotations.LazyCollectionOption.TRUE)	
	private java.util.Set ORM_bloqueado_por = new java.util.HashSet();
	
	public void setNick(String value) {
		this.nick = value;
	}
	
	public String getNick() {
		return nick;
	}
	
	public void setNombre_usuario(String value) {
		this.nombre_usuario = value;
	}
	
	public String getNombre_usuario() {
		return nombre_usuario;
	}
	
	public void setFecha_registro(java.util.Date value) {
		this.fecha_registro = value;
	}
	
	public java.util.Date getFecha_registro() {
		return fecha_registro;
	}
	
	public void setDescripcion(String value) {
		this.descripcion = value;
	}
	
	public String getDescripcion() {
		return descripcion;
	}
	
	public void setTiempoBaneo(int value) {
		this.tiempoBaneo = value;
	}
	
	public int getTiempoBaneo() {
		return tiempoBaneo;
	}
	
	private void setORM_Hace_retweet_de(java.util.Set value) {
		this.ORM_hace_retweet_de = value;
	}
	
	private java.util.Set getORM_Hace_retweet_de() {
		return ORM_hace_retweet_de;
	}
	
	@Transient	
	public final basededatos.TweetSetCollection hace_retweet_de = new basededatos.TweetSetCollection(this, _ormAdapter, ORMConstants.KEY_USUARIO_HACE_RETWEET_DE, ORMConstants.KEY_TWEET_RETWEETEADO_POR, ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Publica(java.util.Set value) {
		this.ORM_publica = value;
	}
	
	private java.util.Set getORM_Publica() {
		return ORM_publica;
	}
	
	@Transient	
	public final basededatos.PublicacionSetCollection publica = new basededatos.PublicacionSetCollection(this, _ormAdapter, ORMConstants.KEY_USUARIO_PUBLICA, ORMConstants.KEY_PUBLICACION_ES_DE, ORMConstants.KEY_MUL_ONE_TO_MANY);
	
	private void setORM_Da_me_gusta_a(java.util.Set value) {
		this.ORM_da_me_gusta_a = value;
	}
	
	private java.util.Set getORM_Da_me_gusta_a() {
		return ORM_da_me_gusta_a;
	}
	
	@Transient	
	public final basededatos.PublicacionSetCollection da_me_gusta_a = new basededatos.PublicacionSetCollection(this, _ormAdapter, ORMConstants.KEY_USUARIO_DA_ME_GUSTA_A, ORMConstants.KEY_PUBLICACION_RECIBE_ME_GUSTA_DE, ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Seguido_por(java.util.Set value) {
		this.ORM_seguido_por = value;
	}
	
	private java.util.Set getORM_Seguido_por() {
		return ORM_seguido_por;
	}
	
	@Transient	
	public final basededatos.UsuarioSetCollection seguido_por = new basededatos.UsuarioSetCollection(this, _ormAdapter, ORMConstants.KEY_USUARIO_SEGUIDO_POR, ORMConstants.KEY_USUARIO_SEGUIDOR_DE, ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Bloquea_a(java.util.Set value) {
		this.ORM_bloquea_a = value;
	}
	
	private java.util.Set getORM_Bloquea_a() {
		return ORM_bloquea_a;
	}
	
	@Transient	
	public final basededatos.UsuarioSetCollection bloquea_a = new basededatos.UsuarioSetCollection(this, _ormAdapter, ORMConstants.KEY_USUARIO_BLOQUEA_A, ORMConstants.KEY_USUARIO_BLOQUEADO_POR, ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Mencionado_en(java.util.Set value) {
		this.ORM_mencionado_en = value;
	}
	
	private java.util.Set getORM_Mencionado_en() {
		return ORM_mencionado_en;
	}
	
	@Transient	
	public final basededatos.TweetSetCollection mencionado_en = new basededatos.TweetSetCollection(this, _ormAdapter, ORMConstants.KEY_USUARIO_MENCIONADO_EN, ORMConstants.KEY_TWEET_MENCIONA_A, ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	public void setTiene_fPerfil(basededatos.Contenido value) {
		if (this.tiene_fPerfil != value) {
			basededatos.Contenido ltiene_fPerfil = this.tiene_fPerfil;
			this.tiene_fPerfil = value;
			if (value != null) {
				tiene_fPerfil.setEs_p_de(this);
			}
			if (ltiene_fPerfil != null && ltiene_fPerfil.getEs_p_de() == this) {
				ltiene_fPerfil.setEs_p_de(null);
			}
		}
	}
	
	public basededatos.Contenido getTiene_fPerfil() {
		return tiene_fPerfil;
	}
	
	public void setTiene_fFondo(basededatos.Contenido value) {
		if (this.tiene_fFondo != value) {
			basededatos.Contenido ltiene_fFondo = this.tiene_fFondo;
			this.tiene_fFondo = value;
			if (value != null) {
				tiene_fFondo.setEs_f_de(this);
			}
			if (ltiene_fFondo != null && ltiene_fFondo.getEs_f_de() == this) {
				ltiene_fFondo.setEs_f_de(null);
			}
		}
	}
	
	public basededatos.Contenido getTiene_fFondo() {
		return tiene_fFondo;
	}
	
	private void setORM_Seguidor_de(java.util.Set value) {
		this.ORM_seguidor_de = value;
	}
	
	private java.util.Set getORM_Seguidor_de() {
		return ORM_seguidor_de;
	}
	
	@Transient	
	public final basededatos.UsuarioSetCollection seguidor_de = new basededatos.UsuarioSetCollection(this, _ormAdapter, ORMConstants.KEY_USUARIO_SEGUIDOR_DE, ORMConstants.KEY_USUARIO_SEGUIDO_POR, ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	private void setORM_Bloqueado_por(java.util.Set value) {
		this.ORM_bloqueado_por = value;
	}
	
	private java.util.Set getORM_Bloqueado_por() {
		return ORM_bloqueado_por;
	}
	
	@Transient	
	public final basededatos.UsuarioSetCollection bloqueado_por = new basededatos.UsuarioSetCollection(this, _ormAdapter, ORMConstants.KEY_USUARIO_BLOQUEADO_POR, ORMConstants.KEY_USUARIO_BLOQUEA_A, ORMConstants.KEY_MUL_MANY_TO_MANY);
	
	public String toString() {
		return super.toString();
	}
	
}
