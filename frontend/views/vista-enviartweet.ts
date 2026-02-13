import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/text-area/src/vaadin-text-area.js';

@customElement('vista-enviartweet')
export class VistaEnviartweet extends LitElement {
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
<vaadin-vertical-layout theme="spacing" style="width: 100%; height: 100%; position:absolute; align-items: center; justify-content: center;">
 <vaadin-vertical-layout theme="spacing" style="align-self: stretch; height: 20%;"></vaadin-vertical-layout>
 <vaadin-vertical-layout theme="spacing" style="flex-grow: 0; height: 30%; border-radius:15px; border: 1px solid gray; width: 40%;">
  <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 20%; justify-content: flex-start;">
   <vaadin-vertical-layout theme="spacing-s" id="cerrar" style="width: 10%; height: 100%; align-self: flex-start; align-items: flex-start;">
    <iron-icon icon="lumo:cross" style="margin-top: var(--lumo-space-s);"></iron-icon>
   </vaadin-vertical-layout>
   <vaadin-vertical-layout theme="spacing" style="width: 100%; height: 100%;"></vaadin-vertical-layout>
  </vaadin-horizontal-layout>
  <vaadin-horizontal-layout theme="spacing" style="height: 50%; width: 100%; align-items: center;">
   <vaadin-vertical-layout theme="spacing" style="width: 15%; height: 100%;">
    <vaadin-vertical-layout theme="spacing" id="fotoPerfil_Postear" style="width: 100%; height: 50%;"></vaadin-vertical-layout>
   </vaadin-vertical-layout>
   <vaadin-text-area placeholder="contenido del tweet" id="contenidoTweet" style="width: 75%; height: 80%;"></vaadin-text-area>
  </vaadin-horizontal-layout>
  <vaadin-button id="postearB" style="align-self: flex-end; width: 30%; margin-right: var(--lumo-space-xl); height: 15%; border-radius: 15px; color: white; background-color: #4da6ff;" tabindex="0">
    Postear 
  </vaadin-button>
 </vaadin-vertical-layout>
 <vaadin-vertical-layout theme="spacing" style="align-self: stretch; height: 40%; width: 100%;"></vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
