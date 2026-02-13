package basededatos;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Vector;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.orm.PersistentException;
import org.orm.PersistentSession;
import org.orm.PersistentTransaction;
import org.vaadin.twitterone.AppConstants;

public class BD_Usuarios {
	public BDPrincipal _bd_prin_usu;
	public java.util.Vector<Usuario> _contiene_usuarios = new Vector<Usuario>();


	public Usuario[] cargarUsuarios() throws PersistentException {
	    PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
	    Usuario[] usuariosArray = new Usuario[0];
	    try {
	        String hql = "FROM basededatos.Usuario";
	        Query query = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().createQuery(hql);
	        @SuppressWarnings("unchecked")
	        List<Usuario> usuarios = query.list();
	        usuariosArray = usuarios.toArray(new Usuario[usuarios.size()]);
	        t.commit();
	    } catch(Exception e) {
	        t.rollback();
	        e.printStackTrace();
	    } finally {
	    	ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	    }
	    return usuariosArray;
	}

	
	public void eliminarUsuario(int id) throws PersistentException {
        PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
        try {
            Usuario usuario = UsuarioDAO.getUsuarioByORMID(id);
            if (usuario != null) {
                UsuarioDAO.deleteAndDissociate(usuario);
            }
            t.commit();
        } catch(Exception e) {
            t.rollback();
            e.printStackTrace();
        } finally {
        	ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
        }
    }

	public void banear(int idUsuario, int tiempo) throws PersistentException {
        PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
        try {
            Usuario usuario = UsuarioDAO.getUsuarioByORMID(idUsuario);
            if (usuario != null) {
                usuario.setTiempoBaneo(tiempo == -2 ? 0 : tiempo);
                UsuarioDAO.save(usuario);
                ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().flush(); // <- AÑADE ESTO
            }
            t.commit();
        } catch(Exception e) {
            t.rollback();
            e.printStackTrace();
        } finally {
        	ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
        }
    }

	public void seguir(int idSeguidor, int idSeguido) throws PersistentException {
	    PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
	    try {
	        Usuario seguidor = UsuarioDAO.getUsuarioByORMID(idSeguidor);
	        Usuario seguido = UsuarioDAO.getUsuarioByORMID(idSeguido);

	        if (seguidor != null && seguido != null) {
	            if (seguidor.seguidor_de.contains(seguido)) {
	                // Ya lo sigue → dejar de seguir
	                seguidor.seguidor_de.remove(seguido);
	                seguido.seguido_por.remove(seguidor);
	            } else {
	                // No lo sigue → seguir
	                seguidor.seguidor_de.add(seguido);
	                seguido.seguido_por.add(seguidor);
	            }

	            UsuarioDAO.save(seguidor);
	            UsuarioDAO.save(seguido);
	        }

	        t.commit();
	    } catch(Exception e) {
	        t.rollback();
	        e.printStackTrace();
	    } finally {
	        ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	    }
	}

	public void bloquear(int idBloqueador, int idBloqueado) throws PersistentException {
	    PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
	    try {
	        Usuario bloqueador = UsuarioDAO.getUsuarioByORMID(idBloqueador);
	        Usuario bloqueado = UsuarioDAO.getUsuarioByORMID(idBloqueado);

	        if (bloqueador != null && bloqueado != null) {
	            if (bloqueador.bloquea_a.contains(bloqueado)) {
	                // Ya lo tiene bloqueado → desbloquear
	                bloqueador.bloquea_a.remove(bloqueado);
	                bloqueado.bloqueado_por.remove(bloqueador);
	            } else {
	                // Bloquear al usuario
	                bloqueador.bloquea_a.add(bloqueado);
	                bloqueado.bloqueado_por.add(bloqueador);

	                // Eliminar seguimiento en ambas direcciones si existía
	                if (bloqueador.seguidor_de.contains(bloqueado)) {
	                    bloqueador.seguidor_de.remove(bloqueado);
	                    bloqueado.seguidor_de.remove(bloqueador);
	                }

	                if (bloqueado.seguidor_de.contains(bloqueador)) {
	                    bloqueado.seguidor_de.remove(bloqueador);
	                    bloqueador.seguidor_de.remove(bloqueado);
	                }
	            }

	            UsuarioDAO.save(bloqueador);
	            UsuarioDAO.save(bloqueado);
	        }

	        t.commit();
	    } catch(Exception e) {
	        t.rollback();
	        e.printStackTrace();
	    } finally {
	        ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	    }
	}

