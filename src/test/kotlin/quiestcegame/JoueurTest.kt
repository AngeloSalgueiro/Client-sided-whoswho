package quiestcegame
import info.but1.sae2025.data.Joueur
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import quiestcegame.model.Modele
import serverRun
import stopServer
import kotlin.test.assertEquals

class JoueurTest {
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
    fun CT1() {
        assertEquals(Joueur("", ""), model.joueur(-1), "")
    }

    @Test
    fun CT2() {
        model.creationJoueur("test","test")
        assertEquals(Joueur("test", "test"), model.joueur(model.joueurs()[0]), "")
    }


}
