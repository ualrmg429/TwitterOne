package interfaz;

import java.util.Vector;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.BDPrincipal;
import basededatos.iInvitado;

public class HashtagAdministrador extends Hashtag {
	public VerhashtagsAdministrador _verhashtagsAdministrador;
	public Vector<HashtagAdministrador_item> _item = new Vector<HashtagAdministrador_item>();
	
	
	public HashtagAdministrador(VerhashtagsAdministrador _verhashtagsAdministrador) {
		super(_verhashtagsAdministrador);
		
		iInvitado _iInvitado = new BDPrincipal();
		this._verhashtagsAdministrador = _verhashtagsAdministrador;
		this.getPanel_hashtag().as(VerticalLayout.class).removeAll();
		
		basededatos.Hashtag[] hashtags = _iInvitado.cargarHashtags();
		
		for(int i = 0; i < hashtags.length; i++) {
			this.getPanel_hashtag().as(VerticalLayout.class).add
			(new HashtagAdministrador_item(this, _iUsuarioregistrado.obtenerHashtagPorNombre(hashtags[i].getNombre_hashtag())));
		}
	}
}