package quiestcegame

import info.but1.sae2025.QuiEstCeClient
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import quiestcegame.model.Modele
import serverRun
import stopServer
import kotlin.test.assertEquals

class EssaiTest {
    var model: Modele
    var process : Process?

    init {
        process = null
        model = Modele()
    }

    @BeforeEach
    fun initialisation_client(){
        val (newProcess, port) = serverRun()
        process = newProcess
        model = Modele("0.0.0.0",port)
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }

    @Test
    fun CT1() {
        assertEquals("Prêt à jouer à Qui-est-ce ?",model.essai())
        stopServer(process!!)
    }

    @Test
    fun CT2() {
        stopServer(process!!)
        assertEquals("Échec de communication avec le serveur.", model.essai())
    }
}