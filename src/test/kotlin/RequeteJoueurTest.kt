import info.but1.sae2025.QuiEstCeClient
import info.but1.sae2025.data.Joueur
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class RequeteJoueurTest {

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
    fun CT1(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteJoueur(-1)
        }
    }


    @Test
    fun requeteJoueurValide(){

        var joueur = client!!.requeteCreationJoueur("IDRISSI--YAZAMI", "Yacine")

        assertEquals(Joueur("IDRISSI--YAZAMI", "Yacine"), client!!.requeteJoueur(joueur.id))

    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }
}