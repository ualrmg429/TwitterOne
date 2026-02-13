package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.iInvitado;

public class HashtagUsuarioregistrado extends Hashtag {
	public VerhashtagsUsuarioregistrado _verhashtagsUsuarioregistrado;
	public Vector<HashtagUsuarioregistrado_item> _item = new Vector<HashtagUsuarioregistrado_item>();
	
	public HashtagUsuarioregistrado(VerhashtagsUsuarioregistrado verhashtagsUsuarioregistrado) {
		super(verhashtagsUsuarioregistrado);
		
		iInvitado _iInvitado = new BDPrincipal();
		this._verhashtagsUsuarioregistrado = verhashtagsUsuarioregistrado;
		this.getPanel_hashtag().as(VerticalLayout.class).removeAll();
		
		basededatos.Hashtag[] hashtags = _iInvitado.cargarHashtags();
		
		for(int i = 0; i < hashtags.length; i++) {
			this.getPanel_hashtag().as(VerticalLayout.class).add
			(new HashtagUsuarioregistrado_item(this, _iUsuarioregistrado.obtenerHashtagPorNombre(hashtags[i].getNombre_hashtag())));
		}
		
	}
}