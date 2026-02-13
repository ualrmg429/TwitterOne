package interfaz;

import java.util.Arrays;

import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.iUsuarioregistrado;

public class UsuarioUsuarioregistrado_item extends Usuario_item {
	// private event _seguir;
	public UsuarioUsuarioregistrado _usuarioUsuarioregistrado;
	// public Verpostsajenos _verpostsajenos; Esta clase ya no existe
	basededatos.Usuario usbd;
	public Verperfilajeno _verperfilajeno;
	public boolean seguido;

	public UsuarioUsuarioregistrado_item(UsuarioUsuarioregistrado _usuarioUsuarioregistrado, basededatos.Usuario usu) {
		super(_usuarioUsuarioregistrado, usu); // usu es el usuario del item
		this._usuarioUsuarioregistrado = _usuarioUsuarioregistrado;
		this.usu = _iUsuarioregistrado.obtenerUsuarioPorId(usu.getId_autenticado());
		this.getSeguir().setVisible(true);
		
		this.usbd = _iUsuarioregistrado.obtenerUsuarioPorId
				(this._usuarioUsuarioregistrado._verusuariosUsuarioregistrado._usuarioregistrado.u.getId_autenticado()); // Obtiene al actual

		
		this.seguido = Arrays.stream(usbd.seguidor_de.toArray())
			    .anyMatch(o -> ((basededatos.Usuario) o).getId_autenticado() == usu.getId_autenticado());
		
		if(seguido) {
			this.getSeguir().setText("Dejar de seguir");
		} else {
			this.getSeguir().setText("Seguir");
		}
		
		// componentes dinámicos
		this.getSeguir().addClickListener(event -> Seguir());
		this.getUsuarioLayout().addClickListener(event -> {
		        Verperfilajeno();  
		});
		
	}
	
	public void Seguir() {
		 // Actualiza en BD
	    _iUsuarioregistrado.seguir(usbd.getId_autenticado(), usu.getId_autenticado());

	    // RECARGA
	    usbd = _iUsuarioregistrado.obtenerUsuarioPorId(usbd.getId_autenticado());
	    // Alterna el estado local
	    seguido = !seguido;
	    this.getSeguir().setText(seguido ? "Dejar de seguir" : "Seguir");
	
	}

	public void Verperfilajeno() {
		this._verperfilajeno = new Verperfilajeno(this);
		this._usuario._verusuarios._usuarioregistrado.getOtroCasoLayout().as(VerticalLayout.class).removeAll();
		this._usuario._verusuarios._usuarioregistrado.getOtroCasoLayout().as(VerticalLayout.class).add(this._verperfilajeno);
	}
}