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

public class ComentarioDetachedCriteria extends AbstractORMDetachedCriteria {
	public final IntegerExpression id_publicacion;
	public final IntegerExpression es_deId;
	public final AssociationExpression es_de;
	public final DateExpression fecha_publicacion;
	public final StringExpression texto;
	public final CollectionExpression contiene;
	public final CollectionExpression recibe_me_gusta_de;
	public final IntegerExpression comentado_enId;
	public final AssociationExpression comentado_en;
	
	public ComentarioDetachedCriteria() {
		super(basededatos.Comentario.class, basededatos.ComentarioCriteria.class);
		id_publicacion = new IntegerExpression("id_publicacion", this.getDetachedCriteria());
		es_deId = new IntegerExpression("es_de.", this.getDetachedCriteria());
		es_de = new AssociationExpression("es_de", this.getDetachedCriteria());
		fecha_publicacion = new DateExpression("fecha_publicacion", this.getDetachedCriteria());
		texto = new StringExpression("texto", this.getDetachedCriteria());
		contiene = new CollectionExpression("ORM_contiene", this.getDetachedCriteria());
		recibe_me_gusta_de = new CollectionExpression("ORM_recibe_me_gusta_de", this.getDetachedCriteria());
		comentado_enId = new IntegerExpression("comentado_en.", this.getDetachedCriteria());
		comentado_en = new AssociationExpression("comentado_en", this.getDetachedCriteria());
	}
	
	public ComentarioDetachedCriteria(DetachedCriteria aDetachedCriteria) {
		super(aDetachedCriteria, basededatos.ComentarioCriteria.class);
		id_publicacion = new IntegerExpression("id_publicacion", this.getDetachedCriteria());
		es_deId = new IntegerExpression("es_de.", this.getDetachedCriteria());
		es_de = new AssociationExpression("es_de", this.getDetachedCriteria());
		fecha_publicacion = new DateExpression("fecha_publicacion", this.getDetachedCriteria());
		texto = new StringExpression("texto", this.getDetachedCriteria());
		contiene = new CollectionExpression("ORM_contiene", this.getDetachedCriteria());
		recibe_me_gusta_de = new CollectionExpression("ORM_recibe_me_gusta_de", this.getDetachedCriteria());
		comentado_enId = new IntegerExpression("comentado_en.", this.getDetachedCriteria());
		comentado_en = new AssociationExpression("comentado_en", this.getDetachedCriteria());
	}
	
	public TweetDetachedCriteria createComentado_enCriteria() {
		return new TweetDetachedCriteria(createCriteria("comentado_en"));
	}
	
	public UsuarioDetachedCriteria createEs_deCriteria() {
		return new UsuarioDetachedCriteria(createCriteria("es_de"));
	}
	
	public ContenidoDetachedCriteria createContieneCriteria() {
		return new ContenidoDetachedCriteria(createCriteria("ORM_contiene"));
	}
	
	public UsuarioDetachedCriteria createRecibe_me_gusta_deCriteria() {
		return new UsuarioDetachedCriteria(createCriteria("ORM_recibe_me_gusta_de"));
	}
	
	public Comentario uniqueComentario(PersistentSession session) {
		return (Comentario) super.createExecutableCriteria(session).uniqueResult();
	}
	
	public Comentario[] listComentario(PersistentSession session) {
		List list = super.createExecutableCriteria(session).list();
		return (Comentario[]) list.toArray(new Comentario[list.size()]);
	}
}

