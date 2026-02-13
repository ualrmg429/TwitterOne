package interfaz;


import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.iInvitado;
import vistas.VistaComentario;

public class Comentario extends VistaComentario {
	
	// private Label _comentariosTitL;
	public Vercomentarios _vercomentarios;
	public Vector<Comentario_item> _item = new Vector<Comentario_item>();
	protected iInvitado _iInvitado = new BDPrincipal();
	
	public Comentario(Vercomentarios _vercomentarios) {
		
		
		this._vercomentarios = _vercomentarios;
		this.getPanelComentario().as(VerticalLayout.class).removeAll();
		
		basededatos.Comentario[] comentarios = _iInvitado.cargarComentarios(this._vercomentarios._tweet.t.getId_publicacion());
		
		for(int i = 0; i < comentarios.length; i++) {
			this.getPanelComentario().as(VerticalLayout.class).add
			(new Comentario_item(this, _iInvitado.obtenerComentarioPorId(comentarios[i].getId_publicacion())));
		}
	}
	
	public Comentario(VercomentariosAdministrador _vercomentariosAdministrador) {
		this._vercomentarios = _vercomentariosAdministrador;
	}
	
	public Comentario(VercomentariosUsuarioregistrado _vercomenUsuarioregistrado) {
		this._vercomentarios = _vercomenUsuarioregistrado;
	}
}