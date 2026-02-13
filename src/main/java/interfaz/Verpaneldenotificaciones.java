package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import vistas.VistaVerpaneldenotificaciones;

public class Verpaneldenotificaciones extends VistaVerpaneldenotificaciones{

	public Usuarioregistrado _usuarioregistrado;
	public Notificacion _notificacion;
	
	public Verpaneldenotificaciones(Usuarioregistrado usuarioregistrado) {
		_usuarioregistrado = usuarioregistrado;
		Notificacion(); // cargar todas por defecto
		
		// componentes dinámicos
		this.getMencionesB().addClickListener(event -> Vernotificacionesdemenciones());
		this.getSeguidoresB().addClickListener(event -> Vernotificacionesdeseguidores());
		this.getRetweetsB().addClickListener(event -> Vernotificacionesderetweets());
		this.getTodasB().addClickListener(event -> Vertodaslasnotificaciones());
	}

	public void Notificacion() {
		this._notificacion = new Notificacion(this, "todas");
		this.getListaNotificaciones().as(VerticalLayout.class).removeAll();
		this.getListaNotificaciones().as(VerticalLayout.class).add(this._notificacion);
	}

	public void Vernotificacionesdemenciones() {
		this._notificacion = new Notificacion(this, "mencion");
		this.getListaNotificaciones().as(VerticalLayout.class).removeAll();
		this.getListaNotificaciones().as(VerticalLayout.class).add(this._notificacion);
	}

	public void Vernotificacionesdeseguidores() {
		this._notificacion = new Notificacion(this, "seguidores");
		this.getListaNotificaciones().as(VerticalLayout.class).removeAll();
		this.getListaNotificaciones().as(VerticalLayout.class).add(this._notificacion);
	}

	public void Vernotificacionesderetweets() {
		this._notificacion = new Notificacion(this, "retweets");
		this.getListaNotificaciones().as(VerticalLayout.class).removeAll();
		this.getListaNotificaciones().as(VerticalLayout.class).add(this._notificacion);
	}

	public void Vertodaslasnotificaciones() {
		this._notificacion = new Notificacion(this, "todas");
		this.getListaNotificaciones().as(VerticalLayout.class).removeAll();
		this.getListaNotificaciones().as(VerticalLayout.class).add(this._notificacion);
	}
	
}