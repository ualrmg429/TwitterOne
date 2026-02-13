package basededatos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Vector;

import org.hibernate.Query;
import org.orm.PersistentException;
import org.orm.PersistentSession;
import org.orm.PersistentTransaction;
import basededatos.Tweet;
import interfaz.Usuarioregistrado.huecoUsuarioRegistrado;

public class BD_Tweets {
	public BDPrincipal _bd_prin_twe;
	public java.util.Vector<Tweet> _contiene_tweets = new Vector<Tweet>();


	public Tweet obtenerTweetPorId(int id) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		Tweet tweet = null;
		try {
			tweet = TweetDAO.getTweetByORMID(id);
			if(tweet != null) {
				tweet.etiqueta.size();
				tweet.menciona_a.size();
				tweet.recibe_me_gusta_de.size();
				tweet.retweeteado_por.size();
				tweet.retweet_de.size();
				tweet.recibido.size();
				tweet.contiene.size();
			}
			t.commit();
		} catch (Exception e) {
			t.rollback();
			e.printStackTrace();
		}
		ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
		return tweet;
	}

	public Tweet[] cargarTweets() throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		Tweet[] tweets = null;
		try {
			tweets = TweetDAO.listTweetByQuery(null, "fecha_publicacion DESC");
			t.commit();
		} catch (Exception e) {
			t.rollback();
			e.printStackTrace();
		}
		ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
		return tweets;
	}

	public void eliminarTweet(int id) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		try {
			Tweet tweet = TweetDAO.getTweetByORMID(id);
			if (tweet != null) {
				TweetDAO.deleteAndDissociate(tweet);
			}
			t.commit();
		} catch (Exception e) {
			t.rollback();
			e.printStackTrace();
		}
		ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	}

	public void darMeGustaTweet(int idUsuario, int idTweet) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		try {
			Usuario usuario = UsuarioDAO.getUsuarioByORMID(idUsuario);
			Tweet tweet = TweetDAO.getTweetByORMID(idTweet);

			if (usuario != null && tweet != null) {
				if(!tweet.recibe_me_gusta_de.contains(usuario)) {
					tweet.recibe_me_gusta_de.add(usuario);
					usuario.da_me_gusta_a.add(tweet);
				}else {
					tweet.recibe_me_gusta_de.remove(usuario);
					usuario.da_me_gusta_a.remove(tweet);
				}
				TweetDAO.save(tweet);
				UsuarioDAO.save(usuario);
			}
			t.commit();
		} catch (Exception e) {
			t.rollback();
			e.printStackTrace();
		}
		ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	}

	public Tweet crearTweet(int idUsuario, String texto) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		Tweet tweet = null;
		try {
			tweet = TweetDAO.createTweet();
			tweet.setFecha_publicacion(new java.util.Date());

			Usuario autor = UsuarioDAO.getUsuarioByORMID(idUsuario);
			tweet.setEs_de(autor);

			// Procesamiento de URLs de contenido
			String[] palabras = texto.split("\\s+");
			StringBuilder textoLimpio = new StringBuilder();
			int contadorContenidos = 0;

			for (String palabra : palabras) {
				String tipo = BD_Contenidos.inferirTipo(palabra);
				if ((tipo == "Imagen" || tipo == "Video")  && contadorContenidos < 2) {
					Contenido contenido = ContenidoDAO.createContenido();
					contenido.setUrl(palabra);
					contenido.setPublicado_en(tweet);
					contenido.setTipo(tipo);
					ContenidoDAO.save(contenido);
					contadorContenidos++;
					continue; // Omitir esta palabra (URL) del texto
				}
				textoLimpio.append(palabra).append(" ");
			}

			// Extraer hashtags
			BD_Hashtags bdHashtags = new BD_Hashtags();
			for (String palabra : palabras) {
				if (palabra.startsWith("#")) {
					String nombre = palabra.substring(1).toLowerCase();
					Hashtag hashtag = bdHashtags.obtenerHashtagPorNombre(nombre);

					if (hashtag == null) {
						hashtag = bdHashtags.subirHashtag(nombre);
					}
					tweet.etiqueta.add(hashtag);
				}
			}

			// Extraer menciones
			for (String palabra : palabras) {
				if (palabra.startsWith("@") && palabra.length() > 1) {
					String nombreUsuario = palabra.substring(1);
					Usuario mencionado = UsuarioDAO.loadUsuarioByQuery("nombre_usuario = '" + nombreUsuario + "'", null);
					if (mencionado != null) {
						tweet.menciona_a.add(mencionado);
					}
				}
			}

			// Asignar texto limpio al tweet
			tweet.setTexto(textoLimpio.toString().trim());

			TweetDAO.save(tweet);
			t.commit();
		} catch (Exception e) {
			t.rollback();
			e.printStackTrace();
		}
		ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
		return tweet;
	}

	public Tweet crearRetweet(int idUsuario, int idTweet, String texto) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		Tweet retweet = null;
		try {
			retweet = TweetDAO.createTweet();
			retweet.setFecha_publicacion(new java.util.Date());

			Usuario autor = UsuarioDAO.getUsuarioByORMID(idUsuario);
			retweet.setEs_de(autor);

			Tweet tweetOriginal = TweetDAO.getTweetByORMID(idTweet);
			retweet.setRetweeteado(tweetOriginal);

			// 🚨 Añadir autor como retweeteador del tweet original
			tweetOriginal.retweeteado_por.add(autor);

			String[] palabras = texto.split("\\s+");
			StringBuilder textoLimpio = new StringBuilder();
			int contadorContenidos = 0;

			for (String palabra : palabras) {
				String tipo = BD_Contenidos.inferirTipo(palabra);
				if ((tipo.equals("Imagen") || tipo.equals("Video")) && contadorContenidos < 2) {
					Contenido contenido = ContenidoDAO.createContenido();
					contenido.setUrl(palabra);
					contenido.setPublicado_en(retweet);
					contenido.setTipo(tipo);
					ContenidoDAO.save(contenido);
					contadorContenidos++;
					continue;
				}
				textoLimpio.append(palabra).append(" ");
			}

			retweet.setTexto(textoLimpio.toString().trim());

			// Hashtags
			BD_Hashtags bdHashtags = new BD_Hashtags();
			for (String palabra : palabras) {
				if (palabra.startsWith("#")) {
					String nombre = palabra.substring(1).toLowerCase();
					Hashtag hashtag = bdHashtags.obtenerHashtagPorNombre(nombre);
					if (hashtag == null) {
						hashtag = bdHashtags.subirHashtag(nombre);
					}
					retweet.etiqueta.add(hashtag);
				}
			}

			// Menciones
			for (String palabra : palabras) {
				if (palabra.startsWith("@") && palabra.length() > 1) {
					String nombreUsuario = palabra.substring(1);
					Usuario mencionado = UsuarioDAO.loadUsuarioByQuery("nombre_usuario = '" + nombreUsuario + "'", null);
					if (mencionado != null) {
						retweet.menciona_a.add(mencionado);
					}
				}
			}

			// Guardar ambos tweets
			TweetDAO.save(retweet);
			TweetDAO.save(tweetOriginal); // 🔁 Guardamos también la relación inversa

			t.commit();
		} catch (Exception e) {
			t.rollback();
			e.printStackTrace();
		}
		ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
		return retweet;
	}

	public Tweet[] cargarTweetsPosteados(int idUsuario) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		Tweet[] tweets = null;
		try {
			tweets = TweetDAO.listTweetByQuery("es_de = " + idUsuario, "fecha_publicacion DESC");
			t.commit();
		} catch (Exception e) {
			t.rollback();
			e.printStackTrace();
		}
		ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
		return tweets;
	}

	public Tweet[] cargarTweetsGustados(int idUsuario) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		List<Tweet> tweetsGustados = new ArrayList<>();
		try {
			// Obtener el usuario con su colección de publicaciones gustadas
			Usuario usuario = UsuarioDAO.loadUsuarioByORMID(idUsuario);
			if (usuario == null) {
				throw new PersistentException("Usuario no encontrado con id: " + idUsuario);
			}

			// Cargar explícitamente la colección de publicaciones gustadas
			usuario.da_me_gusta_a.size(); // Esto fuerza la carga de la colección

			// Iterar sobre las publicaciones gustadas
			for (Object obj : usuario.da_me_gusta_a.toArray()) {
				if (obj instanceof Tweet) {
					tweetsGustados.add((Tweet) obj);
				}
			}

			// Ordenar por fecha descendente
			tweetsGustados.sort((t1, t2) -> t2.getFecha_publicacion().compareTo(t1.getFecha_publicacion()));

			t.commit();
		} catch (Exception e) {
			t.rollback();
			throw new PersistentException(e);
		} finally {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
		}

		return tweetsGustados.toArray(new Tweet[0]);
	}

	public Tweet[] cargarTweetsConHashtag(String hashtag) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		List<Tweet> tweetsFiltrados = new ArrayList<>();
		try {
			// Buscar todos los hashtags con ese nombre
			Hashtag[] hashtags = HashtagDAO.listHashtagByQuery("nombre_hashtag = '" + hashtag + "'", null);

			if (hashtags == null || hashtags.length == 0) {
				// No hay hashtags con ese nombre
				return new Tweet[0];
			}

			// Para cada hashtag encontrado, obtener sus tweets asociados
			for (Hashtag h : hashtags) {
				h.tiene.size(); // Fuerza la carga de la colección

				for (Object obj : h.tiene.toArray()) {
					if (obj instanceof Tweet) {
						Tweet tweet = (Tweet) obj;
						if (!tweetsFiltrados.contains(tweet)) {
							tweetsFiltrados.add(tweet);
						}
					}
				}
			}

			// Ordenar por fecha de publicación descendente
			tweetsFiltrados.sort((t1, t2) -> t2.getFecha_publicacion().compareTo(t1.getFecha_publicacion()));

			t.commit();
		} catch (Exception e) {
			t.rollback();
			throw new PersistentException(e);
		} finally {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
		}

		return tweetsFiltrados.toArray(new Tweet[0]);
	}

	public Tweet[] cargarTweetsMuro(int idUsuario) throws PersistentException {
		PersistentSession session = null;

		try {
			session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();

			// Obtener el usuario
			Usuario usuario = UsuarioDAO.getUsuarioByORMID(idUsuario);
			if (usuario == null) {
				throw new PersistentException("Usuario no encontrado con id: " + idUsuario);
			}

			// Obtener los IDs de los usuarios a los que sigue
			List<Integer> idsSeguidos = new ArrayList<>();
			for (Usuario seguido : usuario.seguidor_de.toArray()) {
				idsSeguidos.add(seguido.getORMID());
			}

			if (idsSeguidos.isEmpty()) {
				return new Tweet[0]; // No sigue a nadie, muro vacío
			}

			// Consultar tweets de los usuarios seguidos
			String hql = "FROM Tweet t WHERE t.es_de.id IN (:ids)";
			Query query = session.createQuery(hql);
			query.setParameterList("ids", idsSeguidos);

			List<Tweet> listaTweets = query.list();
			return listaTweets.toArray(new Tweet[0]);

		} catch (Exception e) {
			throw new PersistentException(e);
		}
	}

	public Tweet[] cargarMenciones(int idUsuario) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		List<Tweet> tweetsConMencion = new ArrayList<>();
		try {
			// Obtener el usuario con su colección de menciones
			Usuario usuario = UsuarioDAO.loadUsuarioByORMID(idUsuario);
			if (usuario == null) {
				throw new PersistentException("Usuario no encontrado con id: " + idUsuario);
			}

			// Cargar explícitamente la colección de tweets donde es mencionado
			usuario.mencionado_en.size(); // Esto fuerza la carga de la colección

			// Iterar sobre los tweets donde es mencionado
			for (Object obj : usuario.mencionado_en.toArray()) {
				if (obj instanceof Tweet) {
					tweetsConMencion.add((Tweet) obj);
				}
			}

			// Ordenar por fecha descendente
			tweetsConMencion.sort((t1, t2) -> t2.getFecha_publicacion().compareTo(t1.getFecha_publicacion()));

			t.commit();
		} catch (Exception e) {
			t.rollback();
			throw new PersistentException(e);
		} finally {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
		}

		return tweetsConMencion.toArray(new Tweet[0]);
	}

	public Tweet[] cargarRetweets(int idUsuario) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		List<Tweet> retweets = new ArrayList<>();

		try {
			Usuario usuario = UsuarioDAO.loadUsuarioByORMID(idUsuario);
			if (usuario == null) {
				throw new PersistentException("Usuario no encontrado con id: " + idUsuario);
			}

			// Forzar la carga de los tweets del usuario
			usuario.publica.size();

			// Recorrer todos los tweets originales del usuario
			for (Object obj : usuario.publica.toArray()) {
				if (obj instanceof Tweet) {
					Tweet tweetOriginal = (Tweet) obj;

					// Forzar la carga de retweeteador_por
					tweetOriginal.retweeteado_por.size();

					// Por cada usuario que retweeteó este tweet
					for (Object userObj : tweetOriginal.retweeteado_por.toArray()) {
						if (userObj instanceof Usuario retweeteador) {
							// Buscar el tweet que hizo ese usuario como retweet de este tweetOriginal
							Tweet retweet = TweetDAO.loadTweetByQuery(
								"retweeteado.id = " + tweetOriginal.getId_publicacion() + 
								" AND es_de.id = " + retweeteador.getId_autenticado(), null);
							if (retweet != null) {
								retweets.add(retweet);
							}
						}
					}
				}
			}

			// Ordenar por fecha descendente
			retweets.sort((t1, t2) -> t2.getFecha_publicacion().compareTo(t1.getFecha_publicacion()));

			t.commit();
		} catch (Exception e) {
			t.rollback();
			throw new PersistentException(e);
		} finally {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
		}

		return retweets.toArray(new Tweet[0]);
	}

}