package quiestcegame.controller

import Vue
import javafx.event.EventHandler
import javafx.scene.input.KeyCode
import javafx.scene.input.KeyEvent
import quiestcegame.model.Modele

class ControleurCompteurNavigueTouchesColonne(vue : Vue, modele: Modele) : EventHandler<KeyEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: KeyEvent?) {

        if (vue.bottom != null){
            var num_perso_actuel = vue.contColL.text.toInt() + vue.contLignL.text.toInt() * 6
            vue.grille.children.get(num_perso_actuel).style = "-fx-border-width: 2; -fx-border-color: " + vue.couleur1



            if (p0!!.code == KeyCode.DOWN) {
                if (vue.contLignL.text == "3") {
                    vue.contLignL.text = "0"
                } else {
                    vue.contLignL.text = (vue.contLignL.text.toInt() + 1).toString()
                }

            } else if (p0.code == KeyCode.UP) {
                if (vue.contLignL.text == "0") {
                    vue.contLignL.text = "3"
                } else {
                    vue.contLignL.text = (vue.contLignL.text.toInt() - 1).toString()

                }
            }

            if (vue.contColL.text == "0") {

                vue.downContCB.isDisable = true
                vue.upContCB.isDisable = false
            } else if (vue.contColL.text == "5") {

                vue.downContCB.isDisable = false
                vue.upContCB.isDisable = true
            } else {

                vue.downContCB.isDisable = false
                vue.upContCB.isDisable = false
            }

            num_perso_actuel = vue.contColL.text.toInt() + vue.contLignL.text.toInt() * 6
            vue.grille.children.get(num_perso_actuel).style = "-fx-border-width: 2; -fx-border-color: " + vue.couleur2
        }
    }
}