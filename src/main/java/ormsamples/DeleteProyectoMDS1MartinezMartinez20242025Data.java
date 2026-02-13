/**
 * Licensee: raulm(University of Almeria)
 * License Type: Academic
 */
package ormsamples;

import org.orm.*;
public class DeleteProyectoMDS1MartinezMartinez20242025Data {
	public void deleteTestData() throws PersistentException {
		PersistentTransaction t = basededatos.ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		try {
			basededatos.Publicacion lbasededatosPublicacion = basededatos.PublicacionDAO.loadPublicacionByQuery(null, null);
			// Delete the persistent object
			basededatos.PublicacionDAO.delete(lbasededatosPublicacion);
			basededatos.Tweet lbasededatosTweet = basededatos.TweetDAO.loadTweetByQuery(null, null);
			// Delete the persistent object
			basededatos.TweetDAO.delete(lbasededatosTweet);
			basededatos.Comentario lbasededatosComentario = basededatos.ComentarioDAO.loadComentarioByQuery(null, null);
			// Delete the persistent object
			basededatos.ComentarioDAO.delete(lbasededatosComentario);
			basededatos.Hashtag lbasededatosHashtag = basededatos.HashtagDAO.loadHashtagByQuery(null, null);
			// Delete the persistent object
			basededatos.HashtagDAO.delete(lbasededatosHashtag);
			basededatos.Autenticado lbasededatosAutenticado = basededatos.AutenticadoDAO.loadAutenticadoByQuery(null, null);
			// Delete the persistent object
			basededatos.AutenticadoDAO.delete(lbasededatosAutenticado);
			basededatos.Usuario lbasededatosUsuario = basededatos.UsuarioDAO.loadUsuarioByQuery(null, null);
			// Delete the persistent object
			basededatos.UsuarioDAO.delete(lbasededatosUsuario);
			basededatos.Administrador lbasededatosAdministrador = basededatos.AdministradorDAO.loadAdministradorByQuery(null, null);
			// Delete the persistent object
			basededatos.AdministradorDAO.delete(lbasededatosAdministrador);
			basededatos.Contenido lbasededatosContenido = basededatos.ContenidoDAO.loadContenidoByQuery(null, null);
			// Delete the persistent object
			basededatos.ContenidoDAO.delete(lbasededatosContenido);
			t.commit();
		}
		catch (Exception e) {
			t.rollback();
		}
		
	}
	
	public static void main(String[] args) {
		try {
			DeleteProyectoMDS1MartinezMartinez20242025Data deleteProyectoMDS1MartinezMartinez20242025Data = new DeleteProyectoMDS1MartinezMartinez20242025Data();
			try {
				deleteProyectoMDS1MartinezMartinez20242025Data.deleteTestData();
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
