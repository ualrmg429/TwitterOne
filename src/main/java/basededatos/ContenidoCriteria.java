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

public class ContenidoCriteria extends AbstractORMCriteria {
	public final IntegerExpression id_contenido;
	public final IntegerExpression publicado_enId;
	public final AssociationExpression publicado_en;
	public final StringExpression url;
	public final StringExpression tipo;
	public final IntegerExpression es_p_deId;
	public final AssociationExpression es_p_de;
	public final IntegerExpression es_f_deId;
	public final AssociationExpression es_f_de;
	
	public ContenidoCriteria(Criteria criteria) {
		super(criteria);
		id_contenido = new IntegerExpression("id_contenido", this);
		publicado_enId = new IntegerExpression("publicado_en.id_publicacion", this);
		publicado_en = new AssociationExpression("publicado_en", this);
		url = new StringExpression("url", this);
		tipo = new StringExpression("tipo", this);
		es_p_deId = new IntegerExpression("es_p_de.id_contenido", this);
		es_p_de = new AssociationExpression("es_p_de", this);
		es_f_deId = new IntegerExpression("es_f_de.id_contenido", this);
		es_f_de = new AssociationExpression("es_f_de", this);
	}
	
	public ContenidoCriteria(PersistentSession session) {
		this(session.createCriteria(Contenido.class));
	}
	
	public ContenidoCriteria() throws PersistentException {
		this(ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession());
	}
	
	public PublicacionCriteria createPublicado_enCriteria() {
		return new PublicacionCriteria(createCriteria("publicado_en"));
	}
	
	public UsuarioCriteria createEs_p_deCriteria() {
		return new UsuarioCriteria(createCriteria("es_p_de"));
	}
	
	public UsuarioCriteria createEs_f_deCriteria() {
		return new UsuarioCriteria(createCriteria("es_f_de"));
	}
	
	public Contenido uniqueContenido() {
		return (Contenido) super.uniqueResult();
	}
	
	public Contenido[] listContenido() {
		java.util.List list = super.list();
		return (Contenido[]) list.toArray(new Contenido[list.size()]);
	}
}

