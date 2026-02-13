import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/button/src/vaadin-button.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-verpaneldenotificaciones')
export class VistaVerpaneldenotificaciones extends LitElement {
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
<vaadin-vertical-layout theme="spacing" style="width: 100%; height: 100%; ">
 <vaadin-vertical-layout theme="spacing" style="align-items: center; justify-content: center; align-self: stretch; width: 100%; height: 15%; margin-top: var(--lumo-space-l);">
  <h1 id="notificacionesTitulo">Notificaciones </h1>
 </vaadin-vertical-layout>
 <vaadin-horizontal-layout theme="spacing" style="align-self: stretch; height: 10%; background-color: #f0f4f8; /* azul muy clarito, casi gris */;">
  <vaadin-button id="todasB" style="flex-grow: 1; flex-shrink: 0;  align-self: center;  background-color: #2c7be5; /* azul medio, más saturado */
  color: white;
  border: none;
  border-radius: 6px; /* esquinas redondeadas */" tabindex="0">
    Todas 
  </vaadin-button>
  <vaadin-button id="retweetsB" style="flex-grow: 1; flex-shrink: 0;  align-self: center;  background-color: #2c7be5; /* azul medio, más saturado */
  color: white;
  border: none;
  border-radius: 6px; /* esquinas redondeadas */" tabindex="0">
    Retweets 
  </vaadin-button>
  <vaadin-button id="mencionesB" style="flex-grow: 1; flex-shrink: 0;  align-self: center;  background-color: #2c7be5; /* azul medio, más saturado */
  color: white;
  border: none;
  border-radius: 6px; /* esquinas redondeadas */" tabindex="0">
    Menciones 
  </vaadin-button>
  <vaadin-button id="seguidoresB" style="flex-grow: 1; flex-shrink: 0;  align-self: center;  background-color: #2c7be5; /* azul medio, más saturado */
  color: white;
  border: none;
  border-radius: 6px; /* esquinas redondeadas */" tabindex="0">
    Seguidores 
  </vaadin-button>
 </vaadin-horizontal-layout>
 <vaadin-vertical-layout theme="spacing" id="listaNotificaciones" style="align-self: stretch; height: 75%; position:relative;"></vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
