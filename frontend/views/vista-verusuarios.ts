import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';

@customElement('vista-verusuarios')
export class VistaVerusuarios extends LitElement {
  static get styles() {
    return css`
      :host {
          display: block;
          height: 100%;
      }
      `;
  }

  render() {
    return html`
<vaadin-vertical-layout style="width: 100%; height: 100%; position: absolute;">
 <vaadin-vertical-layout theme="spacing" style="width: 100%; height: 15%; justify-content: center; align-items: center; margin-top: var(--lumo-space-l);">
  <h1 id="listaUsuarioTituloL">Cuentas destacadas</h1>
 </vaadin-vertical-layout>
 <vaadin-horizontal-layout theme="spacing" id="listaUsuariosLayout" style="height: 85%; width: 100%; align-self: stretch; flex-shrink: 0; flex-grow: 1;"></vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
