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

public class AutenticadoCriteria extends AbstractORMCriteria {
	public final IntegerExpression id_autenticado;
	public final StringExpression contrasena;
	public final StringExpression correo;
	
	public AutenticadoCriteria(Criteria criteria) {
		super(criteria);
		id_autenticado = new IntegerExpression("id_autenticado", this);
		contrasena = new StringExpression("contrasena", this);
		correo = new StringExpression("correo", this);
	}
	
	public AutenticadoCriteria(PersistentSession session) {
		this(session.createCriteria(Autenticado.class));
	}
	
	public AutenticadoCriteria() throws PersistentException {
		this(ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession());
	}
	
	public Autenticado uniqueAutenticado() {
		return (Autenticado) super.uniqueResult();
	}
	
	public Autenticado[] listAutenticado() {
		java.util.List list = super.list();
		return (Autenticado[]) list.toArray(new Autenticado[list.size()]);
	}
}

