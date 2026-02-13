/**
 * Licensee: raulm(University of Almeria)
 * License Type: Academic
 */
package ormsamples;

import org.orm.*;
public class CreateProyectoMDS1MartinezMartinez20242025Data {
	public void createTestData() throws PersistentException {
		PersistentTransaction t = basededatos.ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		try {
			basededatos.Publicacion lbasededatosPublicacion = basededatos.PublicacionDAO.createPublicacion();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : recibe_me_gusta_de, es_de
			basededatos.PublicacionDAO.save(lbasededatosPublicacion);
			basededatos.Tweet lbasededatosTweet = basededatos.TweetDAO.createTweet();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : menciona_a, retweeteado_por, etiqueta, recibido
			basededatos.TweetDAO.save(lbasededatosTweet);
			basededatos.Comentario lbasededatosComentario = basededatos.ComentarioDAO.createComentario();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : comentado_en
			basededatos.ComentarioDAO.save(lbasededatosComentario);
			basededatos.Hashtag lbasededatosHashtag = basededatos.HashtagDAO.createHashtag();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : tiene
			basededatos.HashtagDAO.save(lbasededatosHashtag);
			basededatos.Autenticado lbasededatosAutenticado = basededatos.AutenticadoDAO.createAutenticado();
			// Initialize the properties of the persistent object here
			basededatos.AutenticadoDAO.save(lbasededatosAutenticado);
			basededatos.Usuario lbasededatosUsuario = basededatos.UsuarioDAO.createUsuario();
			// TODO Initialize the properties of the persistent object here, the following properties must be initialized before saving : bloqueado_por, seguidor_de, mencionado_en, bloquea_a, seguido_por, da_me_gusta_a, publica, hace_retweet_de, tiempoBaneo
			basededatos.UsuarioDAO.save(lbasededatosUsuario);
			basededatos.Administrador lbasededatosAdministrador = basededatos.AdministradorDAO.createAdministrador();
			// Initialize the properties of the persistent object here
			basededatos.AdministradorDAO.save(lbasededatosAdministrador);
			basededatos.Contenido lbasededatosContenido = basededatos.ContenidoDAO.createContenido();
			// Initialize the properties of the persistent object here
			basededatos.ContenidoDAO.save(lbasededatosContenido);
			t.commit();
		}
		catch (Exception e) {
			t.rollback();
		}
		
	}
	
	public static void main(String[] args) {
		try {
			CreateProyectoMDS1MartinezMartinez20242025Data createProyectoMDS1MartinezMartinez20242025Data = new CreateProyectoMDS1MartinezMartinez20242025Data();
			try {
				createProyectoMDS1MartinezMartinez20242025Data.createTestData();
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
