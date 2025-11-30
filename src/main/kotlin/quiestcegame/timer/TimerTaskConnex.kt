package quiestcegame.timer

import Vue
import javafx.application.Platform
import javafx.scene.control.Alert
import quiestcegame.model.Modele
import java.util.TimerTask

//se timerTask verifie la connextion au serveur et fait afficher des pop up en cas de changement d'état
class TimerTaskConnex(vue : Vue, modele: Modele) : TimerTask() {

    var vue : Vue
    var modele : Modele
    var ancien_etat : String

    init {

        this.vue = vue
        this.modele = modele
        ancien_etat = "Prêt à jouer à Qui-est-ce ?"
    }


    override fun run() {
        Platform.runLater {
            var etat = modele.essai()

            if (etat == "Échec de communication avec le serveur." && etat != ancien_etat) {

                ancien_etat = etat

                var dialogue = Alert(Alert.AlertType.WARNING)
                dialogue.headerText = etat
                dialogue.contentText = "Attentez ou relancez le programme"
                dialogue.showAndWait()
            } else if (etat == "Prêt à jouer à Qui-est-ce ?" && etat != ancien_etat) {

                ancien_etat = etat

                var dialogue = Alert(Alert.AlertType.WARNING)
                dialogue.headerText = etat
                dialogue.contentText = "La connexion est rétablie. Vous pouvez jouer !"
                dialogue.showAndWait()
            }

        }
    }
}