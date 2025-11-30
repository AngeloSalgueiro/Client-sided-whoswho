package quiestcegame

import info.but1.sae2025.QuiEstCeClient
import io.ktor.http.URLParserException
import io.ktor.util.network.UnresolvedAddressException
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows
import quiestcegame.model.Modele
import serverRun
import stopServer
import java.net.ConnectException

class ConstructeurModeleTest {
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
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }

    @Test
    fun constructorConnectionTest() {
        assertThrows<ConnectException> {
            model = Modele("0.0.0.0", 4564)
        }
    }

    @Test
    fun constructorTimeoutTest() {
        assertThrows<ConnectException> {
            model = Modele("0.0.0.0", 4564)
        }
    }

    @Test
    fun constructorPortTest() {
        assertThrows<URLParserException> {
            model = Modele("0.0.0.0", 456425413)
        }
    }

    @Test
    fun constructorAddressTest() {
        assertThrows<UnresolvedAddressException> {
            model = Modele("zidhebuzehb", 8080)
        }
    }

    @Test
    fun constructorWorkTest() {
        val (newProcess, port) = serverRun()
        process = newProcess
        assertDoesNotThrow {
            model = Modele("0.0.0.0",port)
        }
        stopServer(process!!)
    }
}