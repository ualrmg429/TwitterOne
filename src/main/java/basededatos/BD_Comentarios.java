package basededatos;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.hibernate.Query;
import org.orm.PersistentException;
import org.orm.PersistentSession;
import org.orm.PersistentTransaction;

import basededatos.Comentario;

public class BD_Comentarios {
	public BDPrincipal _bd_prin_com;
	public java.util.Vector<Comentario> _contiene_comentarios = new Vector<Comentario>();

	public Comentario obtenerComentarioPorId(int idComentario) throws PersistentException {
	    Comentario comentario = null;
	    PersistentTransaction t = null;

	    try {
	        t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
	        comentario = ComentarioDAO.getComentarioByORMID(idComentario);
	        if(comentario != null) {
	        	comentario.contiene.size();
	        	comentario.recibe_me_gusta_de.size();
	        }
	        t.commit();
	    } catch (Exception e) {
	        if (t != null) {
	            t.rollback();
	        }
	        e.printStackTrace();
	    } finally {
	        ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	    }

	    return comentario;
	}

	public Comentario[] cargarComentarios(int idTweet) throws PersistentException {
		Comentario[] comentarios = new Comentario[0];
	    PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
	    try {
	        // Filtrar por el tweet correspondiente usando la relación comentado_en
	        String condition = "comentado_en.id_publicacion = " + idTweet;
	        comentarios = ComentarioDAO.listComentarioByQuery(condition, null);
	        t.commit();
	    } catch (Exception e) {
	        t.rollback();
	        e.printStackTrace();
	    }
	    ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	    return comentarios;
	}

	public void eliminarComentario(int id) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		try {
			Comentario comentario = ComentarioDAO.loadComentarioByORMID(id);
			ComentarioDAO.deleteAndDissociate(comentario);
			t.commit();
		} catch (Exception e) {
			t.rollback();
			e.printStackTrace();
		}
		ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	}
	
	public void darMeGustaComentario(int idUsuario, int idComentario) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		try {
			Usuario usuario = UsuarioDAO.getUsuarioByORMID(idUsuario);
			Comentario comentario = ComentarioDAO.getComentarioByORMID(idComentario);
			if (usuario != null && comentario != null) {
				if(!comentario.recibe_me_gusta_de.contains(usuario)) {
					comentario.recibe_me_gusta_de.add(usuario);
					usuario.da_me_gusta_a.add(comentario);
				}else {
					comentario.recibe_me_gusta_de.remove(usuario);
					usuario.da_me_gusta_a.remove(comentario);
				}
				ComentarioDAO.save(comentario);
				UsuarioDAO.save(usuario);
			}
			t.commit();
		} catch (Exception e) {
			t.rollback();
			e.printStackTrace();
		}
		ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	}

	public Comentario crearComentario(String texto, int idUsuario, int idTweet) throws PersistentException {
	    PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
	    Comentario comentario = null;
	    try {
	        comentario = ComentarioDAO.createComentario();

	        // Asignar fecha
	        comentario.setFecha_publicacion(new java.util.Date());

	        // Asignar usuario creador
	        Usuario usuario = UsuarioDAO.loadUsuarioByORMID(idUsuario);
	        comentario.setEs_de(usuario);

	        // Asignar tweet comentado
	        Tweet tweet = TweetDAO.loadTweetByORMID(idTweet);
	        comentario.setComentado_en(tweet);

	        // Procesamiento de URLs de contenido
	        String[] palabras = texto.split("\\s+");
	        StringBuilder textoLimpio = new StringBuilder();
	        int contadorContenidos = 0;

	        for (String palabra : palabras) {
	            String tipo = BD_Contenidos.inferirTipo(palabra);
	            if ((tipo.equals("Imagen") || tipo.equals("Video")) && contadorContenidos < 2) {
	                Contenido contenido = ContenidoDAO.createContenido();
	                contenido.setUrl(palabra);
	                contenido.setPublicado_en(comentario); // Asociar a comentario
	                contenido.setTipo(tipo);
	                ContenidoDAO.save(contenido);
	                contadorContenidos++;
	                continue; // No incluir en el texto
	            }
	            textoLimpio.append(palabra).append(" ");
	        }

	        // Asignar texto limpio
	        comentario.setTexto(textoLimpio.toString().trim());

	        // Guardar comentario en la base de datos
	        ComentarioDAO.save(comentario);
	        t.commit();
	    } catch (Exception e) {
	        t.rollback();
	        e.printStackTrace();
	    } finally {
	        ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	    }
	    return comentario;
	}
	
	public Comentario[] cargarComentariosRegistrado(int idUsuario, int idTweet) throws PersistentException {
	    PersistentSession session = null;

	    try {
	        session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();

	        // Obtener el usuario registrado
	        Usuario usuario = UsuarioDAO.getUsuarioByORMID(idUsuario);
	        if (usuario == null) {
	            throw new PersistentException("Usuario no encontrado con id: " + idUsuario);
	        }

	        // Obtener el tweet
	        Tweet tweet = TweetDAO.getTweetByORMID(idTweet);
	        if (tweet == null) {
	            throw new PersistentException("Tweet no encontrado con id: " + idTweet);
	        }

	        // Obtener IDs de usuarios que han bloqueado al usuario actual
	        List<Integer> idsBloqueadores = new ArrayList<>();
	        for (Usuario bloqueador : usuario.bloqueado_por.toArray()) {
	            idsBloqueadores.add(bloqueador.getORMID());
	        }

	        // Consultar comentarios del tweet, excluyendo los de usuarios que han bloqueado al usuario
	        String hql = "FROM Comentario c WHERE c.comentado_en.id_publicacion = :idTweet";
	        if (!idsBloqueadores.isEmpty()) {
	            hql += " AND c.es_de.id_autenticado NOT IN (:bloqueadores)";
	        }
	        hql += " ORDER BY c.fecha_publicacion ASC";

	        Query query = session.createQuery(hql);
	        query.setParameter("idTweet", idTweet);
	        if (!idsBloqueadores.isEmpty()) {
	            query.setParameterList("bloqueadores", idsBloqueadores);
	        }

	        List<Comentario> listaComentarios = query.list();
	        return listaComentarios.toArray(new Comentario[0]);

	    } catch (Exception e) {
	        throw new PersistentException(e);
	    }
	}
}