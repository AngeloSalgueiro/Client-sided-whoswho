import info.but1.sae2025.QuiEstCeClient
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class RequeteJoueursTest {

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
    fun CT1() {
        val id1 = client!!.requeteCreationJoueur("jNom1", "jPrenom1")

        val id2 = client!!.requeteCreationJoueur("jNom2", "jPrenom2")

        val id3 = client!!.requeteCreationJoueur("jNom3", "jPrenom3")

        val id4 = client!!.requeteCreationJoueur("jNom4", "jPrenom4")

        val id5 = client!!.requeteCreationJoueur("jNom5", "jPrenom5")

        val id6 = client!!.requeteCreationJoueur("jNom6", "jPrenom6")

        assertEquals(listOf<Int>(id1.id, id2.id, id3.id, id4.id, id5.id, id6.id),client!!.requeteJoueurs())
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }
}