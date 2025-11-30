package quiestcegame

import info.but1.sae2025.data.ETAPE
import info.but1.sae2025.data.EtatPartie
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import quiestcegame.model.Modele
import serverRun
import stopServer
import java.util.zip.CRC32
import kotlin.test.assertEquals

class RejoindrePartieTest {
    var model: Modele
    var model2: Modele
    var process : Process?

    init{
        model = Modele()
        model2 = Modele()
        process = null
    }

    @BeforeEach
    fun initialisation_client(){
        val (newProcess, port) = serverRun()
        process = newProcess
        model = Modele("0.0.0.0",port)
        model2 = Modele("0.0.0.0",port)
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }

    @Test
    fun CT1() {
        model.identification("Solid","Snake")
        val party = model.creationPartie()
        model2.identification("Liquid", "Snake")
        model2.setIdPartie(party)
        val ans = model2.rejoindrePartie()
        assertEquals(EtatPartie(model.getIdJoueur()!!.id,
            model2.getIdJoueur()!!.id,ETAPE.INITIALISATION,
            -1,
            "",
            -1,
            "")
            ,ans)
    }

    @Test
    fun CT2() {
        val ans = model.rejoindrePartie()
        assertEquals(EtatPartie(-2, -1, ETAPE.INITIALISATION, -1, "", -1, ""), ans)
    }

    @Test
    fun CT3() {
        model.identification("Solid","Snake")
        model2.identification("Liquid", "Snake")
        model2.setIdPartie(55)

        val ans = model2.rejoindrePartie()
        assertEquals(EtatPartie(-3, -1, ETAPE.INITIALISATION, -1, "", -1, ""),ans)
    }
}