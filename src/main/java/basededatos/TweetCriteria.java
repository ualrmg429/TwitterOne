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

public class TweetCriteria extends AbstractORMCriteria {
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
	
	public TweetCriteria(Criteria criteria) {
		super(criteria);
		id_publicacion = new IntegerExpression("id_publicacion", this);
		es_deId = new IntegerExpression("es_de.", this);
		es_de = new AssociationExpression("es_de", this);
		fecha_publicacion = new DateExpression("fecha_publicacion", this);
		texto = new StringExpression("texto", this);
		contiene = new CollectionExpression("ORM_contiene", this);
		recibe_me_gusta_de = new CollectionExpression("ORM_recibe_me_gusta_de", this);
		retweeteadoId = new IntegerExpression("retweeteado.", this);
		retweeteado = new AssociationExpression("retweeteado", this);
		recibido = new CollectionExpression("ORM_recibido", this);
		etiqueta = new CollectionExpression("ORM_etiqueta", this);
		retweeteado_por = new CollectionExpression("ORM_retweeteado_por", this);
		menciona_a = new CollectionExpression("ORM_menciona_a", this);
		retweet_de = new CollectionExpression("ORM_retweet_de", this);
	}
	
	public TweetCriteria(PersistentSession session) {
		this(session.createCriteria(Tweet.class));
	}
	
	public TweetCriteria() throws PersistentException {
		this(ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession());
	}
	
	public TweetCriteria createRetweeteadoCriteria() {
		return new TweetCriteria(createCriteria("retweeteado"));
	}
	
	public ComentarioCriteria createRecibidoCriteria() {
		return new ComentarioCriteria(createCriteria("ORM_recibido"));
	}
	
	public HashtagCriteria createEtiquetaCriteria() {
		return new HashtagCriteria(createCriteria("ORM_etiqueta"));
	}
	
	public UsuarioCriteria createRetweeteado_porCriteria() {
		return new UsuarioCriteria(createCriteria("ORM_retweeteado_por"));
	}
	
	public UsuarioCriteria createMenciona_aCriteria() {
		return new UsuarioCriteria(createCriteria("ORM_menciona_a"));
	}
	
	public TweetCriteria createRetweet_deCriteria() {
		return new TweetCriteria(createCriteria("ORM_retweet_de"));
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
	
	public Tweet uniqueTweet() {
		return (Tweet) super.uniqueResult();
	}
	
	public Tweet[] listTweet() {
		java.util.List list = super.list();
		return (Tweet[]) list.toArray(new Tweet[list.size()]);
	}
}

