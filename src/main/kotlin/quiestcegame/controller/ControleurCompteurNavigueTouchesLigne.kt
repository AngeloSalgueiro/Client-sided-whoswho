package quiestcegame.controller

import Vue
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Button
import javafx.scene.input.KeyCode
import javafx.scene.input.KeyEvent
import quiestcegame.model.Modele

class ControleurCompteurNavigueTouchesLigne(vue : Vue, modele: Modele) : EventHandler<KeyEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: KeyEvent?) {

        if (vue.bottom != null) {
            var num_perso_actuel = vue.contColL.text.toInt() + vue.contLignL.text.toInt() * 6
            vue.grille.children.get(num_perso_actuel).style = "-fx-border-width: 2; -fx-border-color: " + vue.couleur1


            if (p0!!.code == KeyCode.RIGHT) {
                if (vue.contColL.text == "5") {
                    vue.contColL.text = "0"
                } else {
                    vue.contColL.text = (vue.contColL.text.toInt() + 1).toString()
                }
            } else if (p0.code == KeyCode.LEFT) {
                if (vue.contColL.text == "0") {
                    vue.contColL.text = "5"
                } else {
                    vue.contColL.text = (vue.contColL.text.toInt() - 1).toString()
                }
            }


            if (vue.contLignL.text == "0") {

                vue.downContLB.isDisable = true
                vue.upContLB.isDisable = false
            } else if (vue.contLignL.text == "3") {

                vue.downContLB.isDisable = false
                vue.upContLB.isDisable = true
            } else {

                vue.downContLB.isDisable = false
                vue.upContLB.isDisable = false
            }

            num_perso_actuel = vue.contColL.text.toInt() + vue.contLignL.text.toInt() * 6
            vue.grille.children.get(num_perso_actuel).style = "-fx-border-width: 2; -fx-border-color: " + vue.couleur2
        }
    }
}