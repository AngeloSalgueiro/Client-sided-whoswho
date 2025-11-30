package quiestcegame.controller

import Vue
import javafx.application.Platform
import javafx.event.EventHandler
import javafx.stage.WindowEvent
import kotlin.system.exitProcess


class FermetureFenetre(vue : Vue) : EventHandler<WindowEvent> {

    var vue : Vue

    init {

        this.vue = vue
    }

    override fun handle(p0: WindowEvent?) {

        vue.timerGame.cancel()
        vue.timerConnexion.cancel()
        exitProcess(0)
    }
}