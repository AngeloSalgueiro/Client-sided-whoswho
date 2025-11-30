import info.but1.sae2025.QuiEstCeClient
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class RequeteEssaiTest {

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

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }

    @Test
    fun CT1() {
        assertEquals("Prêt à jouer à Qui-est-ce ?",client!!.requeteEssai())
        stopServer(process!!)
    }

    @Test
    fun CT2() {
        assertThrows<Exception>{
            stopServer(process!!)
            client!!.requeteEssai()
        }
    }
}