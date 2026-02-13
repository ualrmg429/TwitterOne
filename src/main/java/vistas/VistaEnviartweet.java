package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.dom.Element;

@Tag("vista-enviartweet")
@JsModule("./views/vista-enviartweet.ts")
public class VistaEnviartweet extends LitTemplate {

	@Id("postearB")
	private Button postearB;
	@Id("contenidoTweet")
	private TextArea contenidoTweet;
	@Id("cerrar")
	private Element cerrar;
	@Id("fotoPerfil_Postear")
	private Element fotoPerfil_Postear;
	public VistaEnviartweet() {
        // You can initialise any data required for the connected UI components here.
    }


	public Button getPostearB() {
		return postearB;
	}

	public void setPostearB(Button postearB) {
		this.postearB = postearB;
	}

	public TextArea getContenidoTweet() {
		return contenidoTweet;
	}

	public void setContenidoTweet(TextArea contenidoTweet) {
		this.contenidoTweet = contenidoTweet;
	}

	public Element getFotoPerfil_Postear() {
		return fotoPerfil_Postear;
	}

	public void setFotoPerfil_Postear(Element fotoPerfil_Postear) {
		this.fotoPerfil_Postear = fotoPerfil_Postear;
	}


	public Element getCerrar() {
		return cerrar;
	}


	public void setCerrar(Element cerrar) {
		this.cerrar = cerrar;
	}
	
	
	

}