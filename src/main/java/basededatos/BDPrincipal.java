package basededatos;

import interfaz.Usuarionoregistrado;
import interfaz.Nologueado;
import interfaz.Usuarioregistrado;
import interfaz.Invitado;
import java.util.Set;

import org.orm.PersistentException;

public class BDPrincipal implements iUsuarionoregistrado, iUsuarioregistrado, iAdministrador, iInvitado, iNologueado {
	public BD_Administradores _bd_adm = new BD_Administradores();
	public BD_Usuarios _bd_usu = new BD_Usuarios();
	public BD_Hashtags _bd_has = new BD_Hashtags();
	public BD_Comentarios _bd_com = new BD_Comentarios();
	public BD_Tweets _bd_twe = new BD_Tweets();
	public BD_Contenidos _bd_con = new BD_Contenidos();


//	public Usuarionoregistrado get_Usuarionoregistrado() {
//		throw new UnsupportedOperationException(); ff
//	}
//
//	public Nologueado get_Nologueado() {
//		throw new UnsupportedOperationException();
//	}
//
//	public Usuarioregistrado get_Usuarioregistrado() {
//		throw new UnsupportedOperationException();
//	}
//
//	public Administrador get_Administrador() {
//		throw new UnsupportedOperationException();
//	}
//
//	public Invitado get_Invitado() {
//		throw new UnsupportedOperationException();
//	}

