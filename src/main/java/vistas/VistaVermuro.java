package vistas;

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.littemplate.LitTemplate;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.template.Id;
import com.vaadin.flow.dom.Element;

@Tag("vista-vermuro")
@JsModule("./views/vista-vermuro.ts")
public class VistaVermuro extends LitTemplate {

    @Id("muroTitulo")
	private H1 muroTitulo;
	@Id("listaTweetsMuro")
	private Element listaTweetsMuro;
	@Id("muroLayout")
	private Element muroLayout;

	public VistaVermuro() {
        // You can initialise any data required for the connected UI components here.
    }

	public H1 getMuroTitulo() {
		return muroTitulo;
	}

	public void setMuroTitulo(H1 muroTitulo) {
		this.muroTitulo = muroTitulo;
	}

	public Element getListaTweetsMuro() {
		return listaTweetsMuro;
	}

	public void setListaTweetsMuro(Element listaTweetsMuro) {
		this.listaTweetsMuro = listaTweetsMuro;
	}

	public Element getMuroLayout() {
		return muroLayout;
	}

	public void setMuroLayout(Element muroLayout) {
		this.muroLayout = muroLayout;
	}
	
	

}