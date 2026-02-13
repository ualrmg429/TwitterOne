package interfaz;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.iUsuarioregistrado;
import basededatos.BDPrincipal;
import vistas.VistaNotificacin;

public class Notificacion extends VistaNotificacin {
	//	 public Vernotificaciones _vernotificaciones;
	public Verpaneldenotificaciones _verpaneldenotificaciones;
	public Vector<Notificacion_item> _item = new Vector<Notificacion_item>();
	private iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();


	public Notificacion(Verpaneldenotificaciones verpaneldenotificaciones, String tipo) {
		_verpaneldenotificaciones = verpaneldenotificaciones;
		int id = verpaneldenotificaciones._usuarioregistrado.u.getId_autenticado();

		VerticalLayout panel = this.getPanel_notificacion().as(VerticalLayout.class);
		panel.removeAll(); // Asegura que esté limpio

		switch (tipo) {
		case "mencion":
			for (var m : _iUsuarioregistrado.cargarMenciones(id)) {
				panel.add(new Notificacion_item(this, _iUsuarioregistrado.obtenerTweetPorId(m.getId_publicacion()), "mencion"));
			}
			break;

		case "retweets":
			for (var r : _iUsuarioregistrado.cargarRetweets(id)) {
				panel.add(new Notificacion_item(this, _iUsuarioregistrado.obtenerTweetPorId(r.getId_publicacion()), "retweets"));
			}
			break;

		case "seguidores":
			for (var s : _iUsuarioregistrado.cargarSeguidores(id)) {
				panel.add(new Notificacion_item(this, _iUsuarioregistrado.obtenerUsuarioPorId(s.getId_autenticado())));
			}
			break;

		case "todas":
		default:
			for (var m : _iUsuarioregistrado.cargarMenciones(id)) {
				panel.add(new Notificacion_item(this, _iUsuarioregistrado.obtenerTweetPorId(m.getId_publicacion()), "mencion"));
			}
			for (var r : _iUsuarioregistrado.cargarRetweets(id)) {
				panel.add(new Notificacion_item(this, _iUsuarioregistrado.obtenerTweetPorId(r.getId_publicacion()), "retweets"));
			}
			for (var s : _iUsuarioregistrado.cargarSeguidores(id)) {
				panel.add(new Notificacion_item(this, _iUsuarioregistrado.obtenerUsuarioPorId(s.getId_autenticado())));
			}
			break;
		}
	}


}