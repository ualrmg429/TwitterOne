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

import java.util.List;
import org.hibernate.criterion.DetachedCriteria;
import org.orm.PersistentSession;
import org.orm.criteria.*;

public class UsuarioDetachedCriteria extends AbstractORMDetachedCriteria {
	public final IntegerExpression id_autenticado;
	public final StringExpression contrasena;
	public final StringExpression correo;
	public final StringExpression nick;
	public final StringExpression nombre_usuario;
	public final DateExpression fecha_registro;
	public final StringExpression descripcion;
	public final IntegerExpression tiempoBaneo;
	public final IntegerExpression tiene_fFondoId;
	public final AssociationExpression tiene_fFondo;
	public final IntegerExpression tiene_fPerfilId;
	public final AssociationExpression tiene_fPerfil;
	public final CollectionExpression hace_retweet_de;
	public final CollectionExpression publica;
	public final CollectionExpression da_me_gusta_a;
	public final CollectionExpression seguido_por;
	public final CollectionExpression bloquea_a;
	public final CollectionExpression mencionado_en;
	public final CollectionExpression seguidor_de;
	public final CollectionExpression bloqueado_por;
	
	public UsuarioDetachedCriteria() {
		super(basededatos.Usuario.class, basededatos.UsuarioCriteria.class);
		id_autenticado = new IntegerExpression("id_autenticado", this.getDetachedCriteria());
		contrasena = new StringExpression("contrasena", this.getDetachedCriteria());
		correo = new StringExpression("correo", this.getDetachedCriteria());
		nick = new StringExpression("nick", this.getDetachedCriteria());
		nombre_usuario = new StringExpression("nombre_usuario", this.getDetachedCriteria());
		fecha_registro = new DateExpression("fecha_registro", this.getDetachedCriteria());
		descripcion = new StringExpression("descripcion", this.getDetachedCriteria());
		tiempoBaneo = new IntegerExpression("tiempoBaneo", this.getDetachedCriteria());
		tiene_fFondoId = new IntegerExpression("tiene_fFondo.id_contenido", this.getDetachedCriteria());
		tiene_fFondo = new AssociationExpression("tiene_fFondo", this.getDetachedCriteria());
		tiene_fPerfilId = new IntegerExpression("tiene_fPerfil.id_contenido", this.getDetachedCriteria());
		tiene_fPerfil = new AssociationExpression("tiene_fPerfil", this.getDetachedCriteria());
		hace_retweet_de = new CollectionExpression("ORM_hace_retweet_de", this.getDetachedCriteria());
		publica = new CollectionExpression("ORM_publica", this.getDetachedCriteria());
		da_me_gusta_a = new CollectionExpression("ORM_da_me_gusta_a", this.getDetachedCriteria());
		seguido_por = new CollectionExpression("ORM_seguido_por", this.getDetachedCriteria());
		bloquea_a = new CollectionExpression("ORM_bloquea_a", this.getDetachedCriteria());
		mencionado_en = new CollectionExpression("ORM_mencionado_en", this.getDetachedCriteria());
		seguidor_de = new CollectionExpression("ORM_seguidor_de", this.getDetachedCriteria());
		bloqueado_por = new CollectionExpression("ORM_bloqueado_por", this.getDetachedCriteria());
	}
	
	public UsuarioDetachedCriteria(DetachedCriteria aDetachedCriteria) {
		super(aDetachedCriteria, basededatos.UsuarioCriteria.class);
		id_autenticado = new IntegerExpression("id_autenticado", this.getDetachedCriteria());
		contrasena = new StringExpression("contrasena", this.getDetachedCriteria());
		correo = new StringExpression("correo", this.getDetachedCriteria());
		nick = new StringExpression("nick", this.getDetachedCriteria());
		nombre_usuario = new StringExpression("nombre_usuario", this.getDetachedCriteria());
		fecha_registro = new DateExpression("fecha_registro", this.getDetachedCriteria());
		descripcion = new StringExpression("descripcion", this.getDetachedCriteria());
		tiempoBaneo = new IntegerExpression("tiempoBaneo", this.getDetachedCriteria());
		tiene_fFondoId = new IntegerExpression("tiene_fFondo.id_contenido", this.getDetachedCriteria());
		tiene_fFondo = new AssociationExpression("tiene_fFondo", this.getDetachedCriteria());
		tiene_fPerfilId = new IntegerExpression("tiene_fPerfil.id_contenido", this.getDetachedCriteria());
		tiene_fPerfil = new AssociationExpression("tiene_fPerfil", this.getDetachedCriteria());
		hace_retweet_de = new CollectionExpression("ORM_hace_retweet_de", this.getDetachedCriteria());
		publica = new CollectionExpression("ORM_publica", this.getDetachedCriteria());
		da_me_gusta_a = new CollectionExpression("ORM_da_me_gusta_a", this.getDetachedCriteria());
		seguido_por = new CollectionExpression("ORM_seguido_por", this.getDetachedCriteria());
		bloquea_a = new CollectionExpression("ORM_bloquea_a", this.getDetachedCriteria());
		mencionado_en = new CollectionExpression("ORM_mencionado_en", this.getDetachedCriteria());
		seguidor_de = new CollectionExpression("ORM_seguidor_de", this.getDetachedCriteria());
		bloqueado_por = new CollectionExpression("ORM_bloqueado_por", this.getDetachedCriteria());
	}
	
	public ContenidoDetachedCriteria createTiene_fFondoCriteria() {
		return new ContenidoDetachedCriteria(createCriteria("tiene_fFondo"));
	}
	
	public ContenidoDetachedCriteria createTiene_fPerfilCriteria() {
		return new ContenidoDetachedCriteria(createCriteria("tiene_fPerfil"));
	}
	
	public TweetDetachedCriteria createHace_retweet_deCriteria() {
		return new TweetDetachedCriteria(createCriteria("ORM_hace_retweet_de"));
	}
	
	public PublicacionDetachedCriteria createPublicaCriteria() {
		return new PublicacionDetachedCriteria(createCriteria("ORM_publica"));
	}
	
	public PublicacionDetachedCriteria createDa_me_gusta_aCriteria() {
		return new PublicacionDetachedCriteria(createCriteria("ORM_da_me_gusta_a"));
	}
	
	public UsuarioDetachedCriteria createSeguido_porCriteria() {
		return new UsuarioDetachedCriteria(createCriteria("ORM_seguido_por"));
	}
	
	public UsuarioDetachedCriteria createBloquea_aCriteria() {
		return new UsuarioDetachedCriteria(createCriteria("ORM_bloquea_a"));
	}
	
	public TweetDetachedCriteria createMencionado_enCriteria() {
		return new TweetDetachedCriteria(createCriteria("ORM_mencionado_en"));
	}
	
	public UsuarioDetachedCriteria createSeguidor_deCriteria() {
		return new UsuarioDetachedCriteria(createCriteria("ORM_seguidor_de"));
	}
	
	public UsuarioDetachedCriteria createBloqueado_porCriteria() {
		return new UsuarioDetachedCriteria(createCriteria("ORM_bloqueado_por"));
	}
	
	public Usuario uniqueUsuario(PersistentSession session) {
		return (Usuario) super.createExecutableCriteria(session).uniqueResult();
	}
	
	public Usuario[] listUsuario(PersistentSession session) {
		List list = super.createExecutableCriteria(session).list();
		return (Usuario[]) list.toArray(new Usuario[list.size()]);
	}
}

