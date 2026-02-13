package basededatos;

import java.util.Vector;

import org.orm.PersistentException;
import org.orm.PersistentTransaction;

import basededatos.Hashtag;

public class BD_Hashtags {
	public BDPrincipal _bd_prin_has;
	public java.util.Vector<Hashtag> _contiene_hashtags = new Vector<Hashtag>();


	public Hashtag[] cargarHashtags() {
		PersistentTransaction t = null;
		try {
			t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
			Hashtag[] hashtags = HashtagDAO.listHashtagByQuery(null, null);
			t.commit();
			return hashtags;
		} catch (Exception e) {
			if (t != null) {
				try { t.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
			}
			e.printStackTrace();
			return new Hashtag[0];
		}
	}

	public Hashtag subirHashtag(String nombre) throws PersistentException {
		PersistentTransaction t = null;
		try {
			t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();
			
			Hashtag nuevoHashtag = HashtagDAO.createHashtag();
			nuevoHashtag.setNombre_hashtag(nombre);
			HashtagDAO.save(nuevoHashtag);
			
			t.commit();
			return nuevoHashtag;
		} catch (Exception e) {
			if (t != null) {
				try { t.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
			}
			throw new PersistentException("Error al subir hashtag: " + nombre, e);
		}
	}
	
	
	public Hashtag obtenerHashtagPorNombre(String nombre) throws PersistentException {
		PersistentTransaction t = null;
		try {
			t = ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().getSession().beginTransaction();

			// Buscar hashtags cuyo nombre coincida exactamente
			Hashtag[] resultado = HashtagDAO.listHashtagByQuery("nombre_hashtag = '" + nombre + "'", null);

			t.commit();

			if (resultado != null && resultado.length > 0) {
				resultado[0].tiene.size();
				return resultado[0];  // Retorna el primero encontrado
			} else {
				return null;  // No encontrado
			}
		} catch (Exception e) {
			if (t != null) {
				try { t.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
			}
			throw new PersistentException("Error al obtener hashtag por nombre: " + nombre, e);
		}
	}
}