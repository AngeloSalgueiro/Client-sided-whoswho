package quiestcegame.controller

import Vue
import info.but1.sae2025.data.Personnage
import javafx.event.EventHandler
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.effect.ColorAdjust
import javafx.scene.image.ImageView
import javafx.scene.input.MouseEvent
import quiestcegame.model.Modele

class ControleurGriserPerso(vue : Vue, modele: Modele) : EventHandler<MouseEvent> {

    var vue : Vue
    var modele : Modele

    init {

        this.vue = vue
        this.modele = modele
    }

    override fun handle(p0: MouseEvent?) {

        var lab = p0!!.source as Button

        var img = lab.graphic as ImageView

        if (img.effect == null) {

            var monochrome = ColorAdjust()
            monochrome.saturation = -1.0

            img.setEffect(monochrome)

            var teste = true
            for (i in 0 until modele.listePersoGrises.size) {

                if (modele.listePersoGrises[i] == null) {

                    if (teste) {

                        modele.listePersoGrises[i] = Personnage("", "", img.image.url)
                        teste = false
                    }
                }
            }
        }
        else {

            img.effect = null

            for (i in 0 until modele.listePersoGrises.size) {

                if (modele.listePersoGrises[i] != null) {

                    if (modele.listePersoGrises[i]!!.url == img.image.url) {

                        modele.listePersoGrises[i] = null
                    }
                }
            }
        }
        vue.requestFocus()
    }
}