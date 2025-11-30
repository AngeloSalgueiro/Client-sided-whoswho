package quiestcegame.controller

import Vue
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import javafx.scene.control.Button
import javafx.scene.control.ButtonType
import quiestcegame.model.Modele

class ControleurReponseQuestionBouton(vue : Vue, modele: Modele) : EventHandler<ActionEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: ActionEvent?) {

        var reponse = p0!!.source as Button

        if (reponse.text == "Oui") {

            var dialogue = Alert(Alert.AlertType.CONFIRMATION)
            dialogue.headerText = "Etes-vous sûr de vouloir répondre OUI à la question suivante :"
            dialogue.contentText = vue.j2QestTF.text

            var res = dialogue.showAndWait()

            if (res.isPresent) {

                if (res.get() == ButtonType.OK) {

                    modele.donnerReponse("oui")
                }
            }
        }
        else if (reponse.text == "Non") {

            var dialogue = Alert(Alert.AlertType.CONFIRMATION)
            dialogue.headerText = "Etes-vous sûr de vouloir répondre NON à la question suivante :"
            dialogue.contentText = vue.j2QestTF.text

            var res = dialogue.showAndWait()

            if (res.isPresent) {

                if (res.get() == ButtonType.OK) {

                    modele.donnerReponse("non")
                }
            }
        }

    }
}