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

public class ContenidoDetachedCriteria extends AbstractORMDetachedCriteria {
	public final IntegerExpression id_contenido;
	public final IntegerExpression publicado_enId;
	public final AssociationExpression publicado_en;
	public final StringExpression url;
	public final StringExpression tipo;
	public final IntegerExpression es_p_deId;
	public final AssociationExpression es_p_de;
	public final IntegerExpression es_f_deId;
	public final AssociationExpression es_f_de;
	
	public ContenidoDetachedCriteria() {
		super(basededatos.Contenido.class, basededatos.ContenidoCriteria.class);
		id_contenido = new IntegerExpression("id_contenido", this.getDetachedCriteria());
		publicado_enId = new IntegerExpression("publicado_en.id_publicacion", this.getDetachedCriteria());
		publicado_en = new AssociationExpression("publicado_en", this.getDetachedCriteria());
		url = new StringExpression("url", this.getDetachedCriteria());
		tipo = new StringExpression("tipo", this.getDetachedCriteria());
		es_p_deId = new IntegerExpression("es_p_de.id_contenido", this.getDetachedCriteria());
		es_p_de = new AssociationExpression("es_p_de", this.getDetachedCriteria());
		es_f_deId = new IntegerExpression("es_f_de.id_contenido", this.getDetachedCriteria());
		es_f_de = new AssociationExpression("es_f_de", this.getDetachedCriteria());
	}
	
	public ContenidoDetachedCriteria(DetachedCriteria aDetachedCriteria) {
		super(aDetachedCriteria, basededatos.ContenidoCriteria.class);
		id_contenido = new IntegerExpression("id_contenido", this.getDetachedCriteria());
		publicado_enId = new IntegerExpression("publicado_en.id_publicacion", this.getDetachedCriteria());
		publicado_en = new AssociationExpression("publicado_en", this.getDetachedCriteria());
		url = new StringExpression("url", this.getDetachedCriteria());
		tipo = new StringExpression("tipo", this.getDetachedCriteria());
		es_p_deId = new IntegerExpression("es_p_de.id_contenido", this.getDetachedCriteria());
		es_p_de = new AssociationExpression("es_p_de", this.getDetachedCriteria());
		es_f_deId = new IntegerExpression("es_f_de.id_contenido", this.getDetachedCriteria());
		es_f_de = new AssociationExpression("es_f_de", this.getDetachedCriteria());
	}
	
	public PublicacionDetachedCriteria createPublicado_enCriteria() {
		return new PublicacionDetachedCriteria(createCriteria("publicado_en"));
	}
	
	public UsuarioDetachedCriteria createEs_p_deCriteria() {
		return new UsuarioDetachedCriteria(createCriteria("es_p_de"));
	}
	
	public UsuarioDetachedCriteria createEs_f_deCriteria() {
		return new UsuarioDetachedCriteria(createCriteria("es_f_de"));
	}
	
	public Contenido uniqueContenido(PersistentSession session) {
		return (Contenido) super.createExecutableCriteria(session).uniqueResult();
	}
	
	public Contenido[] listContenido(PersistentSession session) {
		List list = super.createExecutableCriteria(session).list();
		return (Contenido[]) list.toArray(new Contenido[list.size()]);
	}
}

