package quiestcegame.controller

import Vue
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Button
import quiestcegame.model.Modele

class ControleurCompteurLigne(vue : Vue, modele: Modele) : EventHandler<ActionEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: ActionEvent?) {

        var num_perso_actuel = vue.contColL.text.toInt() + vue.contLignL.text.toInt() * 6
        vue.grille.children.get(num_perso_actuel).style = "-fx-border-width: 2; -fx-background-color: " + vue.couleur1

        var type = p0!!.source as Button

        if (type.text == "ᐃ") {

            vue.contLignL.text = (vue.contLignL.text.toInt() + 1).toString()
        }
        else if (type.text == "ᐁ") {

            vue.contLignL.text = (vue.contLignL.text.toInt() - 1).toString()
        }

        if (vue.contLignL.text == "0") {

            vue.downContLB.isDisable = true
            vue.upContLB.isDisable = false
        }
        else if (vue.contLignL.text == "3") {

            vue.downContLB.isDisable = false
            vue.upContLB.isDisable = true
        }
        else {

            vue.downContLB.isDisable = false
            vue.upContLB.isDisable = false
        }

        num_perso_actuel = vue.contColL.text.toInt() + vue.contLignL.text.toInt() * 6
        vue.grille.children.get(num_perso_actuel).style = "-fx-border-width: 2; -fx-background-color: " + vue.couleur2

    }
}