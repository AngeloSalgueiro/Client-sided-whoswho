package quiestcegame

import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import quiestcegame.model.Modele
import serverRun
import stopServer
import kotlin.test.assertEquals

class GetIdPartieTest {

    var model: Modele
    var process : Process?

    init {
        process = null
        model = Modele()
    }

    @BeforeEach
    fun initialisation_client() {
        val (newProcess, port) = serverRun()
        process = newProcess
        model = Modele("0.0.0.0", port)
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }

    @Test
    fun getIdPartieTest() {

        var partie = 10
        model.setIdPartie(partie)


        assertEquals(partie, model.getIdPartie())
    }


    @Test
    fun getIdPartieInit(){

        assertEquals(-1, model.getIdPartie())

    }

}