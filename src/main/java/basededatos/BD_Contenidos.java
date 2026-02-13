package basededatos;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Vector;

import org.orm.PersistentException;
import org.orm.PersistentTransaction;

import basededatos.Contenido;

public class BD_Contenidos {
	public BDPrincipal _bd_prin_con;
	public java.util.Vector<Contenido> _contiene_contenidos = new Vector<Contenido>();


	public Contenido obtenerContenidoPorId(int id) throws PersistentException {
		try {
			return ContenidoDAO.getContenidoByORMID(id);
		} catch (Exception e) {
			throw new PersistentException("Error al obtener contenido con ID: " + id, e);
		}
	}

	public void eliminarContenido(int id) throws PersistentException {
		PersistentTransaction t = null;
		try {
			t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
			Contenido contenido = ContenidoDAO.getContenidoByORMID(id);
			if (contenido != null) {
				ContenidoDAO.delete(contenido);
			}
			t.commit();
		} catch (Exception e) {
			if (t != null) try { t.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
			throw new PersistentException("Error al eliminar contenido con ID: " + id, e);
		}
	}

	public Contenido subirContenido(int idTweet, String url) throws PersistentException {
		PersistentTransaction t = null;
		try {
			t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();

			Publicacion tweet = PublicacionDAO.getPublicacionByORMID(idTweet);
			if (tweet == null) {
				throw new PersistentException("Tweet no encontrado con ID: " + idTweet);
			}

			Contenido nuevoContenido = ContenidoDAO.createContenido();
			nuevoContenido.setPublicado_en(tweet);
			nuevoContenido.setUrl(url);
			nuevoContenido.setTipo(inferirTipo(url));

			ContenidoDAO.save(nuevoContenido);
			t.commit();
			return nuevoContenido;
		} catch (Exception e) {
			if (t != null) try { t.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
			throw new PersistentException("Error al subir contenido al tweet con ID: " + idTweet, e);
		}
	}

	public void editarContenido(String url) throws PersistentException {
		PersistentTransaction t = null;
		try {
			t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();

			Contenido[] todos = ContenidoDAO.listContenidoByQuery(null, "Id_contenido desc");
			if (todos != null && todos.length > 0) {
				Contenido contenido = todos[0];
				contenido.setUrl(url);
				contenido.setTipo(inferirTipo(url));
				ContenidoDAO.save(contenido);
			}

			t.commit();
		} catch (Exception e) {
			if (t != null) try { t.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
			throw new PersistentException("Error al editar contenido", e);
		}
	}

	public Contenido subirContenidoPerfil(String fotoPerfil, String fotoFondo, int idUsuario) throws PersistentException {
		PersistentTransaction t = null;
		try {
			t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();

			Usuario usuario = UsuarioDAO.getUsuarioByORMID(idUsuario);
			if (usuario == null) {
				throw new PersistentException("Usuario no encontrado con ID: " + idUsuario);
			}

			Contenido nuevoContenido = ContenidoDAO.createContenido();
			nuevoContenido.setEs_p_de(usuario);
			nuevoContenido.setUrl(fotoPerfil);
			nuevoContenido.setTipo("Imagen");
			
			Contenido nuevoContenido2 = ContenidoDAO.createContenido();
			nuevoContenido2.setEs_f_de(usuario);
			nuevoContenido2.setUrl(fotoFondo);
			nuevoContenido2.setTipo("Imagen");

			ContenidoDAO.save(nuevoContenido);
			ContenidoDAO.save(nuevoContenido2);
			t.commit();
			return nuevoContenido;
		} catch (Exception e) {
			if (t != null) try { t.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
			throw new PersistentException("Error al subir contenido al perfil con ID: " + idUsuario, e);
		}
	}
	
	public Contenido[] cargarContenidoTweet(int idTweet) throws PersistentException {
	    try {
	        Contenido[] contenidos = ContenidoDAO.listContenidoByQuery(
	            "publicado_en.id_publicacion = " + idTweet, 
	            "id_contenido ASC"
	        );
	        if (contenidos != null && contenidos.length > 0) {
	            return contenidos; 
	        } else {
	            return null;
	        }
	    } catch (Exception e) {
	        throw new PersistentException("Error al cargar contenido del tweet con ID: " + idTweet, e);
	    }
	}
	
	public Contenido[] cargarContenidoUsuario(int idUsuario) throws PersistentException {
	    try {
	        Contenido[] contenidos = ContenidoDAO.listContenidoByQuery(
	            "vincula_con.id_autenticado = " + idUsuario,
	            "id_contenido ASC"
	        );
	        if (contenidos != null && contenidos.length > 0) {
	            return contenidos; 
	        } else {
	            return null;
	        }
	    } catch (Exception e) {
	        throw new PersistentException("Error al cargar contenido del usuario con ID: " + idUsuario, e);
	    }
	}
	
	// incluir en vpp
	public void actualizarImagenesUsuario(Usuario usuario, String fotoPerfil, String fotoFondo) throws PersistentException {
        // Manejar foto de perfil (posición 0)
        if (fotoPerfil != null) {
        	if(usuario.getTiene_fPerfil() != null) {
        		// Actualizar contenido existente
                usuario.getTiene_fPerfil().setUrl(fotoPerfil.isEmpty() ? null : fotoPerfil); 
                ContenidoDAO.save(usuario.getTiene_fPerfil());
        	} else {
        		// Crear nuevo contenido para perfil
                Contenido nuevoPerfil = ContenidoDAO.createContenido();
                nuevoPerfil.setUrl(fotoPerfil);
                nuevoPerfil.setTipo("Imagen");
                nuevoPerfil.setEs_p_de(usuario);
                ContenidoDAO.save(nuevoPerfil);
            }
        }
        
        // Manejar foto de perfil (posición 0)
        if (fotoFondo != null) {
        	if(usuario.getTiene_fFondo() != null) {
        		// Actualizar contenido existente
                usuario.getTiene_fFondo().setUrl(fotoFondo.isEmpty() ? null : fotoFondo); 
                ContenidoDAO.save(usuario.getTiene_fFondo());
        	} else {
        		// Crear nuevo contenido para perfil
                Contenido nuevoFondo = ContenidoDAO.createContenido();
                nuevoFondo.setUrl(fotoFondo);
                nuevoFondo.setTipo("Imagen");
                nuevoFondo.setEs_f_de(usuario);
                ContenidoDAO.save(nuevoFondo); 
            }
        }
                
        // Eliminar contenidos si las URLs están vacías
        if (fotoPerfil != null && fotoPerfil.isEmpty()) {
            ContenidoDAO.delete(obtenerContenidoPorId(usuario.getTiene_fFondo().getId_contenido()));
        }
        if (fotoFondo != null && fotoFondo.isEmpty()) {
            ContenidoDAO.delete(obtenerContenidoPorId(usuario.getTiene_fPerfil().getId_contenido()));
        }
    }
	
	public static String inferirTipo(String urlString) {
	    String urlLower = urlString.toLowerCase();

	    if (urlLower.endsWith(".jpg") || urlLower.endsWith(".jpeg") || urlLower.endsWith(".png") || urlLower.endsWith(".gif") || urlLower.endsWith(".bmp") || urlLower.endsWith(".webp")) {
	        return "Imagen";
	    } else if (urlLower.endsWith(".mp4") || urlLower.endsWith(".mov") || urlLower.endsWith(".avi") || urlLower.endsWith(".mkv") 
	    		|| urlLower.endsWith(".webm") || urlLower.contains("youtube.com") || urlLower.contains("youtu.be") ||
	    		urlLower.contains("vimeo.com")) {
	        return "Video";
	    } else {
	        return "Desconocido";
	    }
    }
	
	
}