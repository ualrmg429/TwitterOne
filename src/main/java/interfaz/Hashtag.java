package interfaz;

import java.util.Vector;


import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.iUsuarioregistrado;
import basededatos.iInvitado;
import basededatos.BDPrincipal;
import vistas.VistaHashtag;

public class Hashtag extends VistaHashtag{
	public Verhashtags _verhashtags;
	public Vector<Hashtag_item> _item = new Vector<Hashtag_item>();
	protected iInvitado _iInvitado = new BDPrincipal();
	protected iUsuarioregistrado _iUsuarioregistrado = new BDPrincipal();
	
	public Hashtag(Verhashtags verhashtags) {
		
		
		
		_verhashtags = verhashtags;
		this.getPanel_hashtag().as(VerticalLayout.class).removeAll();
	
		basededatos.Hashtag[] hashtags = _iInvitado.cargarHashtags();
		
		for(int i = 0; i < hashtags.length; i++) {
			this.getPanel_hashtag().as(VerticalLayout.class).add
			(new Hashtag_item(this, _iUsuarioregistrado.obtenerHashtagPorNombre(hashtags[i].getNombre_hashtag())));
		}
	}
	
	public Hashtag(VerhashtagsUsuarioregistrado verhashtagsUsuarioregistrado) {
		this._verhashtags = verhashtagsUsuarioregistrado;
	}
	
	public Hashtag(VerhashtagsAdministrador verhashtagsAdministrador) {
		this._verhashtags = verhashtagsAdministrador;
	}
	
	
}