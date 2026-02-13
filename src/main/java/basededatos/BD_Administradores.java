package basededatos;

import java.util.Vector;
import org.hibernate.Query;
import org.orm.PersistentException;

import org.orm.PersistentTransaction;

public class BD_Administradores {
	public BDPrincipal _bd_prin_adm;
	public java.util.Vector<Administrador> _contiene_administradores = new Vector<Administrador>();


	public Administrador login(String correo, String password) throws PersistentException {
	    PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
	    Administrador administrador = null;
	    try {
	        // Creamos la consulta usando HQL para buscar el administrador por nick y password
	        String hql = "FROM basededatos.Administrador WHERE correo = :correo AND contrasena = :password";
	        Query query = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().createQuery(hql);
	        query.setParameter("correo", correo);
	        query.setParameter("password", password);

	        administrador = (Administrador) query.uniqueResult();

	        t.commit();
	    } catch (Exception e) {
	        t.rollback();
	        e.printStackTrace();
	    } finally {
	    	ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	    }
	    return administrador;
	}

	public Administrador obtenerAdministradorPorId(int idAdministrador) throws PersistentException {
	    PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
	    Administrador administrador = null;
	    try {
	        administrador = AdministradorDAO.getAdministradorByORMID(idAdministrador);
	        t.commit();
	    } catch (Exception e) {
	        t.rollback();
	        e.printStackTrace();
	    } finally {
	    	ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	    }
	    return administrador;
	}
}