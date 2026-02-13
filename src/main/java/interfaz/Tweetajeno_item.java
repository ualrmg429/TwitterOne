package interfaz;
import org.vaadin.twitterone.MainView;
import org.vaadin.twitterone.MainView.Pantalla;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.Tweet;
import basededatos.Usuario;
import interfaz.Usuarioregistrado.huecoUsuarioRegistrado;

public class Tweetajeno_item extends Tweetpropio_item {
	

	// private event _darmegusta;
	// private Button _compartirTweetB;
	public Tweetajeno _tweetajeno;
	public Comentarioajeno _comentarioajeno;
	public Compartirtweet _compartirtweet;
	public Comentario _comentario; // cambiada manualmente (comentario propio ya no existe)
	public boolean meGusta = false;

	public Tweetajeno_item(Tweetajeno _tweetajeno, basededatos.Tweet t) {
		super(_tweetajeno, t);
		this.t = t;
		this._tweetajeno = _tweetajeno; 
		Usuario[] usuarios = t.recibe_me_gusta_de.toArray();
		for (int i = 0; i < usuarios.length; i++) {
		    basededatos.Usuario u = (basededatos.Usuario) usuarios[i];
		    if (u.getId_autenticado() == huecoUsuarioRegistrado.instancia.u.getId_autenticado()) {
		        meGusta = true;
		        break;
		    }
		}		

		// componentes dinámicos
		this.getMeGustaVL().as(VerticalLayout.class).addClickListener(event -> Darmegusta());
		this.getRetweetVL().as(VerticalLayout.class).addClickListener(event -> Compartirtweet());
		this.getFotoPerfil_Tweet().as(VerticalLayout.class).addClickListener(event -> {
			VerticalLayout layout = huecoUsuarioRegistrado.instancia.getOtroCasoLayout().as(VerticalLayout.class);
			this._verperfilajeno = new Verperfilajeno(this);
			layout.removeAll();
			layout.add(this._verperfilajeno);
			huecoUsuarioRegistrado.Anterior = this._verperfilajeno;
		});
		
		this.getMeGustaVL().as(VerticalLayout.class).removeAll();
		Image heartIcon = new Image("icons/meGusta" + (meGusta ? "Dado" : "") + ".svg", "Heart icon");
		heartIcon.setWidth("100%");
		this.getMeGustaVL().as(VerticalLayout.class).add(heartIcon);

	}
	
	public Tweetajeno_item(Tweetpropio tweet, basededatos.Tweet t) {
		super(tweet, t);
		this.t = t;
		this._tweet = tweet;
		Usuario[] usuarios = t.recibe_me_gusta_de.toArray();
		for (int i = 0; i < usuarios.length; i++) {
		    basededatos.Usuario u = (basededatos.Usuario) usuarios[i];
		    if (u.getId_autenticado() == huecoUsuarioRegistrado.instancia.u.getId_autenticado()) {
		        meGusta = true;
		        break;
		    }
		}		

		// componentes dinámicos
		this.getMeGustaVL().as(VerticalLayout.class).addClickListener(event -> Darmegusta());
		this.getRetweetVL().as(VerticalLayout.class).addClickListener(event -> Compartirtweet());
		this.getFotoPerfil_Tweet().as(VerticalLayout.class).addClickListener(event -> {
			VerticalLayout layout = huecoUsuarioRegistrado.instancia.getOtroCasoLayout().as(VerticalLayout.class);
			this._verperfilajeno = new Verperfilajeno(this);
			layout.removeAll();
			layout.add(this._verperfilajeno);
			huecoUsuarioRegistrado.Anterior = this._verperfilajeno;
		});
		
		this.getMeGustaVL().as(VerticalLayout.class).removeAll();
		Image heartIcon = new Image("icons/meGusta" + (meGusta ? "Dado" : "") + ".svg", "Heart icon");
		heartIcon.setWidth("100%");
		this.getMeGustaVL().as(VerticalLayout.class).add(heartIcon);
	}
	
	public Tweetajeno_item(interfaz.Tweet tweet, basededatos.Tweet t) {
		super(tweet, t);
		this.t = t;
		this._tweet = tweet;
		Usuario[] usuarios = t.recibe_me_gusta_de.toArray();
		for (int i = 0; i < usuarios.length; i++) {
		    basededatos.Usuario u = (basededatos.Usuario) usuarios[i];
		    if (u.getId_autenticado() == huecoUsuarioRegistrado.instancia.u.getId_autenticado()) {
		        meGusta = true;
		        break;
		    }
		}		
		// componentes dinámicos
		this.getMeGustaVL().as(VerticalLayout.class).addClickListener(event -> Darmegusta());
		this.getRetweetVL().as(VerticalLayout.class).addClickListener(event -> Compartirtweet());
		this.getFotoPerfil_Tweet().as(VerticalLayout.class).addClickListener(event -> {
			VerticalLayout layout = huecoUsuarioRegistrado.instancia.getOtroCasoLayout().as(VerticalLayout.class);
			this._verperfilajeno = new Verperfilajeno(this);
			layout.removeAll();
			layout.add(this._verperfilajeno);
			huecoUsuarioRegistrado.Anterior = this._verperfilajeno;
		});
		
		this.getMeGustaVL().as(VerticalLayout.class).removeAll();
		Image heartIcon = new Image("icons/meGusta" + (meGusta ? "Dado" : "") + ".svg", "Heart icon");
		heartIcon.setWidth("100%");
		this.getMeGustaVL().as(VerticalLayout.class).add(heartIcon);
	}

	public void Darmegusta() {
		huecoUsuarioRegistrado.instancia._iUsuarioregistrado.darMeGustaTweet(huecoUsuarioRegistrado.instancia.u.getId_autenticado(), t.getId_publicacion());
		meGusta = !meGusta; 
		this.getMeGustaVL().as(VerticalLayout.class).removeAll();
		Image heartIcon = new Image("icons/meGusta" + (meGusta ? "Dado" : "") + ".svg", "Heart icon");
		heartIcon.setWidth("100%");
		this.getMeGustaVL().as(VerticalLayout.class).add(heartIcon);
		this.getMeGustaTweetL().setText(Integer.parseInt(this.getMeGustaTweetL().getText()) + (meGusta ? + 1 : -1) + "");

	}

	public void Compartirtweet() {
		this._compartirtweet = new Compartirtweet(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._compartirtweet);		
	}

}