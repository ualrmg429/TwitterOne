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

public class AutenticadoDetachedCriteria extends AbstractORMDetachedCriteria {
	public final IntegerExpression id_autenticado;
	public final StringExpression contrasena;
	public final StringExpression correo;
	
	public AutenticadoDetachedCriteria() {
		super(basededatos.Autenticado.class, basededatos.AutenticadoCriteria.class);
		id_autenticado = new IntegerExpression("id_autenticado", this.getDetachedCriteria());
		contrasena = new StringExpression("contrasena", this.getDetachedCriteria());
		correo = new StringExpression("correo", this.getDetachedCriteria());
	}
	
	public AutenticadoDetachedCriteria(DetachedCriteria aDetachedCriteria) {
		super(aDetachedCriteria, basededatos.AutenticadoCriteria.class);
		id_autenticado = new IntegerExpression("id_autenticado", this.getDetachedCriteria());
		contrasena = new StringExpression("contrasena", this.getDetachedCriteria());
		correo = new StringExpression("correo", this.getDetachedCriteria());
	}
	
	public Autenticado uniqueAutenticado(PersistentSession session) {
		return (Autenticado) super.createExecutableCriteria(session).uniqueResult();
	}
	
	public Autenticado[] listAutenticado(PersistentSession session) {
		List list = super.createExecutableCriteria(session).list();
		return (Autenticado[]) list.toArray(new Autenticado[list.size()]);
	}
}

