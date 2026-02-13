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

public class ComentarioCriteria extends AbstractORMCriteria {
	public final IntegerExpression id_publicacion;
	public final IntegerExpression es_deId;
	public final AssociationExpression es_de;
	public final DateExpression fecha_publicacion;
	public final StringExpression texto;
	public final CollectionExpression contiene;
	public final CollectionExpression recibe_me_gusta_de;
	public final IntegerExpression comentado_enId;
	public final AssociationExpression comentado_en;
	
	public ComentarioCriteria(Criteria criteria) {
		super(criteria);
		id_publicacion = new IntegerExpression("id_publicacion", this);
		es_deId = new IntegerExpression("es_de.", this);
		es_de = new AssociationExpression("es_de", this);
		fecha_publicacion = new DateExpression("fecha_publicacion", this);
		texto = new StringExpression("texto", this);
		contiene = new CollectionExpression("ORM_contiene", this);
		recibe_me_gusta_de = new CollectionExpression("ORM_recibe_me_gusta_de", this);
		comentado_enId = new IntegerExpression("comentado_en.", this);
		comentado_en = new AssociationExpression("comentado_en", this);
	}
	
	public ComentarioCriteria(PersistentSession session) {
		this(session.createCriteria(Comentario.class));
	}
	
	public ComentarioCriteria() throws PersistentException {
		this(ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession());
	}
	
	public TweetCriteria createComentado_enCriteria() {
		return new TweetCriteria(createCriteria("comentado_en"));
	}
	
	public UsuarioCriteria createEs_deCriteria() {
		return new UsuarioCriteria(createCriteria("es_de"));
	}
	
	public ContenidoCriteria createContieneCriteria() {
		return new ContenidoCriteria(createCriteria("ORM_contiene"));
	}
	
	public UsuarioCriteria createRecibe_me_gusta_deCriteria() {
		return new UsuarioCriteria(createCriteria("ORM_recibe_me_gusta_de"));
	}
	
	public Comentario uniqueComentario() {
		return (Comentario) super.uniqueResult();
	}
	
	public Comentario[] listComentario() {
		java.util.List list = super.list();
		return (Comentario[]) list.toArray(new Comentario[list.size()]);
	}
}

