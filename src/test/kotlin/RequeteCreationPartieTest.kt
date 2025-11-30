import info.but1.sae2025.QuiEstCeClient
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals


class RequeteCreationPartieTest {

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
            client!!.requeteCreationPartie(-1, "abcdefghijklmnopqrstuvwxyz123456")
        }
    }

    @Test
    fun CT2(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteCreationPartie(5, "abcdefghijklmnopqrstuvwxyz12345")
        }
    }

    @Test
    fun CT3(){
        assertThrows<IllegalArgumentException>{
            client!!.requeteCreationPartie(5, "abcdefghijklmnopqrstuvwxyz1234567")
        }
    }

    @Test
    fun CT4(){
        val id1 = client!!.requeteCreationJoueur("Lanoix", "Sebastien")

        val id2 = client!!.requeteCreationJoueur("Dreemur", "Kris")

        val partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        assertEquals(true,partie in client!!.requeteListeParties())
    }


    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }
}