package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.component.html.H1;

@Tag("vista-verhashtags")
@JsModule("./views/vista-verhashtags.ts")
public class VistaVerhashtags extends LitTemplate {

    @Id("listaHashtagLayout")
	private Element listaHashtagLayout;
	@Id("tendenciaL")
	private H1 tendenciaL;

	public VistaVerhashtags() {
        // You can initialise any data required for the connected UI components here.
    }

	public Element getListaHashtagLayout() {
		return listaHashtagLayout;
	}

	public void setListaHashtagLayout(Element listaHashtagLayout) {
		this.listaHashtagLayout = listaHashtagLayout;
	}

	public H1 getTendenciaL() {
		return tendenciaL;
	}

	public void setTendenciaL(H1 tendenciaL) {
		this.tendenciaL = tendenciaL;
	}
	
	

}