package quiestcegame

import info.but1.sae2025.data.IdentificationJoueur
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import quiestcegame.model.Modele
import serverRun
import stopServer
import java.io.File
import kotlin.test.assertEquals

class TrouveIdentificationsTest {
    var model: Modele
    var process : Process?

    init{
        model = Modele()
        process = null
    }

    @BeforeEach
    fun initialisation_client(){
        val (newProcess, port) = serverRun()
        process = newProcess
        model = Modele("0.0.0.0",port)
    }

    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }

    @Test
    fun CT1(){
        val file = File("chiffre/sauv_cle_local.csv")
        file.writeText("")
        assertEquals(listOf(),model.trouveIdentifications())
    }

    @Test
    fun CT2(){
        val file = File("chiffre/sauv_cle_local.csv")
        file.writeText("12,test")
        assertEquals(listOf(),model.trouveIdentifications())
    }

    @Test
    fun CT3(){
        val file = File("chiffre/sauv_cle_local.csv")
        file.writeText("id,cle\n12,testTrouveClé")
        assertEquals(listOf(),model.trouveIdentifications())
    }

    @Test
    fun CT4(){
        val file = File("chiffre/sauv_cle_local.csv")
        file.writeText("id,cle\n12,6dfgfdgdf5dfgfg56fdfd6g464sdqs78")
        val oracle = listOf(IdentificationJoueur(12,"6dfgfdgdf5dfgfg56fdfd6g464sdqs78"))
        assertEquals(oracle,model.trouveIdentifications())
    }

    @Test
    fun CT5(){
        val file = File("chiffre/sauv_cle_local.csv")
        file.writeText("")
        file.appendText(buildString {
            append("id,cle\n")
            append("56,Jd1bc3DWtagUxQih0aIKVjfuQ2n182QM\n")
            append("2,n9YNx1ltuTtwjQ6tdEYj4aAE3iAIcMcS\n")
            append("3,G7dYtmnY5ulbxpkYsonesgKPqXN4ZGi4\n")
            append("1,h6Z9ygD5oXetHzo5xGLlgukucTXiQikx\n")
        })
        val oracle = listOf(IdentificationJoueur(56,"Jd1bc3DWtagUxQih0aIKVjfuQ2n182QM"),
            IdentificationJoueur(2,"n9YNx1ltuTtwjQ6tdEYj4aAE3iAIcMcS"),
            IdentificationJoueur(3,"G7dYtmnY5ulbxpkYsonesgKPqXN4ZGi4"),
            IdentificationJoueur(1,"h6Z9ygD5oXetHzo5xGLlgukucTXiQikx"))
        assertEquals(oracle,model.trouveIdentifications())
    }
}