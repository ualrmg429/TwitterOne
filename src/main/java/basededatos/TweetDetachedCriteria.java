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

public class TweetDetachedCriteria extends AbstractORMDetachedCriteria {
	public final IntegerExpression id_publicacion;
	public final IntegerExpression es_deId;
	public final AssociationExpression es_de;
	public final DateExpression fecha_publicacion;
	public final StringExpression texto;
	public final CollectionExpression contiene;
	public final CollectionExpression recibe_me_gusta_de;
	public final IntegerExpression retweeteadoId;
	public final AssociationExpression retweeteado;
	public final CollectionExpression recibido;
	public final CollectionExpression etiqueta;
	public final CollectionExpression retweeteado_por;
	public final CollectionExpression menciona_a;
	public final CollectionExpression retweet_de;
	
	public TweetDetachedCriteria() {
		super(basededatos.Tweet.class, basededatos.TweetCriteria.class);
		id_publicacion = new IntegerExpression("id_publicacion", this.getDetachedCriteria());
		es_deId = new IntegerExpression("es_de.", this.getDetachedCriteria());
		es_de = new AssociationExpression("es_de", this.getDetachedCriteria());
		fecha_publicacion = new DateExpression("fecha_publicacion", this.getDetachedCriteria());
		texto = new StringExpression("texto", this.getDetachedCriteria());
		contiene = new CollectionExpression("ORM_contiene", this.getDetachedCriteria());
		recibe_me_gusta_de = new CollectionExpression("ORM_recibe_me_gusta_de", this.getDetachedCriteria());
		retweeteadoId = new IntegerExpression("retweeteado.", this.getDetachedCriteria());
		retweeteado = new AssociationExpression("retweeteado", this.getDetachedCriteria());
		recibido = new CollectionExpression("ORM_recibido", this.getDetachedCriteria());
		etiqueta = new CollectionExpression("ORM_etiqueta", this.getDetachedCriteria());
		retweeteado_por = new CollectionExpression("ORM_retweeteado_por", this.getDetachedCriteria());
		menciona_a = new CollectionExpression("ORM_menciona_a", this.getDetachedCriteria());
		retweet_de = new CollectionExpression("ORM_retweet_de", this.getDetachedCriteria());
	}
	
	public TweetDetachedCriteria(DetachedCriteria aDetachedCriteria) {
		super(aDetachedCriteria, basededatos.TweetCriteria.class);
		id_publicacion = new IntegerExpression("id_publicacion", this.getDetachedCriteria());
		es_deId = new IntegerExpression("es_de.", this.getDetachedCriteria());
		es_de = new AssociationExpression("es_de", this.getDetachedCriteria());
		fecha_publicacion = new DateExpression("fecha_publicacion", this.getDetachedCriteria());
		texto = new StringExpression("texto", this.getDetachedCriteria());
		contiene = new CollectionExpression("ORM_contiene", this.getDetachedCriteria());
		recibe_me_gusta_de = new CollectionExpression("ORM_recibe_me_gusta_de", this.getDetachedCriteria());
		retweeteadoId = new IntegerExpression("retweeteado.", this.getDetachedCriteria());
		retweeteado = new AssociationExpression("retweeteado", this.getDetachedCriteria());
		recibido = new CollectionExpression("ORM_recibido", this.getDetachedCriteria());
		etiqueta = new CollectionExpression("ORM_etiqueta", this.getDetachedCriteria());
		retweeteado_por = new CollectionExpression("ORM_retweeteado_por", this.getDetachedCriteria());
		menciona_a = new CollectionExpression("ORM_menciona_a", this.getDetachedCriteria());
		retweet_de = new CollectionExpression("ORM_retweet_de", this.getDetachedCriteria());
	}
	
	public TweetDetachedCriteria createRetweeteadoCriteria() {
		return new TweetDetachedCriteria(createCriteria("retweeteado"));
	}
	
	public ComentarioDetachedCriteria createRecibidoCriteria() {
		return new ComentarioDetachedCriteria(createCriteria("ORM_recibido"));
	}
	
	public HashtagDetachedCriteria createEtiquetaCriteria() {
		return new HashtagDetachedCriteria(createCriteria("ORM_etiqueta"));
	}
	
	public UsuarioDetachedCriteria createRetweeteado_porCriteria() {
		return new UsuarioDetachedCriteria(createCriteria("ORM_retweeteado_por"));
	}
	
	public UsuarioDetachedCriteria createMenciona_aCriteria() {
		return new UsuarioDetachedCriteria(createCriteria("ORM_menciona_a"));
	}
	
	public TweetDetachedCriteria createRetweet_deCriteria() {
		return new TweetDetachedCriteria(createCriteria("ORM_retweet_de"));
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
	
	public Tweet uniqueTweet(PersistentSession session) {
		return (Tweet) super.createExecutableCriteria(session).uniqueResult();
	}
	
	public Tweet[] listTweet(PersistentSession session) {
		List list = super.createExecutableCriteria(session).list();
		return (Tweet[]) list.toArray(new Tweet[list.size()]);
	}
}

