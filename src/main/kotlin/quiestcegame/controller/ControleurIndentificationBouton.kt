package quiestcegame.controller

import Vue
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import quiestcegame.model.Modele

class ControleurIndentificationBouton(vue : Vue, modele: Modele) : EventHandler<ActionEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: ActionEvent?) {
        if (vue.text_nomTF.text == "" || vue.text_prenomTF.text == ""){
            val dialog = Alert(Alert.AlertType.INFORMATION)
            dialog.headerText = "Les champs de texte nom et prenom ne doivent pas être vides."
            dialog.contentText = "Renseignez un nom et un prenom."
            dialog.showAndWait()

        } else {

            val code = modele.identification(vue.text_nomTF.text, vue.text_prenomTF.text)

            if (code == -1){
                val dialog = Alert(Alert.AlertType.INFORMATION)
                dialog.headerText = "La création de ce joueur est impossible."
                dialog.contentText = "Veuillez choisir un autre identifiant."
                dialog.showAndWait()
            }else if (code == -2){
                val dialog = Alert(Alert.AlertType.INFORMATION)
                dialog.headerText = "Les champs de texte nom et prenom ne doivent pas être vides."
                dialog.contentText = "Renseignez un nom et un prenom."
                dialog.showAndWait()
            } else {
                vue.initialisation_Connex()
            }
        }
    }
}