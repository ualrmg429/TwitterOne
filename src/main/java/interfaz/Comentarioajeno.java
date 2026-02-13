package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.iInvitado;
import basededatos.iUsuarioregistrado;

// Nota: Extiende de Comentario manualmente, por algun motivo extendia de "Comentariopropio", que no existe en el diagrama
public class Comentarioajeno extends Comentario {
	public Tweetajeno_item _tweetajeno;
	public Tweetpropio_item _tweetpropio;
	public VercomentariosUsuarioregistrado _vercomentariosUsuarioregistrado;
	public Vector<Comentarioajeno_item> _item = new Vector<Comentarioajeno_item>();
	
	public Comentarioajeno(VercomentariosUsuarioregistrado _vercomentariosUsuarioregistrado) {
		super(_vercomentariosUsuarioregistrado);
		
		iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
		this._vercomentariosUsuarioregistrado = _vercomentariosUsuarioregistrado;
		
		basededatos.Tweet tweet = null;
		if(this._vercomentariosUsuarioregistrado._tweetpropio != null) {
			tweet = this._vercomentariosUsuarioregistrado._tweetpropio.t;
		} else if(this._vercomentariosUsuarioregistrado._tweetajeno != null) {
			tweet = this._vercomentariosUsuarioregistrado._tweetajeno.t;
		}
		
		basededatos.Comentario[] comentarios = _iUsuarioregistrado.cargarComentariosRegistrado
				(Usuarioregistrado.huecoUsuarioRegistrado.instancia.u.getId_autenticado(),
						tweet.getId_publicacion());
		
		for(int i = 0; i < comentarios.length; i++) {
			if(comentarios[i].getEs_de().getId_autenticado() == 
					Usuarioregistrado.huecoUsuarioRegistrado.instancia.u.getId_autenticado()) {
				this.getPanelComentario().as(VerticalLayout.class).add
				(new Comentario_item(this, _iInvitado.obtenerComentarioPorId(comentarios[i].getId_publicacion())));
			} else {
				this.getPanelComentario().as(VerticalLayout.class).add
				(new Comentarioajeno_item(this, _iInvitado.obtenerComentarioPorId(comentarios[i].getId_publicacion())));
			}
			
		}
		
	}
}
