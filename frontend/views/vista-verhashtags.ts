import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-verhashtags')
export class VistaVerhashtags extends LitElement {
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
 <vaadin-vertical-layout theme="spacing" style="width: 100%; height: 15%; align-items: center; justify-content: center; margin-top: var(--lumo-space-l);">
  <h1 id="tendenciaL">Tendencia</h1>
 </vaadin-vertical-layout>
 <vaadin-vertical-layout theme="spacing" id="listaHashtagLayout" style="width: 100%; height: 85%; align-items: stretch;"></vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
