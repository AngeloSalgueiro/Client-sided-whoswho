package quiestcegame

import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import quiestcegame.model.Modele
import serverRun
import stopServer
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class CreationPartieTest {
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
    fun CT1(){
        val test = model.creationPartie()
        assertEquals(-1,test)
    }

    @Test
    fun CT2(){
        model.identification("poisson","steve")
        val test = model.creationPartie()
        assertNotEquals(-1,test)
    }

    @Test
    fun CT3(){
        val test = model.creationPartie()
    }

    @Test
    fun CT4(){/*
        val id1 = client.requeteCreationJoueur("Lanoix", "Sebastien")

        val id2 = client.requeteCreationJoueur("Dreemur", "Kris")

        val test = model.requeteCreationPartie(id1.id, id1.cle)

        assertEquals(true,partie in client.requeteListeParties())*/
    }
}