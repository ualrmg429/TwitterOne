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

public class UsuarioDAO {
	public static Usuario loadUsuarioByORMID(int id_autenticado) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return loadUsuarioByORMID(session, id_autenticado);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario getUsuarioByORMID(int id_autenticado) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return getUsuarioByORMID(session, id_autenticado);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario loadUsuarioByORMID(int id_autenticado, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return loadUsuarioByORMID(session, id_autenticado, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario getUsuarioByORMID(int id_autenticado, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return getUsuarioByORMID(session, id_autenticado, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario loadUsuarioByORMID(PersistentSession session, int id_autenticado) throws PersistentException {
		try {
			return (Usuario) session.load(basededatos.Usuario.class, Integer.valueOf(id_autenticado));
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario getUsuarioByORMID(PersistentSession session, int id_autenticado) throws PersistentException {
		try {
			return (Usuario) session.get(basededatos.Usuario.class, Integer.valueOf(id_autenticado));
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario loadUsuarioByORMID(PersistentSession session, int id_autenticado, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			return (Usuario) session.load(basededatos.Usuario.class, Integer.valueOf(id_autenticado), lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario getUsuarioByORMID(PersistentSession session, int id_autenticado, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			return (Usuario) session.get(basededatos.Usuario.class, Integer.valueOf(id_autenticado), lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryUsuario(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return queryUsuario(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryUsuario(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return queryUsuario(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario[] listUsuarioByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return listUsuarioByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario[] listUsuarioByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return listUsuarioByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryUsuario(PersistentSession session, String condition, String orderBy) throws PersistentException {
		StringBuffer sb = new StringBuffer("From basededatos.Usuario as Usuario");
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
	
	public static List queryUsuario(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		StringBuffer sb = new StringBuffer("From basededatos.Usuario as Usuario");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			query.setLockMode("Usuario", lockMode);
			return query.list();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario[] listUsuarioByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		try {
			List list = queryUsuario(session, condition, orderBy);
			return (Usuario[]) list.toArray(new Usuario[list.size()]);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario[] listUsuarioByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			List list = queryUsuario(session, condition, orderBy, lockMode);
			return (Usuario[]) list.toArray(new Usuario[list.size()]);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario loadUsuarioByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return loadUsuarioByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario loadUsuarioByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return loadUsuarioByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario loadUsuarioByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		Usuario[] usuarios = listUsuarioByQuery(session, condition, orderBy);
		if (usuarios != null && usuarios.length > 0)
			return usuarios[0];
		else
			return null;
	}
	
	public static Usuario loadUsuarioByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		Usuario[] usuarios = listUsuarioByQuery(session, condition, orderBy, lockMode);
		if (usuarios != null && usuarios.length > 0)
			return usuarios[0];
		else
			return null;
	}
	
	public static java.util.Iterator iterateUsuarioByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return iterateUsuarioByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateUsuarioByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return iterateUsuarioByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateUsuarioByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		StringBuffer sb = new StringBuffer("From basededatos.Usuario as Usuario");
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
	
	public static java.util.Iterator iterateUsuarioByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		StringBuffer sb = new StringBuffer("From basededatos.Usuario as Usuario");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			query.setLockMode("Usuario", lockMode);
			return query.iterate();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario createUsuario() {
		return new basededatos.Usuario();
	}
	
	public static boolean save(basededatos.Usuario usuario) throws PersistentException {
		try {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().saveObject(usuario);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean delete(basededatos.Usuario usuario) throws PersistentException {
		try {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().deleteObject(usuario);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean deleteAndDissociate(basededatos.Usuario usuario)throws PersistentException {
		try {
			if (usuario.getTiene_fFondo() != null) {
				usuario.getTiene_fFondo().setEs_f_de(null);
			}
			
			if (usuario.getTiene_fPerfil() != null) {
				usuario.getTiene_fPerfil().setEs_p_de(null);
			}
			
			basededatos.Tweet[] lHace_retweet_des = usuario.hace_retweet_de.toArray();
			for(int i = 0; i < lHace_retweet_des.length; i++) {
				lHace_retweet_des[i].retweeteado_por.remove(usuario);
			}
			basededatos.Publicacion[] lPublicas = usuario.publica.toArray();
			for(int i = 0; i < lPublicas.length; i++) {
				lPublicas[i].setEs_de(null);
				PublicacionDAO.deleteAndDissociate(lPublicas[i]);
			}
			basededatos.Publicacion[] lDa_me_gusta_as = usuario.da_me_gusta_a.toArray();
			for(int i = 0; i < lDa_me_gusta_as.length; i++) {
				lDa_me_gusta_as[i].recibe_me_gusta_de.remove(usuario);
			}
			basededatos.Usuario[] lSeguido_pors = usuario.seguido_por.toArray();
			for(int i = 0; i < lSeguido_pors.length; i++) {
				lSeguido_pors[i].seguidor_de.remove(usuario);
			}
			basededatos.Usuario[] lBloquea_as = usuario.bloquea_a.toArray();
			for(int i = 0; i < lBloquea_as.length; i++) {
				lBloquea_as[i].bloqueado_por.remove(usuario);
			}
			basededatos.Tweet[] lMencionado_ens = usuario.mencionado_en.toArray();
			for(int i = 0; i < lMencionado_ens.length; i++) {
				lMencionado_ens[i].menciona_a.remove(usuario);
			}
//			basededatos.Contenido[] lTienes = usuario.tien
//			for(int i = 0; i < lTienes.length; i++) {
//				lTienes[i].setVincula_con(null);
//				ContenidoDAO.deleteAndDissociate(lTienes[i]);
//			}
			basededatos.Usuario[] lSeguidor_des = usuario.seguidor_de.toArray();
			for(int i = 0; i < lSeguidor_des.length; i++) {
				lSeguidor_des[i].seguido_por.remove(usuario);
			}
			basededatos.Usuario[] lBloqueado_pors = usuario.bloqueado_por.toArray();
			for(int i = 0; i < lBloqueado_pors.length; i++) {
				lBloqueado_pors[i].bloquea_a.remove(usuario);
			}
			return delete(usuario);
		}
		catch(Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean deleteAndDissociate(basededatos.Usuario usuario, org.orm.PersistentSession session)throws PersistentException {
		try {
			if (usuario.getTiene_fFondo() != null) {
				usuario.getTiene_fFondo().setEs_f_de(null);
			}
			
			if (usuario.getTiene_fPerfil() != null) {
				usuario.getTiene_fPerfil().setEs_p_de(null);
			}
			
			basededatos.Tweet[] lHace_retweet_des = usuario.hace_retweet_de.toArray();
			for(int i = 0; i < lHace_retweet_des.length; i++) {
				lHace_retweet_des[i].retweeteado_por.remove(usuario);
			}
			basededatos.Publicacion[] lPublicas = usuario.publica.toArray();
			for(int i = 0; i < lPublicas.length; i++) {
				lPublicas[i].setEs_de(null);
			}
			basededatos.Publicacion[] lDa_me_gusta_as = usuario.da_me_gusta_a.toArray();
			for(int i = 0; i < lDa_me_gusta_as.length; i++) {
				lDa_me_gusta_as[i].recibe_me_gusta_de.remove(usuario);
			}
			basededatos.Usuario[] lSeguido_pors = usuario.seguido_por.toArray();
			for(int i = 0; i < lSeguido_pors.length; i++) {
				lSeguido_pors[i].seguidor_de.remove(usuario);
			}
			basededatos.Usuario[] lBloquea_as = usuario.bloquea_a.toArray();
			for(int i = 0; i < lBloquea_as.length; i++) {
				lBloquea_as[i].bloqueado_por.remove(usuario);
			}
			basededatos.Tweet[] lMencionado_ens = usuario.mencionado_en.toArray();
			for(int i = 0; i < lMencionado_ens.length; i++) {
				lMencionado_ens[i].menciona_a.remove(usuario);
			}
			basededatos.Usuario[] lSeguidor_des = usuario.seguidor_de.toArray();
			for(int i = 0; i < lSeguidor_des.length; i++) {
				lSeguidor_des[i].seguido_por.remove(usuario);
			}
			basededatos.Usuario[] lBloqueado_pors = usuario.bloqueado_por.toArray();
			for(int i = 0; i < lBloqueado_pors.length; i++) {
				lBloqueado_pors[i].bloquea_a.remove(usuario);
			}
			try {
				session.delete(usuario);
				return true;
			} catch (Exception e) {
				return false;
			}
		}
		catch(Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean refresh(basededatos.Usuario usuario) throws PersistentException {
		try {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().refresh(usuario);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean evict(basededatos.Usuario usuario) throws PersistentException {
		try {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().evict(usuario);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Usuario loadUsuarioByCriteria(UsuarioCriteria usuarioCriteria) {
		Usuario[] usuarios = listUsuarioByCriteria(usuarioCriteria);
		if(usuarios == null || usuarios.length == 0) {
			return null;
		}
		return usuarios[0];
	}
	
	public static Usuario[] listUsuarioByCriteria(UsuarioCriteria usuarioCriteria) {
		return usuarioCriteria.listUsuario();
	}
}
