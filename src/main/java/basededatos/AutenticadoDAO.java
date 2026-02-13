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

import org.orm.*;
import org.hibernate.Query;
import org.hibernate.LockMode;
import java.util.List;

public class AutenticadoDAO {
	public static Autenticado loadAutenticadoByORMID(int id_autenticado) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return loadAutenticadoByORMID(session, id_autenticado);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado getAutenticadoByORMID(int id_autenticado) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return getAutenticadoByORMID(session, id_autenticado);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado loadAutenticadoByORMID(int id_autenticado, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return loadAutenticadoByORMID(session, id_autenticado, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado getAutenticadoByORMID(int id_autenticado, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return getAutenticadoByORMID(session, id_autenticado, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado loadAutenticadoByORMID(PersistentSession session, int id_autenticado) throws PersistentException {
		try {
			return (Autenticado) session.load(basededatos.Autenticado.class, Integer.valueOf(id_autenticado));
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado getAutenticadoByORMID(PersistentSession session, int id_autenticado) throws PersistentException {
		try {
			return (Autenticado) session.get(basededatos.Autenticado.class, Integer.valueOf(id_autenticado));
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado loadAutenticadoByORMID(PersistentSession session, int id_autenticado, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			return (Autenticado) session.load(basededatos.Autenticado.class, Integer.valueOf(id_autenticado), lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado getAutenticadoByORMID(PersistentSession session, int id_autenticado, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			return (Autenticado) session.get(basededatos.Autenticado.class, Integer.valueOf(id_autenticado), lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryAutenticado(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return queryAutenticado(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryAutenticado(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return queryAutenticado(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado[] listAutenticadoByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return listAutenticadoByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado[] listAutenticadoByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return listAutenticadoByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryAutenticado(PersistentSession session, String condition, String orderBy) throws PersistentException {
		StringBuffer sb = new StringBuffer("From basededatos.Autenticado as Autenticado");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			return query.list();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryAutenticado(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		StringBuffer sb = new StringBuffer("From basededatos.Autenticado as Autenticado");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			query.setLockMode("Autenticado", lockMode);
			return query.list();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado[] listAutenticadoByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		try {
			List list = queryAutenticado(session, condition, orderBy);
			return (Autenticado[]) list.toArray(new Autenticado[list.size()]);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado[] listAutenticadoByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			List list = queryAutenticado(session, condition, orderBy, lockMode);
			return (Autenticado[]) list.toArray(new Autenticado[list.size()]);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado loadAutenticadoByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return loadAutenticadoByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado loadAutenticadoByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return loadAutenticadoByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado loadAutenticadoByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		Autenticado[] autenticados = listAutenticadoByQuery(session, condition, orderBy);
		if (autenticados != null && autenticados.length > 0)
			return autenticados[0];
		else
			return null;
	}
	
	public static Autenticado loadAutenticadoByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		Autenticado[] autenticados = listAutenticadoByQuery(session, condition, orderBy, lockMode);
		if (autenticados != null && autenticados.length > 0)
			return autenticados[0];
		else
			return null;
	}
	
	public static java.util.Iterator iterateAutenticadoByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return iterateAutenticadoByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateAutenticadoByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return iterateAutenticadoByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateAutenticadoByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		StringBuffer sb = new StringBuffer("From basededatos.Autenticado as Autenticado");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			return query.iterate();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateAutenticadoByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		StringBuffer sb = new StringBuffer("From basededatos.Autenticado as Autenticado");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			query.setLockMode("Autenticado", lockMode);
			return query.iterate();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado createAutenticado() {
		return new basededatos.Autenticado();
	}
	
	public static boolean save(basededatos.Autenticado autenticado) throws PersistentException {
		try {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().saveObject(autenticado);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean delete(basededatos.Autenticado autenticado) throws PersistentException {
		try {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().deleteObject(autenticado);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean refresh(basededatos.Autenticado autenticado) throws PersistentException {
		try {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().refresh(autenticado);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean evict(basededatos.Autenticado autenticado) throws PersistentException {
		try {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().evict(autenticado);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Autenticado loadAutenticadoByCriteria(AutenticadoCriteria autenticadoCriteria) {
		Autenticado[] autenticados = listAutenticadoByCriteria(autenticadoCriteria);
		if(autenticados == null || autenticados.length == 0) {
			return null;
		}
		return autenticados[0];
	}
	
	public static Autenticado[] listAutenticadoByCriteria(AutenticadoCriteria autenticadoCriteria) {
		return autenticadoCriteria.listAutenticado();
	}
}
