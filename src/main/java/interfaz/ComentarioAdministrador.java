package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.iInvitado;

public class ComentarioAdministrador extends Comentario {
	public VercomentariosAdministrador _vercomentariosAdministrador;
	public Vector<ComentarioAdministrador_item> _item = new Vector<ComentarioAdministrador_item>();
	
	public ComentarioAdministrador(VercomentariosAdministrador _vercomentariosAdministrador) {
		super(_vercomentariosAdministrador);
		this._vercomentariosAdministrador = _vercomentariosAdministrador;
		this.getPanelComentario().as(VerticalLayout.class).removeAll();
		
		basededatos.Comentario[] comentarios = _iInvitado.cargarComentarios(this._vercomentariosAdministrador._tweetAdministrador.t.getId_publicacion());
		
		for(int i = 0; i < comentarios.length; i++) {
			this.getPanelComentario().as(VerticalLayout.class).add
			(new ComentarioAdministrador_item(this, _iInvitado.obtenerComentarioPorId(comentarios[i].getId_publicacion())));
		}
	}
}