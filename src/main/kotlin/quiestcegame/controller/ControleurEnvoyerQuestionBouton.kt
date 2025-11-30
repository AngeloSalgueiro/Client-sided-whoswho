package quiestcegame.controller

import Vue
import info.but1.sae2025.data.ETAPE
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import javafx.scene.control.Button
import javafx.scene.control.ButtonType
import quiestcegame.model.Modele

class ControleurEnvoyerQuestionBouton (vue : Vue, modele: Modele) : EventHandler<ActionEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: ActionEvent?) {

        var question = vue.envQuestTF.text

        if (question == "") {

            var dialogue = Alert(Alert.AlertType.INFORMATION)
            dialogue.headerText = "Vous devez entrer une question dans le champ texte à gauche du bouton"
            dialogue.showAndWait()

        } else {

            var dialogue = Alert(Alert.AlertType.CONFIRMATION)
            dialogue.headerText = "Voulez-vous poser la question suivante :"
            dialogue.contentText = question

            var res = dialogue.showAndWait()

            if (res.isPresent) {

                if (res.get() == ButtonType.OK) {

                    vue.envQuestTF.text = ""

                    modele.poserQuestion(question)
                }
            }
        }
    }
}
