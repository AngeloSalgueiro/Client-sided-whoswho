import info.but1.sae2025.QuiEstCeClient
import io.ktor.http.URLParserException
import io.ktor.util.network.UnresolvedAddressException
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.net.ConnectException
import kotlin.test.assertEquals

class ConstructeurTest {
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
    fun constructorConnectionTest() {
        assertThrows<ConnectException> {
            client = QuiEstCeClient("0.0.0.0", 4564)
        }
    }

    @Test
    fun constructorTimeoutTest() {
        assertThrows<ConnectException> {
            client
            client = QuiEstCeClient("0.0.0.0", 4564)
        }
    }

    @Test
    fun constructorPortTest() {
        assertThrows<URLParserException> {
            client = QuiEstCeClient("0.0.0.0", 456425413)
        }
    }

    @Test
    fun constructorAddressTest() {
        assertThrows<UnresolvedAddressException> {
            client = QuiEstCeClient("zidhebuzehb", 8080)
        }
    }
}