	public Usuario obtenerUsuarioPorNombre(String nombre) throws PersistentException {
        PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
        Usuario usuario = null;
        try {
            String hql = "FROM basededatos.Usuario WHERE nick = :nombre";
            Query query = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().createQuery(hql);
            query.setParameter("nombre", nombre);
            usuario = (Usuario) query.uniqueResult();
            t.commit();
        } catch(Exception e) {
            t.rollback();
            e.printStackTrace();
        } finally {
        	ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
        }
        return usuario;
    }

	public Usuario login(String nombre, String password) throws PersistentException {
		PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
		Usuario usuario = null;
		try {
			String hql = "FROM basededatos.Usuario WHERE (nombre_usuario = :input OR correo = :input) AND contrasena = :password";
			Query query = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().createQuery(hql);
			query.setParameter("input", nombre);
			query.setParameter("password", password);
			usuario = (Usuario) query.uniqueResult();
			t.commit();
		} catch (Exception e) {
			t.rollback();
			e.printStackTrace();
		} finally {
			ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
		}
		return usuario;
    }
	
	// Actualizar en vpp
	public Usuario registrar(String nick, String nombre, String correo, String password, String descripcion) throws PersistentException {
	    PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
	    Usuario usuario = null;

	    try {

	    	if (nick == null || nick.isEmpty()) {
	            nick = ""; // ej: user1659876543210
	        }

	        // Validación de nombre vacío si no se proporciona
	        if (nombre == null || nombre.isEmpty()) {
	            nombre = "user" + System.currentTimeMillis(); // ej: user1659876543210
	        }

	        // Validación de descripción vacía si no se proporciona
	        if (descripcion == null) {
	            descripcion = "";
	        }

	        // Validación de contraseña para login por Google
	        if (password == null || password.isEmpty()) {
	            password = "GOOGLE_LOGIN";
	        }
        
	        // Comprobación de nombre duplicado
	        String hqlNombre = "FROM basededatos.Usuario WHERE nombre_usuario = :nombre";
	        Query queryNombre = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().createQuery(hqlNombre);
	        queryNombre.setParameter("nombre", nombre);
	        if (!queryNombre.list().isEmpty()) {

	            System.err.println("Error: Ya existe un usuario con ese nombre de usuario.");
	            t.rollback();
	            return null;
	        }

	        // Comprobación de correo duplicado
	        String hqlCorreo = "FROM basededatos.Usuario WHERE correo = :correo";
	        Query queryCorreo = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().createQuery(hqlCorreo);
	        queryCorreo.setParameter("correo", correo);
	        if (!queryCorreo.list().isEmpty()) {
	            System.err.println("Error: Ya existe un usuario con ese correo electrónico.");
	            t.rollback();
	            return null;
	        }

	        // Crear usuario
	        usuario = UsuarioDAO.createUsuario();
	        usuario.setNick(nick);
	        usuario.setNombre_usuario(nombre);
	        usuario.setContrasena(password);
	        usuario.setCorreo(correo);
	        usuario.setDescripcion((descripcion == null || descripcion.trim().isEmpty()) ? "¡Hola! Soy nuevo en la red." : descripcion.trim());
	        usuario.setFecha_registro(new Date());
	
	        // Guardar usuario
	        UsuarioDAO.save(usuario);

	        // Confirmar todo
	        t.commit();

	        // Recargar desde la base de datos si quieres obtener valores sincronizados
	        return UsuarioDAO.getUsuarioByORMID(usuario.getId_autenticado());

	    } catch (Exception e) {
	        if (t != null) t.rollback();
	        e.printStackTrace();
	        return null;
	    } finally {
	        ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	    }
	}

	// Editar perfil ACTUALIZAR EN VPP
	public void editarPerfil(String nick, String nombre, String descripcion, int idUsuario, String contrasena) throws PersistentException {
	    PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
	    try {
	        Usuario usuario = UsuarioDAO.getUsuarioByORMID(idUsuario);
	        if (usuario != null) {
	        	
	        	if(contrasena != null && !contrasena.isEmpty()) { // recuperar contraseña
	        		usuario.setContrasena(contrasena);
	        	} else {
	        		// Actualizar campos básicos
		            if (nick != null) {
		                usuario.setNick(nick.isEmpty() ? "" : nick);
		            } 
		            
		            if (nombre != null && !nombre.isEmpty()) {
		                usuario.setNombre_usuario(nombre);
		            }
		            
		            if (descripcion != null) {
		                usuario.setDescripcion(descripcion.isEmpty() ? "" : descripcion);
		            }
		           
	        	}
	        	
	            UsuarioDAO.save(usuario);
	            t.commit();
	        }
	    } catch(Exception e) {
	        t.rollback();
	        throw new PersistentException("Error al editar perfil: " + e.getMessage(), e);
	    } finally {
	        ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
	    }
	}

