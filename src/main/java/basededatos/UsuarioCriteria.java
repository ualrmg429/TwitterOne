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

import org.hibernate.Criteria;
import org.orm.PersistentException;
import org.orm.PersistentSession;
import org.orm.criteria.*;

public class UsuarioCriteria extends AbstractORMCriteria {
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
	
	public UsuarioCriteria(Criteria criteria) {
		super(criteria);
		id_autenticado = new IntegerExpression("id_autenticado", this);
		contrasena = new StringExpression("contrasena", this);
		correo = new StringExpression("correo", this);
		nick = new StringExpression("nick", this);
		nombre_usuario = new StringExpression("nombre_usuario", this);
		fecha_registro = new DateExpression("fecha_registro", this);
		descripcion = new StringExpression("descripcion", this);
		tiempoBaneo = new IntegerExpression("tiempoBaneo", this);
		tiene_fFondoId = new IntegerExpression("tiene_fFondo.id_contenido", this);
		tiene_fFondo = new AssociationExpression("tiene_fFondo", this);
		tiene_fPerfilId = new IntegerExpression("tiene_fPerfil.id_contenido", this);
		tiene_fPerfil = new AssociationExpression("tiene_fPerfil", this);
		hace_retweet_de = new CollectionExpression("ORM_hace_retweet_de", this);
		publica = new CollectionExpression("ORM_publica", this);
		da_me_gusta_a = new CollectionExpression("ORM_da_me_gusta_a", this);
		seguido_por = new CollectionExpression("ORM_seguido_por", this);
		bloquea_a = new CollectionExpression("ORM_bloquea_a", this);
		mencionado_en = new CollectionExpression("ORM_mencionado_en", this);
		seguidor_de = new CollectionExpression("ORM_seguidor_de", this);
		bloqueado_por = new CollectionExpression("ORM_bloqueado_por", this);
	}
	
	public UsuarioCriteria(PersistentSession session) {
		this(session.createCriteria(Usuario.class));
	}
	
	public UsuarioCriteria() throws PersistentException {
		this(ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession());
	}
	
	public ContenidoCriteria createTiene_fFondoCriteria() {
		return new ContenidoCriteria(createCriteria("tiene_fFondo"));
	}
	
	public ContenidoCriteria createTiene_fPerfilCriteria() {
		return new ContenidoCriteria(createCriteria("tiene_fPerfil"));
	}
	
	public TweetCriteria createHace_retweet_deCriteria() {
		return new TweetCriteria(createCriteria("ORM_hace_retweet_de"));
	}
	
	public PublicacionCriteria createPublicaCriteria() {
		return new PublicacionCriteria(createCriteria("ORM_publica"));
	}
	
	public PublicacionCriteria createDa_me_gusta_aCriteria() {
		return new PublicacionCriteria(createCriteria("ORM_da_me_gusta_a"));
	}
	
	public UsuarioCriteria createSeguido_porCriteria() {
		return new UsuarioCriteria(createCriteria("ORM_seguido_por"));
	}
	
	public UsuarioCriteria createBloquea_aCriteria() {
		return new UsuarioCriteria(createCriteria("ORM_bloquea_a"));
	}
	
	public TweetCriteria createMencionado_enCriteria() {
		return new TweetCriteria(createCriteria("ORM_mencionado_en"));
	}
	
	public UsuarioCriteria createSeguidor_deCriteria() {
		return new UsuarioCriteria(createCriteria("ORM_seguidor_de"));
	}
	
	public UsuarioCriteria createBloqueado_porCriteria() {
		return new UsuarioCriteria(createCriteria("ORM_bloqueado_por"));
	}
	
	public Usuario uniqueUsuario() {
		return (Usuario) super.uniqueResult();
	}
	
	public Usuario[] listUsuario() {
		java.util.List list = super.list();
		return (Usuario[]) list.toArray(new Usuario[list.size()]);
	}
}

