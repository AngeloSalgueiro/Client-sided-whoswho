package quiestcegame.controller

import Vue
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Button
import quiestcegame.model.Modele
import kotlin.io.println

class ControleurCompteurColonne(vue : Vue, modele: Modele) : EventHandler<ActionEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: ActionEvent?) {

        var num_perso_actuel = vue.contColL.text.toInt() + vue.contLignL.text.toInt() * 6

        var teste = vue.grille.children[num_perso_actuel]

        teste.style = "-fx-border-width: 2; -fx-background-color: " + vue.couleur1

        var type = p0!!.source as Button

        if (type.text == "ᐃ") {

            vue.contColL.text = (vue.contColL.text.toInt() + 1).toString()
        }
        else if (type.text == "ᐁ") {

            vue.contColL.text = (vue.contColL.text.toInt() - 1).toString()
        }

        if (vue.contColL.text == "0") {

            vue.downContCB.isDisable = true
            vue.upContCB.isDisable = false
        }
        else if (vue.contColL.text == "5") {

            vue.downContCB.isDisable = false
            vue.upContCB.isDisable = true
        }
        else {

            vue.downContCB.isDisable = false
            vue.upContCB.isDisable = false
        }

        num_perso_actuel = vue.contColL.text.toInt() + vue.contLignL.text.toInt() * 6
        teste = vue.grille.children[num_perso_actuel]

        teste.style = "-fx-border-width: 2; -fx-background-color: " + vue.couleur2
    }
}