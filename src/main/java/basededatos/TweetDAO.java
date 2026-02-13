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

public class TweetDAO {
	public static Tweet loadTweetByORMID(int id_publicacion) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return loadTweetByORMID(session, id_publicacion);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet getTweetByORMID(int id_publicacion) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return getTweetByORMID(session, id_publicacion);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet loadTweetByORMID(int id_publicacion, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return loadTweetByORMID(session, id_publicacion, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet getTweetByORMID(int id_publicacion, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return getTweetByORMID(session, id_publicacion, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet loadTweetByORMID(PersistentSession session, int id_publicacion) throws PersistentException {
		try {
			return (Tweet) session.load(basededatos.Tweet.class, Integer.valueOf(id_publicacion));
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet getTweetByORMID(PersistentSession session, int id_publicacion) throws PersistentException {
		try {
			return (Tweet) session.get(basededatos.Tweet.class, Integer.valueOf(id_publicacion));
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet loadTweetByORMID(PersistentSession session, int id_publicacion, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			return (Tweet) session.load(basededatos.Tweet.class, Integer.valueOf(id_publicacion), lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet getTweetByORMID(PersistentSession session, int id_publicacion, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			return (Tweet) session.get(basededatos.Tweet.class, Integer.valueOf(id_publicacion), lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryTweet(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return queryTweet(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryTweet(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return queryTweet(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet[] listTweetByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return listTweetByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet[] listTweetByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return listTweetByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static List queryTweet(PersistentSession session, String condition, String orderBy) throws PersistentException {
		StringBuffer sb = new StringBuffer("From basededatos.Tweet as Tweet");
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
	
	public static List queryTweet(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		StringBuffer sb = new StringBuffer("From basededatos.Tweet as Tweet");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			query.setLockMode("Tweet", lockMode);
			return query.list();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet[] listTweetByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		try {
			List list = queryTweet(session, condition, orderBy);
			return (Tweet[]) list.toArray(new Tweet[list.size()]);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet[] listTweetByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			List list = queryTweet(session, condition, orderBy, lockMode);
			return (Tweet[]) list.toArray(new Tweet[list.size()]);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet loadTweetByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return loadTweetByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet loadTweetByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return loadTweetByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet loadTweetByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		Tweet[] tweets = listTweetByQuery(session, condition, orderBy);
		if (tweets != null && tweets.length > 0)
			return tweets[0];
		else
			return null;
	}
	
	public static Tweet loadTweetByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		Tweet[] tweets = listTweetByQuery(session, condition, orderBy, lockMode);
		if (tweets != null && tweets.length > 0)
			return tweets[0];
		else
			return null;
	}
	
	public static java.util.Iterator iterateTweetByQuery(String condition, String orderBy) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return iterateTweetByQuery(session, condition, orderBy);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateTweetByQuery(String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		try {
			PersistentSession session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
			return iterateTweetByQuery(session, condition, orderBy, lockMode);
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static java.util.Iterator iterateTweetByQuery(PersistentSession session, String condition, String orderBy) throws PersistentException {
		StringBuffer sb = new StringBuffer("From basededatos.Tweet as Tweet");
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
	
	public static java.util.Iterator iterateTweetByQuery(PersistentSession session, String condition, String orderBy, org.hibernate.LockMode lockMode) throws PersistentException {
		StringBuffer sb = new StringBuffer("From basededatos.Tweet as Tweet");
		if (condition != null)
			sb.append(" Where ").append(condition);
		if (orderBy != null)
			sb.append(" Order By ").append(orderBy);
		try {
			Query query = session.createQuery(sb.toString());
			query.setLockMode("Tweet", lockMode);
			return query.iterate();
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet createTweet() {
		return new basededatos.Tweet();
	}
	
	public static boolean save(basededatos.Tweet tweet) throws PersistentException {
		try {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().saveObject(tweet);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean delete(basededatos.Tweet tweet) throws PersistentException {
		try {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().deleteObject(tweet);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean deleteAndDissociate(basededatos.Tweet tweet)throws PersistentException {
		try {
			if (tweet.getRetweeteado() != null) {
				tweet.getRetweeteado().retweet_de.remove(tweet);
			}
			
			basededatos.Comentario[] lRecibidos = tweet.recibido.toArray();
			for(int i = 0; i < lRecibidos.length; i++) {
				lRecibidos[i].setComentado_en(null);
				ComentarioDAO.deleteAndDissociate(lRecibidos[i]);
			}
			basededatos.Hashtag[] lEtiquetas = tweet.etiqueta.toArray();
			for(int i = 0; i < lEtiquetas.length; i++) {
				lEtiquetas[i].tiene.remove(tweet);
			}
			basededatos.Usuario[] lRetweeteado_pors = tweet.retweeteado_por.toArray();
			for(int i = 0; i < lRetweeteado_pors.length; i++) {
				lRetweeteado_pors[i].hace_retweet_de.remove(tweet);
			}
			basededatos.Usuario[] lMenciona_as = tweet.menciona_a.toArray();
			for(int i = 0; i < lMenciona_as.length; i++) {
				lMenciona_as[i].mencionado_en.remove(tweet);
			}
			basededatos.Tweet[] lRetweet_des = tweet.retweet_de.toArray();
			for(int i = 0; i < lRetweet_des.length; i++) {
				lRetweet_des[i].setRetweeteado(null);			}
			if (tweet.getEs_de() != null) {
				tweet.getEs_de().publica.remove(tweet);
			}
			
			basededatos.Contenido[] lContienes = tweet.contiene.toArray();
			for(int i = 0; i < lContienes.length; i++) {
				lContienes[i].setPublicado_en(null);
				ContenidoDAO.deleteAndDissociate(lContienes[i]);
			}
			basededatos.Usuario[] lRecibe_me_gusta_des = tweet.recibe_me_gusta_de.toArray();
			for(int i = 0; i < lRecibe_me_gusta_des.length; i++) {
				lRecibe_me_gusta_des[i].da_me_gusta_a.remove(tweet);
			}
			return delete(tweet);
		}
		catch(Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean deleteAndDissociate(basededatos.Tweet tweet, org.orm.PersistentSession session)throws PersistentException {
		try {
			if (tweet.getRetweeteado() != null) {
				tweet.getRetweeteado().retweet_de.remove(tweet);
			}
			
			basededatos.Comentario[] lRecibidos = tweet.recibido.toArray();
			for(int i = 0; i < lRecibidos.length; i++) {
				lRecibidos[i].setComentado_en(null);
				ComentarioDAO.deleteAndDissociate(lRecibidos[i]);
			}
			basededatos.Hashtag[] lEtiquetas = tweet.etiqueta.toArray();
			for(int i = 0; i < lEtiquetas.length; i++) {
				lEtiquetas[i].tiene.remove(tweet);
			}
			basededatos.Usuario[] lRetweeteado_pors = tweet.retweeteado_por.toArray();
			for(int i = 0; i < lRetweeteado_pors.length; i++) {
				lRetweeteado_pors[i].hace_retweet_de.remove(tweet);
			}
			basededatos.Usuario[] lMenciona_as = tweet.menciona_a.toArray();
			for(int i = 0; i < lMenciona_as.length; i++) {
				lMenciona_as[i].mencionado_en.remove(tweet);
			}
			basededatos.Tweet[] lRetweet_des = tweet.retweet_de.toArray();
			for(int i = 0; i < lRetweet_des.length; i++) {
				lRetweet_des[i].setRetweeteado(null);
			}
			if (tweet.getEs_de() != null) {
				tweet.getEs_de().publica.remove(tweet);
			}
			
			basededatos.Contenido[] lContienes = tweet.contiene.toArray();
			for(int i = 0; i < lContienes.length; i++) {
				lContienes[i].setPublicado_en(null);
				ContenidoDAO.deleteAndDissociate(lContienes[i]);
			}
			basededatos.Usuario[] lRecibe_me_gusta_des = tweet.recibe_me_gusta_de.toArray();
			for(int i = 0; i < lRecibe_me_gusta_des.length; i++) {
				lRecibe_me_gusta_des[i].da_me_gusta_a.remove(tweet);
			}
			try {
				session.delete(tweet);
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
	
	public static boolean refresh(basededatos.Tweet tweet) throws PersistentException {
		try {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().refresh(tweet);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static boolean evict(basededatos.Tweet tweet) throws PersistentException {
		try {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().evict(tweet);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new PersistentException(e);
		}
	}
	
	public static Tweet loadTweetByCriteria(TweetCriteria tweetCriteria) {
		Tweet[] tweets = listTweetByCriteria(tweetCriteria);
		if(tweets == null || tweets.length == 0) {
			return null;
		}
		return tweets[0];
	}
	
	public static Tweet[] listTweetByCriteria(TweetCriteria tweetCriteria) {
		return tweetCriteria.listTweet();
	}
}
