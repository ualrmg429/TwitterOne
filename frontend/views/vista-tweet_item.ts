import { LitElement, html, css, customElement } from 'lit-element';
import '@vaadin/text-area/src/vaadin-text-area.js';
import '@vaadin/button/src/vaadin-button.js';
import '@polymer/iron-icon/iron-icon.js';
import '@vaadin/vaadin-ordered-layout/src/vaadin-vertical-layout.js';
import '@vaadin/horizontal-layout/src/vaadin-horizontal-layout.js';
import '@vaadin/vertical-layout/src/vaadin-vertical-layout.js';

@customElement('vista-tweet_item')
export class VistaTweet_item extends LitElement {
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
<vaadin-vertical-layout theme="spacing-xs" style="width: 100%; " id="tweet">
 <vaadin-horizontal-layout theme="spacing-xs" style="width: 100%; height: 100%; flex-shrink: 1; flex-grow: 0; align-self: stretch;">
  <vaadin-vertical-layout theme="spacing-xs" style="border-radius: 15px; border: 1px solid gray; width: 100%; height: 100%; flex-grow: 0; flex-shrink: 1;">
   <vaadin-horizontal-layout style="width: 100%; height: 20%; font-size: 12px; flex-grow: 0; flex-shrink: 1; align-self: stretch;">
    <vaadin-vertical-layout style="height: 100%; width: 50%; align-self: stretch;">
     <vaadin-horizontal-layout id="respoteoLayout" style="height: 30%; width: 100%; font-size: 10px; margin-left: var(--lumo-space-l); align-self: stretch;">
      <iron-icon style="height: 50%; align-self: flex-end; width: 5%;" src="icons/retweet.svg"></iron-icon>
      <label id="usuarioReposteaTweetL" style="align-self: flex-end; width: 90%;">nombre_usuario reposteó</label>
     </vaadin-horizontal-layout>
     <vaadin-horizontal-layout style="width: 100%; height: 70%; margin-left: var(--lumo-space-m); align-self: stretch;">
      <vaadin-vertical-layout style="height: 100%; align-self: stretch; width: 14%;" id="fotoPerfil_Tweet"></vaadin-vertical-layout>
      <vaadin-vertical-layout style="height: 100%; align-self: center; flex-grow: 0; flex-shrink: 1; width: 75%;">
       <label draggable="true" vaadin-dnd-layout-item="true" style="color: black; size: 10px; width: 100%; height: 100%;" id="nickTweetL">
        <designer-text>
          nick_usuario 
        </designer-text></label>
       <label style="color: black; width: 100%; height: 100%; size: 10px;" id="nombreTweetL">@nombre_usuario</label>
      </vaadin-vertical-layout>
     </vaadin-horizontal-layout>
    </vaadin-vertical-layout>
    <vaadin-vertical-layout theme="spacing" style="width: 50%; height: 100%; align-self: center;">
     <vaadin-horizontal-layout style="width: 100%; height: 100%; margin-right: var(--lumo-space-m); align-self: center; justify-content: flex-end;">
      <label style="color: black; margin-right: var(--lumo-space-m);" id="fechaTweetL">dia/mes/año</label>
     </vaadin-horizontal-layout>
    </vaadin-vertical-layout>
   </vaadin-horizontal-layout>
   <vaadin-horizontal-layout theme="spacing-xs" style="width: 100%; height: 40%;">
    <vaadin-vertical-layout theme="spacing" style="width: 100%; height: 100%;">
     <vaadin-horizontal-layout theme="spacing" style="width: 100%; justify-content: center; flex-grow: 0; flex-shrink: 1; align-self: stretch; height: 40%;">
      <vaadin-text-area label="" placeholder="Contenido del tweet" style="width: 95%; align-self: center; height: 100%; flex-grow: 0; flex-shrink: 1;" readonly id="contenidoTweetL"></vaadin-text-area>
     </vaadin-horizontal-layout>
     <vaadin-horizontal-layout theme="spacing-s" style="width: 100%; justify-content: center; margin-left: var(--lumo-space-s); margin-right: var(--lumo-space-s); align-self: center; flex-direction: row; height: 40%; align-items: center;">
      <vaadin-vertical-layout id="imagenTweet" style="width: 50%; height: 100%; padding: var(--lumo-space-xs);"></vaadin-vertical-layout>
      <vaadin-vertical-layout id="imagenTweet2" style="height: 100%; width: 50%; padding: var(--lumo-space-xs);"></vaadin-vertical-layout>
     </vaadin-horizontal-layout>
     <vaadin-horizontal-layout id="tweetCompartido" style="width: 100%; height: 20%; align-items: center; align-self: stretch; padding-right: var(--lumo-space-xs); padding-left: var(--lumo-space-xs);">
      <vaadin-vertical-layout style="width: 100%; height: 100%; border-radius: 15px; border: 1px solid gray;">
       <vaadin-horizontal-layout theme="spacing-s" style="width: 100%; height: 30%; align-items: center;">
        <vaadin-vertical-layout id="fotoPerfil_TweetOriginal" style="width: 6%; height: 100%;"></vaadin-vertical-layout>
        <label draggable="true" vaadin-dnd-layout-item="true" style="color: black; size: 10px;" id="nickTweetL_Original">
         <designer-text>
           nick_usuario 
         </designer-text></label>
        <label style="color: black; align-self: center; size: 10px;" id="nombreTweetL_Original">@nombre_usuario</label>
       </vaadin-horizontal-layout>
       <vaadin-text-area label="" placeholder="Contenido del tweet" style="width: 95%; align-self: center; height: 70%; flex-grow: 0; flex-shrink: 1;" readonly id="contenidoTweetL_Original"></vaadin-text-area>
      </vaadin-vertical-layout>
     </vaadin-horizontal-layout>
    </vaadin-vertical-layout>
   </vaadin-horizontal-layout>
   <vaadin-horizontal-layout theme="spacing" style="width: 100%; height: 20%; flex-shrink: 1; flex-grow: 0; align-self: stretch;">
    <vaadin-horizontal-layout theme="spacing-xl" style="width: 50%; margin-left: var(--lumo-space-l); height: 100%; justify-content: flex-start;">
     <vaadin-horizontal-layout theme="spacing-xs" style="align-items: center; justify-content: flex-start;">
      <vaadin-vertical-layout theme="spacing" id="meGustaVL" style="width: 70%; height: 100%;">
       <img style="width: 100%; height: 100%;" src="icons/meGusta.svg">
      </vaadin-vertical-layout>
      <label style="width: 30%;" id="meGustaTweetL">N</label>
     </vaadin-horizontal-layout>
     <vaadin-horizontal-layout theme="spacing" style="align-items: center; justify-content: flex-start;">
      <vaadin-vertical-layout theme="spacing" id="retweetVL" style="width: 70%; height: 100%;">
       <img style="width: 100%; height: 100%;" src="icons/retweet.svg">
      </vaadin-vertical-layout>
      <label id="retweetTweetL">N</label>
     </vaadin-horizontal-layout>
     <vaadin-horizontal-layout theme="spacing" style="align-items: center; justify-content: flex-start;">
      <vaadin-vertical-layout theme="spacing" id="comentarioVL" style="width: 70%; height: 100%;">
       <img style="width: 100%; height: 100%;" src="icons/comentario.svg">
      </vaadin-vertical-layout>
      <label id="comentariosTweetL">N</label>
     </vaadin-horizontal-layout>
    </vaadin-horizontal-layout>
    <vaadin-horizontal-layout theme="spacing" style="width: 50%; justify-content: flex-end; margin-right: var(--lumo-space-l); align-items: center; height: 100%;">
     <vaadin-button style="background-color: #FF3B30; color: white; border-radius: 15px; width: 60%; height: 50%;" tabindex="0" id="Eliminartweet">
       Eliminar 
     </vaadin-button>
    </vaadin-horizontal-layout>
   </vaadin-horizontal-layout>
  </vaadin-vertical-layout>
 </vaadin-horizontal-layout>
 <vaadin-vertical-layout id="listaComentariosLayout" style="width: 100%; height: 100%;"></vaadin-vertical-layout>
 <vaadin-vertical-layout theme="spacing" id="compartirLayout" style="width: 100%; height: 100%;"></vaadin-vertical-layout>
</vaadin-vertical-layout>
`;
  }

  // Remove this method to render the contents of this view inside Shadow DOM
  createRenderRoot() {
    return this;
  }
}
