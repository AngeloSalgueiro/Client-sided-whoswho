package quiestcegame

import ch.qos.logback.core.model.Model
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import quiestcegame.model.Modele
import serverRun
import stopServer
import kotlin.test.assertEquals

class JoueursTest {
    var model: Modele
    var model2: Modele
    var process : Process?

    init {
        process = null
        model = Modele()
        model2 = Modele()
    }

    @BeforeEach
    fun initialisation_client(){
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
    fun CT1() {
        model.creationJoueur("jNom1", "jPrenom1")
        model2.creationJoueur("jNom2", "jPrenom2")

        assertEquals(2,model.joueurs().size)
    }

    @Test
    fun CT2() {
        assertEquals(listOf<Int>(),model.joueurs())
    }

    @Test
    fun CT3() {
        model.creationJoueur("jNom1", "jPrenom1")
        assertEquals(1,model.joueurs().size)
    }

}