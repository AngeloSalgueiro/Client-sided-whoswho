package quiestcegame

import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import quiestcegame.model.Modele
import serverRun
import stopServer
import kotlin.test.assertEquals
import info.but1.sae2025.data.IdentificationJoueur
import info.but1.sae2025.exceptions.QuiEstCeException
import org.junit.jupiter.api.assertThrows

class GetIdJoueurTest {

    var model: Modele
    var model2: Modele
    var process : Process?

    init {
        process = null
        model = Modele()
        model2 = Modele()
    }

    @BeforeEach
    fun initialisation_client() {
        val (newProcess, port) = serverRun()
        process = newProcess
        model = Modele("0.0.0.0", port)
        model2 = Modele("0.0.0.0", port)
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }


    @Test
    fun getIdJoueurTest1() {
        model.creationJoueur("Fox", "Toby")
        assertEquals(true,(model.getIdJoueur() is IdentificationJoueur?))
    }

    @Test
    fun getIdJoueurTest2() {
        model.creationJoueur("Fox", "Toby")
        assertEquals(model.getIdJoueur(),model.getIdJoueur())
    }

    @Test
    fun getIdJoueurTest3() {
        model.creationJoueur("Fox", "Toby")
        assertEquals(true,(model.getIdJoueur()!!.id >= 0))
    }

    @Test
    fun getIdJoueurTest4() {
        model.creationJoueur("Fox", "Toby")
        assertEquals(true,(model.getIdJoueur()!!.cle.length == 32))
    }
}