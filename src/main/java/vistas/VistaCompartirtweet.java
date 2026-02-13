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

@Tag("vista-compartirtweet")
@JsModule("./views/vista-compartirtweet.ts")
public class VistaCompartirtweet extends LitTemplate {

	@Id("fotoPerfil_Retweet")
	private Image fotoPerfil_Retweet;
	@Id("contenidoRetweet")
	private TextArea contenidoRetweet;
	@Id("compartirB")
	private Button compartirB;
	@Id("tweetCompartirLayout")
	private Element tweetCompartirLayout;
	@Id("cerrarLayout")
	private Element cerrarLayout;

	public VistaCompartirtweet() {
        // You can initialise any data required for the connected UI components here.
    }

	public Image getFotoPerfil_Retweet() {
		return fotoPerfil_Retweet;
	}

	public void setFotoPerfil_Retweet(Image fotoPerfil_Retweet) {
		this.fotoPerfil_Retweet = fotoPerfil_Retweet;
	}

	public TextArea getContenidoRetweet() {
		return contenidoRetweet;
	}

	public void setContenidoRetweet(TextArea contenidoRetweet) {
		this.contenidoRetweet = contenidoRetweet;
	}

	public Button getCompartirB() {
		return compartirB;
	}

	public void setCompartirB(Button compartirB) {
		this.compartirB = compartirB;
	}

	public Element getTweetCompartirLayout() {
		return tweetCompartirLayout;
	}

	public void setTweetCompartirLayout(Element tweetCompartirLayout) {
		this.tweetCompartirLayout = tweetCompartirLayout;
	}

	public Element getCerrarLayout() {
		return cerrarLayout;
	}

	public void setCerrarLayout(Element cerrarLayout) {
		this.cerrarLayout = cerrarLayout;
	}
	
	
	

}