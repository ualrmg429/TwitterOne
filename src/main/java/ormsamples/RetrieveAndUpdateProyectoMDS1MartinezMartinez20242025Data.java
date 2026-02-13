/**
 * Licensee: raulm(University of Almeria)
 * License Type: Academic
 */
package ormsamples;

import org.orm.*;
public class RetrieveAndUpdateProyectoMDS1MartinezMartinez20242025Data {
	public void retrieveAndUpdateTestData() throws PersistentException {
		PersistentTransaction t = basededatos.ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		try {
			basededatos.Publicacion lbasededatosPublicacion = basededatos.PublicacionDAO.loadPublicacionByQuery(null, null);
			// Update the properties of the persistent object
			basededatos.PublicacionDAO.save(lbasededatosPublicacion);
			basededatos.Tweet lbasededatosTweet = basededatos.TweetDAO.loadTweetByQuery(null, null);
			// Update the properties of the persistent object
			basededatos.TweetDAO.save(lbasededatosTweet);
			basededatos.Comentario lbasededatosComentario = basededatos.ComentarioDAO.loadComentarioByQuery(null, null);
			// Update the properties of the persistent object
			basededatos.ComentarioDAO.save(lbasededatosComentario);
			basededatos.Hashtag lbasededatosHashtag = basededatos.HashtagDAO.loadHashtagByQuery(null, null);
			// Update the properties of the persistent object
			basededatos.HashtagDAO.save(lbasededatosHashtag);
			basededatos.Autenticado lbasededatosAutenticado = basededatos.AutenticadoDAO.loadAutenticadoByQuery(null, null);
			// Update the properties of the persistent object
			basededatos.AutenticadoDAO.save(lbasededatosAutenticado);
			basededatos.Usuario lbasededatosUsuario = basededatos.UsuarioDAO.loadUsuarioByQuery(null, null);
			// Update the properties of the persistent object
			basededatos.UsuarioDAO.save(lbasededatosUsuario);
			basededatos.Administrador lbasededatosAdministrador = basededatos.AdministradorDAO.loadAdministradorByQuery(null, null);
			// Update the properties of the persistent object
			basededatos.AdministradorDAO.save(lbasededatosAdministrador);
			basededatos.Contenido lbasededatosContenido = basededatos.ContenidoDAO.loadContenidoByQuery(null, null);
			// Update the properties of the persistent object
			basededatos.ContenidoDAO.save(lbasededatosContenido);
			t.commit();
		}
		catch (Exception e) {
			t.rollback();
		}
		
	}
	
	public void retrieveByCriteria() throws PersistentException {
		System.out.println("Retrieving Publicacion by PublicacionCriteria");
		basededatos.PublicacionCriteria lbasededatosPublicacionCriteria = new basededatos.PublicacionCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//lbasededatosPublicacionCriteria.id_publicacion.eq();
		System.out.println(lbasededatosPublicacionCriteria.uniquePublicacion());
		
		System.out.println("Retrieving Tweet by TweetCriteria");
		basededatos.TweetCriteria lbasededatosTweetCriteria = new basededatos.TweetCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//lbasededatosTweetCriteria.id_publicacion.eq();
		System.out.println(lbasededatosTweetCriteria.uniqueTweet());
		
		System.out.println("Retrieving Comentario by ComentarioCriteria");
		basededatos.ComentarioCriteria lbasededatosComentarioCriteria = new basededatos.ComentarioCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//lbasededatosComentarioCriteria.id_publicacion.eq();
		System.out.println(lbasededatosComentarioCriteria.uniqueComentario());
		
		System.out.println("Retrieving Hashtag by HashtagCriteria");
		basededatos.HashtagCriteria lbasededatosHashtagCriteria = new basededatos.HashtagCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//lbasededatosHashtagCriteria.id_hashtag.eq();
		System.out.println(lbasededatosHashtagCriteria.uniqueHashtag());
		
		System.out.println("Retrieving Autenticado by AutenticadoCriteria");
		basededatos.AutenticadoCriteria lbasededatosAutenticadoCriteria = new basededatos.AutenticadoCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//lbasededatosAutenticadoCriteria.id_autenticado.eq();
		System.out.println(lbasededatosAutenticadoCriteria.uniqueAutenticado());
		
		System.out.println("Retrieving Usuario by UsuarioCriteria");
		basededatos.UsuarioCriteria lbasededatosUsuarioCriteria = new basededatos.UsuarioCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//lbasededatosUsuarioCriteria.id_autenticado.eq();
		System.out.println(lbasededatosUsuarioCriteria.uniqueUsuario());
		
		System.out.println("Retrieving Administrador by AdministradorCriteria");
		basededatos.AdministradorCriteria lbasededatosAdministradorCriteria = new basededatos.AdministradorCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//lbasededatosAdministradorCriteria.id_autenticado.eq();
		System.out.println(lbasededatosAdministradorCriteria.uniqueAdministrador());
		
		System.out.println("Retrieving Contenido by ContenidoCriteria");
		basededatos.ContenidoCriteria lbasededatosContenidoCriteria = new basededatos.ContenidoCriteria();
		// Please uncomment the follow line and fill in parameter(s)
		//lbasededatosContenidoCriteria.id_contenido.eq();
		System.out.println(lbasededatosContenidoCriteria.uniqueContenido());
		
	}
	
	
	public static void main(String[] args) {
		try {
			RetrieveAndUpdateProyectoMDS1MartinezMartinez20242025Data retrieveAndUpdateProyectoMDS1MartinezMartinez20242025Data = new RetrieveAndUpdateProyectoMDS1MartinezMartinez20242025Data();
			try {
				retrieveAndUpdateProyectoMDS1MartinezMartinez20242025Data.retrieveAndUpdateTestData();
				//retrieveAndUpdateProyectoMDS1MartinezMartinez20242025Data.retrieveByCriteria();
			}
			finally {
				basededatos.ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
