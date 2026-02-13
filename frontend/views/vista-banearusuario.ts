import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';
import '@vaadin/select/src/vaadin-select.js';
import '@vaadin/list-box/src/vaadin-list-box.js';
import '@vaadin/item/src/vaadin-item.js';

@customElement('vista-banearusuario')
export class VistaBanearusuario extends LitElement {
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
 <vaadin-horizontal-layout style="width: 100%; height: 20%;"></vaadin-horizontal-layout>
 <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 45%;">
  <vaadin-vertical-layout theme="spacing" style="width: 10%; height: 100%;"></vaadin-vertical-layout>
  <vaadin-vertical-layout theme="spacing" style="width: 80%; height: 100%;">
   <vaadin-horizontal-layout theme="spacing-xs" style="width: 100%; height: 20%; margin-left: var(--lumo-space-l);">
    <vaadin-vertical-layout style="height: 100%; width: 40%;"></vaadin-vertical-layout>
    <vaadin-vertical-layout id="fotoPerfilI_Baneo" style="width: 10%; height: 100%;"></vaadin-vertical-layout>
    <vaadin-vertical-layout theme="spacing-xs" style="width: 50%; height: 100%; justify-content: space-evenly; align-items: flex-start; align-self: center; flex-grow: 0;">
     <label id="nickBaneoL">nick_usuario</label>
     <label id="nombreBaneoL">@nombre_usuario</label>
    </vaadin-vertical-layout>
   </vaadin-horizontal-layout>
   <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 40%;">
    <vaadin-vertical-layout theme="spacing" style="width: 100%; height: 100%; justify-content: center;">
     <label id="indiqueBaneoL" style="align-self: center;">Indique el tiempo de baneo</label>
     <vaadin-select value="Item one" id="tiempoBaneoCH" style="align-self: center; width: 40%;">
      <template>
       <vaadin-list-box>
        <vaadin-item>
          Item one 
        </vaadin-item>
        <vaadin-item>
          Item two 
        </vaadin-item>
        <vaadin-item>
          Item three 
        </vaadin-item>
       </vaadin-list-box>
      </template>
     </vaadin-select>
    </vaadin-vertical-layout>
   </vaadin-horizontal-layout>
   <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 40%; justify-content: center;">
    <vaadin-button id="cancelarBaneoB" style="width: 30%; border-radius: 15px; color: black; background-color: white; border: 1px solid;" tabindex="0">
      Cancelar 
    </vaadin-button>
    <vaadin-button id="confirmarBaneoB" style="width: 30%; border-radius: 15px; color: white; background-color: #FF3B30; " tabindex="0">
      Confirmar baneo 
    </vaadin-button>
   </vaadin-horizontal-layout>
  </vaadin-vertical-layout>
  <vaadin-vertical-layout theme="spacing" style="width: 10%; height: 100%;"></vaadin-vertical-layout>
 </vaadin-horizontal-layout>
 <vaadin-horizontal-layout style="width: 100%; height: 35%;"></vaadin-horizontal-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
