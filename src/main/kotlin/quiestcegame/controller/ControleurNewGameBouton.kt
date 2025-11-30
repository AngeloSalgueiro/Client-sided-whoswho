package quiestcegame.controller

import Vue
import info.but1.sae2025.data.Personnage
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import javafx.scene.control.ButtonType
import javafx.scene.control.Label
import quiestcegame.model.Modele

class ControleurNewGameBouton (vue : Vue, modele: Modele) : EventHandler<ActionEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: ActionEvent?) {
        var dialogue = Alert(Alert.AlertType.CONFIRMATION)
        dialogue.headerText = "Êtes-vous sûr de vouloir quitter cette partie et revenir au menu principal ?"
        dialogue.contentText = ""

        var res = dialogue.showAndWait()

        if (res.isPresent) {

            if (res.get() == ButtonType.OK) {
                modele.setIdPartie(-1)
                vue.initialisation_Connex()
                vue.timerGame.cancel()
                modele.listePersoGrises = arrayOfNulls<Personnage?>(24)
            }
        }
    }
}
