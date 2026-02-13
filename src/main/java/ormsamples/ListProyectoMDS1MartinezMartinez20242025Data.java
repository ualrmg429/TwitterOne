/**
 * Licensee: raulm(University of Almeria)
 * License Type: Academic
 */
package ormsamples;

import org.orm.*;
public class ListProyectoMDS1MartinezMartinez20242025Data {
	private static final int ROW_COUNT = 100;
	
	public void listTestData() throws PersistentException {
		System.out.println("Listing Publicacion...");
		basededatos.Publicacion[] basededatosPublicacions = basededatos.PublicacionDAO.listPublicacionByQuery(null, null);
		int length = Math.min(basededatosPublicacions.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(basededatosPublicacions[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Tweet...");
		basededatos.Tweet[] basededatosTweets = basededatos.TweetDAO.listTweetByQuery(null, null);
		length = Math.min(basededatosTweets.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(basededatosTweets[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Comentario...");
		basededatos.Comentario[] basededatosComentarios = basededatos.ComentarioDAO.listComentarioByQuery(null, null);
		length = Math.min(basededatosComentarios.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(basededatosComentarios[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Hashtag...");
		basededatos.Hashtag[] basededatosHashtags = basededatos.HashtagDAO.listHashtagByQuery(null, null);
		length = Math.min(basededatosHashtags.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(basededatosHashtags[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Autenticado...");
		basededatos.Autenticado[] basededatosAutenticados = basededatos.AutenticadoDAO.listAutenticadoByQuery(null, null);
		length = Math.min(basededatosAutenticados.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(basededatosAutenticados[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Usuario...");
		basededatos.Usuario[] basededatosUsuarios = basededatos.UsuarioDAO.listUsuarioByQuery(null, null);
		length = Math.min(basededatosUsuarios.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(basededatosUsuarios[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Administrador...");
		basededatos.Administrador[] basededatosAdministradors = basededatos.AdministradorDAO.listAdministradorByQuery(null, null);
		length = Math.min(basededatosAdministradors.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(basededatosAdministradors[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
		System.out.println("Listing Contenido...");
		basededatos.Contenido[] basededatosContenidos = basededatos.ContenidoDAO.listContenidoByQuery(null, null);
		length = Math.min(basededatosContenidos.length, ROW_COUNT);
		for (int i = 0; i < length; i++) {
			System.out.println(basededatosContenidos[i]);
		}
		System.out.println(length + " record(s) retrieved.");
		
	}
	
	public void listByCriteria() throws PersistentException {
		System.out.println("Listing Publicacion by Criteria...");
		basededatos.PublicacionCriteria lbasededatosPublicacionCriteria = new basededatos.PublicacionCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//lbasededatosPublicacionCriteria.id_publicacion.eq();
		lbasededatosPublicacionCriteria.setMaxResults(ROW_COUNT);
		basededatos.Publicacion[] basededatosPublicacions = lbasededatosPublicacionCriteria.listPublicacion();
		int length =basededatosPublicacions== null ? 0 : Math.min(basededatosPublicacions.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(basededatosPublicacions[i]);
		}
		System.out.println(length + " Publicacion record(s) retrieved."); 
		
		System.out.println("Listing Tweet by Criteria...");
		basededatos.TweetCriteria lbasededatosTweetCriteria = new basededatos.TweetCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//lbasededatosTweetCriteria.id_publicacion.eq();
		lbasededatosTweetCriteria.setMaxResults(ROW_COUNT);
		basededatos.Tweet[] basededatosTweets = lbasededatosTweetCriteria.listTweet();
		length =basededatosTweets== null ? 0 : Math.min(basededatosTweets.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(basededatosTweets[i]);
		}
		System.out.println(length + " Tweet record(s) retrieved."); 
		
		System.out.println("Listing Comentario by Criteria...");
		basededatos.ComentarioCriteria lbasededatosComentarioCriteria = new basededatos.ComentarioCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//lbasededatosComentarioCriteria.id_publicacion.eq();
		lbasededatosComentarioCriteria.setMaxResults(ROW_COUNT);
		basededatos.Comentario[] basededatosComentarios = lbasededatosComentarioCriteria.listComentario();
		length =basededatosComentarios== null ? 0 : Math.min(basededatosComentarios.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(basededatosComentarios[i]);
		}
		System.out.println(length + " Comentario record(s) retrieved."); 
		
		System.out.println("Listing Hashtag by Criteria...");
		basededatos.HashtagCriteria lbasededatosHashtagCriteria = new basededatos.HashtagCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//lbasededatosHashtagCriteria.id_hashtag.eq();
		lbasededatosHashtagCriteria.setMaxResults(ROW_COUNT);
		basededatos.Hashtag[] basededatosHashtags = lbasededatosHashtagCriteria.listHashtag();
		length =basededatosHashtags== null ? 0 : Math.min(basededatosHashtags.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(basededatosHashtags[i]);
		}
		System.out.println(length + " Hashtag record(s) retrieved."); 
		
		System.out.println("Listing Autenticado by Criteria...");
		basededatos.AutenticadoCriteria lbasededatosAutenticadoCriteria = new basededatos.AutenticadoCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//lbasededatosAutenticadoCriteria.id_autenticado.eq();
		lbasededatosAutenticadoCriteria.setMaxResults(ROW_COUNT);
		basededatos.Autenticado[] basededatosAutenticados = lbasededatosAutenticadoCriteria.listAutenticado();
		length =basededatosAutenticados== null ? 0 : Math.min(basededatosAutenticados.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(basededatosAutenticados[i]);
		}
		System.out.println(length + " Autenticado record(s) retrieved."); 
		
		System.out.println("Listing Usuario by Criteria...");
		basededatos.UsuarioCriteria lbasededatosUsuarioCriteria = new basededatos.UsuarioCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//lbasededatosUsuarioCriteria.id_autenticado.eq();
		lbasededatosUsuarioCriteria.setMaxResults(ROW_COUNT);
		basededatos.Usuario[] basededatosUsuarios = lbasededatosUsuarioCriteria.listUsuario();
		length =basededatosUsuarios== null ? 0 : Math.min(basededatosUsuarios.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(basededatosUsuarios[i]);
		}
		System.out.println(length + " Usuario record(s) retrieved."); 
		
		System.out.println("Listing Administrador by Criteria...");
		basededatos.AdministradorCriteria lbasededatosAdministradorCriteria = new basededatos.AdministradorCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//lbasededatosAdministradorCriteria.id_autenticado.eq();
		lbasededatosAdministradorCriteria.setMaxResults(ROW_COUNT);
		basededatos.Administrador[] basededatosAdministradors = lbasededatosAdministradorCriteria.listAdministrador();
		length =basededatosAdministradors== null ? 0 : Math.min(basededatosAdministradors.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(basededatosAdministradors[i]);
		}
		System.out.println(length + " Administrador record(s) retrieved."); 
		
		System.out.println("Listing Contenido by Criteria...");
		basededatos.ContenidoCriteria lbasededatosContenidoCriteria = new basededatos.ContenidoCriteria();
		// Please uncomment the follow line and fill in parameter(s) 
		//lbasededatosContenidoCriteria.id_contenido.eq();
		lbasededatosContenidoCriteria.setMaxResults(ROW_COUNT);
		basededatos.Contenido[] basededatosContenidos = lbasededatosContenidoCriteria.listContenido();
		length =basededatosContenidos== null ? 0 : Math.min(basededatosContenidos.length, ROW_COUNT); 
		for (int i = 0; i < length; i++) {
			 System.out.println(basededatosContenidos[i]);
		}
		System.out.println(length + " Contenido record(s) retrieved."); 
		
	}
	
	public static void main(String[] args) {
		try {
			ListProyectoMDS1MartinezMartinez20242025Data listProyectoMDS1MartinezMartinez20242025Data = new ListProyectoMDS1MartinezMartinez20242025Data();
			try {
				listProyectoMDS1MartinezMartinez20242025Data.listTestData();
				//listProyectoMDS1MartinezMartinez20242025Data.listByCriteria();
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
