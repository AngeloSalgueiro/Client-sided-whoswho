package quiestcegame

import info.but1.sae2025.data.IdentificationJoueur
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import quiestcegame.model.Modele
import serverRun
import stopServer
import java.io.File
import java.io.FileInputStream
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class IdentificationTest {
    var model: Modele
    var model2 : Modele
    var process : Process?

    init {
        process = null
        model = Modele()
        model2 = Modele()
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
        val res = model.identification("Sparda","Dante")
        val file = File("chiffre/sauv_cle_local.csv")
        val ans = file.readLines()
        assertEquals(2,ans.size)
        assertNotNull(model.getIdJoueur())
        assertEquals(0, res)
    }

    @Test
    fun CT2() {
        val res1 = model.identification("Sparda","Dante")
        val res2 = model2.identification("Sparda","Dante")
        assertNotNull(model.getIdJoueur())
        assertEquals(model.getIdJoueur(),model2.getIdJoueur())
        assertEquals(0, res1)
        assertEquals(0, res2)
    }

    @Test
    fun CT3() {
        val res1 = model.identification("Sparda","Dante")
        val res2 = model.identification("Sparda","Vergil")
        val res3 = model.identification("Freeman","Gordon")
        val res4 = model.identification("Vance","Alyx")
        val file = File("chiffre/sauv_cle_local.csv")
        val ans = file.readLines()
        val joueur = model.joueur(model.getIdJoueur()!!.id)
        assertEquals(5,ans.size)
        assertEquals("Alyx",joueur.prenom)
        assertEquals("Vance", joueur.nom)
        assertEquals(0,res1)
        assertEquals(0,res2)
        assertEquals(0,res3)
        assertEquals(0,res4)
    }

    @Test
    fun CT4() {
        val res = model.identification("","")
        assertNull(model.getIdJoueur())
        assertEquals(-2, res)
    }

    @Test
    fun CT5() {
        val res = model.identification("","Kotlin")
        assertNull(model.getIdJoueur())
        assertEquals(-2, res)
    }

    @Test
    fun CT6() {
        val res = model.identification("Java","")
        assertNull(model.getIdJoueur())
        assertEquals(-2, res)
    }
}