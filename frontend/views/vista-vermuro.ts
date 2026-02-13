import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-vermuro')
export class VistaVermuro extends LitElement {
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
<vaadin-vertical-layout theme="spacing" style="width: 100%; height: 100%; align-items: stretch;" id="muroLayout">
 <vaadin-vertical-layout style="height: 15%; width: 100%; align-items: center; justify-content: center; align-self: stretch; margin-top: var(--lumo-space-l);">
  <h1 id="muroTitulo">Tu muro </h1>
 </vaadin-vertical-layout>
 <vaadin-vertical-layout id="listaTweetsMuro" style="align-self: stretch; flex-grow: 0; height: 85%; width: 100%;"></vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
