import info.but1.sae2025.QuiEstCeClient
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class RequeteRejoindrePartieTest {
    var client : QuiEstCeClient?
    var process : Process?


    init {
        client = null
        process = null
    }

    @BeforeEach
    fun initialisation_client(){
        val (newProcess, port) = serverRun()
        process = newProcess
        client = QuiEstCeClient("0.0.0.0", port)
    }

    @Test
    fun requeteRejoindrePartieidPartieInvalide(){
        assertThrows<IllegalArgumentException>(){
            client!!.requeteRejoindrePartie(-1, 4, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf")
        }
    }

    @Test
    fun requeteRejoindrePartieidJoueurInvalide(){
        assertThrows<IllegalArgumentException>(){
            client!!.requeteRejoindrePartie(1, -1, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf")
        }
    }


    @Test
    fun requeteRejoindrePartieCleInvalide1(){
        assertThrows<IllegalArgumentException>(){
            client!!.requeteRejoindrePartie(2,2, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cD")

        }
    }

    @Test
    fun requeteRejoindrePartieInvalide2(){
        assertThrows<IllegalArgumentException>(){
            client!!.requeteRejoindrePartie(4, 8, "K8J2nZxW4v1pQ7sT6yB9mL3aR5uE0cDf1")
        }
    }


    @Test
    fun requeteRejoindrePartieValide(){
        var id1 = client!!.requeteCreationJoueur("Capdeville", "Mael")

        var id2 = client!!.requeteCreationJoueur("Cardin", "Tristan")

        var partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        assertEquals(listOf<Int>(partie), client!!.requeteListeParties())


    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }
}