    public Usuario obtenerUsuarioPorId(int idUsuario) throws PersistentException {
        PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
        Usuario usuario = null;
        try {
            usuario = UsuarioDAO.getUsuarioByORMID(idUsuario);

            // Forzar carga de la colección antes de cerrar sesión
            if (usuario != null) {
            	usuario.seguido_por.size();
                usuario.seguidor_de.size();
                usuario.bloquea_a.size();
                usuario.bloqueado_por.size();
            }

            t.commit();
        } catch(Exception e) {
            t.rollback();
            e.printStackTrace();
        } finally {
            ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
        }
        return usuario;
    }
    
    public Usuario[] cargarUsuariosRegistrado(int idUsuario) throws PersistentException {
    	PersistentSession session = null;
        PersistentTransaction transaction = null;
        Usuario[] resultado = new Usuario[0];

        try {
            session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();
            transaction = session.beginTransaction();

            String hql = """
            		SELECT u
            		FROM basededatos.Usuario u
            		WHERE u.id_autenticado != :idUsuario
            		AND u.id_autenticado NOT IN (
            			SELECT bloqueador.id_autenticado
            			FROM basededatos.Usuario bloqueador
            			JOIN bloqueador.ORM_bloquea_a bloqueado
            			WHERE bloqueado.id_autenticado = :idUsuario
            		)
            		ORDER BY size(u.ORM_seguido_por) DESC
            	""";

            @SuppressWarnings("unchecked")
            List<Usuario> sugerencias = session.createQuery(hql)
                                               .setParameter("idUsuario", idUsuario)
                                               .list();

            resultado = sugerencias.toArray(new Usuario[sugerencias.size()]);

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
        }

        return resultado;
    }
    
    public Usuario[] cargarSeguidores(int idUsuario) throws PersistentException {
        PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
        List<Usuario> seguidoresList = new ArrayList<>();

        try {
            Usuario usuario = UsuarioDAO.loadUsuarioByORMID(idUsuario);
            if (usuario == null) {
                throw new PersistentException("Usuario no encontrado con id: " + idUsuario);
            }

            // Forzar la carga de la colección seguido_por
            usuario.seguido_por.size(); 

            // Convertir a lista
            for (Usuario u : usuario.seguido_por.toArray()) {
                seguidoresList.add(u);
            }

            // Aquí podrías ordenar si los usuarios tuvieran una fecha de seguimiento, pero si no, se omite

            t.commit();
        } catch (Exception e) {
            t.rollback();
            throw new PersistentException(e);
        } finally {
            ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
        }

        return seguidoresList.toArray(new Usuario[0]);
    }
    
//    public int contarSeguidores(int idUsuario) {
//    	
//    }
//    
//    public int contarSeguidos(int idUsuario) {
//    	
//    }
    
    /**
     * Comprueba si el usuario o correo esta duplicado antes de poder
     * hacer un registro o edición.
     */
    public int comprobarUsuario(String nombreUsuario, String correo) {
        int resultado = 0;
        PersistentSession session = null;

        try {
            session = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession();

            // Comprobar nombre de usuario
            String hqlNombre = "SELECT 1 FROM basededatos.Usuario WHERE nombre_usuario = :nombre";
            boolean nombreExiste = !session.createQuery(hqlNombre)
                                         .setParameter("nombre", nombreUsuario)
                                         .list()
                                         .isEmpty();

            // Comprobar correo
            String hqlCorreo = "SELECT 1 FROM basededatos.Usuario WHERE correo = :correo";
            boolean correoExiste = !session.createQuery(hqlCorreo)
                                           .setParameter("correo", correo)
                                           .list()
                                           .isEmpty();

            if (nombreExiste && correoExiste) {
                resultado = 3;
            } else if (nombreExiste) {
                resultado = 1;
            } else if (correoExiste) {
                resultado = 2;
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
				ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
			} catch (PersistentException e) {
				e.printStackTrace();
			}
        }

        return resultado;
    }
    
	
    public Usuario obtenerUsuarioPorCorreo(String correo) throws PersistentException {
        PersistentTransaction t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
        Usuario usuario = null;
        try {
            String hql = "FROM basededatos.Usuario WHERE correo = :correo";
            Query query = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().createQuery(hql);
            query.setParameter("correo", correo);
            usuario = (Usuario) query.uniqueResult();
            t.commit();
        } catch (Exception e) {
            t.rollback();
            e.printStackTrace();
        } finally {
            ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
        }
        return usuario;
    }
    
}