	public Usuario obtenerUsuarioPorId(int id) {
		Usuario usuario = null;
        try {
            usuario = _bd_usu.obtenerUsuarioPorId(id);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return usuario;
	}

	public Contenido obtenerContenidoPorId(int id) {
		try {
	        return _bd_con.obtenerContenidoPorId(id);
	    } catch (PersistentException e) {
	        e.printStackTrace();
	        return null;
	    }
	}

	public Tweet obtenerTweetPorId(int id) {
		Tweet tweet = null;
        try {
            tweet = _bd_twe.obtenerTweetPorId(id);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return tweet;
	}

	public void eliminarUsuario(int id) {
        try {
            _bd_usu.eliminarUsuario(id);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
    }

	public void darMeGustaTweet(int idUsuario, int idTweet) {
		try {
            _bd_twe.darMeGustaTweet(idUsuario, idTweet);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
	}

	public void seguir(int idSeguidor, int idSeguido) {
		try {
            _bd_usu.seguir(idSeguidor, idSeguido);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
	}

	public void bloquear(int idBloqueador, int idBloqueado) {
		try {
            _bd_usu.bloquear(idBloqueador, idBloqueado);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
	}

	public void eliminarComentario(int id) {
		try {
            _bd_com.eliminarComentario(id);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
	}

	public void eliminarTweet(int id) {
		try {
            _bd_twe.eliminarTweet(id);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
	}

	public void banear(int idUsuario, int tiempo) {
		 try {
	         _bd_usu.banear(idUsuario, tiempo);
	     } catch (PersistentException e) {
	    	 e.printStackTrace();
	     }
	}

	public Hashtag[] cargarHashtags() {
		return _bd_has.cargarHashtags();
	}

	public Comentario[] cargarComentarios(int idTweet) {
		try {
            return _bd_com.cargarComentarios(idTweet);
        } catch (PersistentException e) {
            e.printStackTrace();
            return null;
        }
	}

	public Tweet[] cargarTweets() {
		Tweet[] tweets = null;
        try {
            tweets = _bd_twe.cargarTweets();
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return tweets;
	}

	public Usuario[] cargarUsuarios() {
		Usuario[] res = null;
        try {
            res = _bd_usu.cargarUsuarios();
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return res;
	}

	public void darMeGustaComentario(int idUsuario, int idComentario) {
		try {
            _bd_com.darMeGustaComentario(idUsuario, idComentario);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
	}


	public Usuario obtenerUsuarioPorNombre(String nombre) {
		Usuario usuario = null;
        try {
            usuario = _bd_usu.obtenerUsuarioPorNombre(nombre);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return usuario;
	}

	public Hashtag obtenerHashtagPorNombre(String nombre) {
		try {
            return _bd_has.obtenerHashtagPorNombre(nombre);
        } catch (PersistentException e) {
            e.printStackTrace();
            return null;
        }
	}


	public void editarPerfil(String nick, String nombre, String descripcion, String fotoPerfilUrl, String fotoFondoUrl, int idUsuario, String contrasena) {
		try {
            _bd_usu.editarPerfil(nick, nombre, descripcion, idUsuario, contrasena);
            _bd_con.actualizarImagenesUsuario(_bd_usu.obtenerUsuarioPorId(idUsuario), fotoPerfilUrl, fotoFondoUrl);

        } catch (PersistentException e) {
            e.printStackTrace();
        }
	}

	public Autenticado login(String nick, String password) {
        Autenticado autenticado = null;
        try {
            autenticado = _bd_usu.login(nick, password);
            if (autenticado == null) {
                autenticado = _bd_adm.login(nick, password);
            } 
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return autenticado;
    }

	public Usuario registrar(String nick, String nombre, String fotoPerfilUrl, String fotoFondoUrl, String correo, String password, String password2, String descripcion) {
		Usuario usuario = null;
        try {
            usuario = _bd_usu.registrar(nick, nombre, correo, password, descripcion);
            _bd_con.subirContenidoPerfil(fotoPerfilUrl, fotoFondoUrl, usuario.getId_autenticado());
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return usuario;
	}

	@Override
	public Tweet crearTweet(int idUsuario, String texto) {
		Tweet tweet = null;
        try {
            tweet = _bd_twe.crearTweet(idUsuario, texto);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return tweet; 
	}

	@Override
	public Comentario crearComentario(int idUsuario, int idTweet, String texto) {
		try {
            return _bd_com.crearComentario(texto, idUsuario, idTweet);
        } catch (PersistentException e) {
            e.printStackTrace();
            return null;
        }
	}

	@Override
	public Tweet crearRetweet(int idUsuario, int idTweet, String texto) {
		Tweet retweet = null;
        try {
            retweet = _bd_twe.crearRetweet(idUsuario, idTweet, texto);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return retweet;
	}

	@Override
	public Tweet[] cargarTweetsGustados(int idUsuario) {
		Tweet[] tweets = null;
        try {
            tweets = _bd_twe.cargarTweetsGustados(idUsuario);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return tweets;
	}

	@Override
	public Tweet[] cargarTweetsPosteados(int idUsuario) {
		Tweet[] tweets = null;
        try {
            tweets = _bd_twe.cargarTweetsPosteados(idUsuario);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return tweets;
	}

	@Override
	public Tweet[] cargarTweetsConHashtag(String hashtag) {
		Tweet[] tweets = null;
        try {
            tweets = _bd_twe.cargarTweetsConHashtag(hashtag);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return tweets;
	}

	@Override
	public Tweet[] cargarTweetsMuro(int idUsuario) {
		Tweet[] tweets = null;
        try {
            tweets = _bd_twe.cargarTweetsMuro(idUsuario);
        } catch (PersistentException e) {
            e.printStackTrace();
        }
        return tweets;
	}

	@Override
	public Usuario[] cargarUsuariosRegistrado(int idUsuario) {
		Usuario[] usuarios = null;
		try {
			usuarios = _bd_usu.cargarUsuariosRegistrado(idUsuario);
		} catch (PersistentException e) {
			e.printStackTrace();
		}
		return usuarios;
	}

	@Override
	public Comentario[] cargarComentariosRegistrado(int idUsuario, int idTweet) {
		Comentario[] comentarios = null;
		try {
			comentarios = _bd_com.cargarComentariosRegistrado(idUsuario, idTweet);
		} catch (PersistentException e) {
			e.printStackTrace();
		}
		return comentarios;
	}

	@Override
	public int comprobarUsuario(String nombreUsuario, String correo) {
		return _bd_usu.comprobarUsuario(nombreUsuario, correo);
	}

	@Override
	public Contenido[] cargarContenidoTweet(int idTweet) {
		Contenido[] contenidos = null;
		try {
			contenidos = _bd_con.cargarContenidoTweet(idTweet);
		} catch (PersistentException e) {
			e.printStackTrace();
		}
		return contenidos;
	}

	@Override
	public Contenido[] cargarContenidoUsuario(int idUsuario) {
		Contenido[] contenidos = null;
		try {
			contenidos = _bd_con.cargarContenidoUsuario(idUsuario);
		} catch (PersistentException e) {
			e.printStackTrace();
		}
		return contenidos;
	}

	@Override
	public Tweet[] cargarMenciones(int idUsuario) {
		Tweet[] menciones = null;
		try {
			menciones = _bd_twe.cargarMenciones(idUsuario);
		} catch (PersistentException e) {
			e.printStackTrace();
		}
		return menciones;
	}

	@Override
	public Tweet[] cargarRetweets(int idUsuario) {
		Tweet[] retweets = null;
		try {
			retweets = _bd_twe.cargarRetweets(idUsuario);
		} catch(PersistentException e) {
			e.printStackTrace();
		}
		return retweets;
	}

	@Override
	public Usuario[] cargarSeguidores(int idUsuario) {
		Usuario[] seguidores = null;
		try {
			seguidores = _bd_usu.cargarSeguidores(idUsuario);
		} catch(PersistentException e) {
			e.printStackTrace();
		}
		return seguidores;
	}

	@Override
	public Comentario obtenerComentarioPorId(int idComentario) {
		Comentario comentario = null;
		try {
			comentario = _bd_com.obtenerComentarioPorId(idComentario);
		} catch (PersistentException e) {
			e.printStackTrace();
		}
		return comentario;
	}

	@Override
	public Usuario obtenerUsuarioPorCorreo(String correo) {
		Usuario usuario = null;
		try {
			usuario = _bd_usu.obtenerUsuarioPorCorreo(correo);
		} catch (PersistentException e) {
			e.printStackTrace();
		}
		return usuario;
	}
	

	
}
