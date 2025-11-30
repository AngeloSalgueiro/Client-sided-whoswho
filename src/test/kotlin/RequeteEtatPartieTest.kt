import info.but1.sae2025.QuiEstCeClient
import info.but1.sae2025.data.ETAPE
import info.but1.sae2025.data.EtatPartie
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals


class RequeteEtatPartieTest {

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
            client!!.requeteEtatPartie(-8)
        }
    }

    @Test
    fun CT2(){
        val id1 = client!!.requeteCreationJoueur("Lecordier", "Ficelle")

        val id2 = client!!.requeteCreationJoueur("Lamande", "Amandine")

        val partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 1,1)

        val etat = client!!.requetePoserQuestion(partie, id1.id, id1.cle, "Est il moche ?")

        assertEquals(etat,client!!.requeteEtatPartie(partie))
    }

    @Test
    fun requeteEtatPartieCREEE(){

        val id1 = client!!.requeteCreationJoueur("Nom1", "Prenom1")

        val id2 = client!!.requeteCreationJoueur("Nom2", "Prenom2")

        var partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        assertEquals(EtatPartie(id1.id, -1, ETAPE.CREEE, -1, "", -1, ""), client!!.requeteEtatPartie(partie))

    }

    @Test
    fun requeteEtatPartieINITIALISATION(){

        val id1 = client!!.requeteCreationJoueur("test", "oui")

        val id2 = client!!.requeteCreationJoueur("bonjour", "salut")

        var partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        println(client!!.requeteEtatPartie(partie))

        assertEquals(EtatPartie(id1.id, id2.id, ETAPE.INITIALISATION, -1, "", -1, ""), client!!.requeteEtatPartie(partie))


    }

    @Test
    fun requeteEtatPartieAttenteQuestion(){

        val id1 = client!!.requeteCreationJoueur("IUT", "Nantes")

        val id2 = client!!.requeteCreationJoueur("BIGOT", "Aurel")

        val partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 1,1)

        assertEquals(EtatPartie(id1.id, id2.id, ETAPE.ATTENTE_QUESTION, id1.id, "", id2.id, ""), client!!.requeteEtatPartie(partie))


    }


    @Test
    fun requeteEtatPartieATTENTE_REPONSE(){

        val id1 = client!!.requeteCreationJoueur("BOSSARD", "Arthur")
        val id2 = client!!.requeteCreationJoueur("CHEDOTAL", "Julian")

        val partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 1,1)

        client!!.requetePoserQuestion(partie, id1.id, id1.cle, "A-t-il les yeux verts ?")

        assertEquals(EtatPartie(id1.id, id2.id, ETAPE.ATTENTE_REPONSE, id1.id, "A-t-il les yeux verts ?", id2.id, ""), client!!.requeteEtatPartie(partie))


    }

    @Test
    fun requeteEtatPartieAttenteReflexion(){

        val id1 = client!!.requeteCreationJoueur("FOURNIER", "Vincent")
        val id2 = client!!.requeteCreationJoueur("GALLY", "Chianti")

        val partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 1,1)

        client!!.requetePoserQuestion(partie, id1.id, id1.cle, "A-t-il les yeux verts ?")

        client!!.requeteDonnerReponse(partie, id2.id, id2.cle, "oui")

        assertEquals(EtatPartie(id1.id, id2.id, ETAPE.ATTENTE_REFLEXION, id1.id, "A-t-il les yeux verts ?", id2.id, "oui"), client!!.requeteEtatPartie(partie))


    }

    @Test
    fun requeteEtatPartieTermine(){

        val id1 = client!!.requeteCreationJoueur("CHELLI", "Enzo")

        val id2 = client!!.requeteCreationJoueur("GUCHET", "Pierre")

        var partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 1,1)


        client!!.requetePoserQuestion(partie, id1.id, id1.cle, "A-t-il les yeux verts ?")

        client!!.requeteDonnerReponse(partie, id2.id, id2.cle, "oui")

        client!!.requeteTrouve(partie, id1.id,id1.cle, 1,1)

        assertEquals(EtatPartie(id1.id, id2.id, ETAPE.TERMINEE, id1.id, "A-t-il les yeux verts ?", id2.id, "oui"), client!!.requeteEtatPartie(partie))




    }

    @Test
    fun requeteEtatPartieAttenteQuestion2(){
        val id1 = client!!.requeteCreationJoueur("CHELLI", "Enzo")

        val id2 = client!!.requeteCreationJoueur("GUCHET", "Pierre")

        var partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 1,1)


        client!!.requetePoserQuestion(partie, id1.id, id1.cle, "A-t-il les yeux verts ?")

        client!!.requeteDonnerReponse(partie, id2.id, id2.cle, "oui")

        //le joueur 1 se trompe
        client!!.requeteTrouve(partie, id1.id,id1.cle, 3,3)

        //donc on passe maintenant à l'étape ATTENTE_QUESTION
        assertEquals(EtatPartie(id1.id, id2.id, ETAPE.ATTENTE_QUESTION, id2.id, "", id1.id, ""), client!!.requeteEtatPartie(partie))
    }


    @Test
    fun requeteEtatPartieAttenteReponse2(){
        val id1 = client!!.requeteCreationJoueur("CHELLI", "Enzo")

        val id2 = client!!.requeteCreationJoueur("GUCHET", "Pierre")

        var partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 1,1)


        client!!.requetePoserQuestion(partie, id1.id, id1.cle, "A-t-il les yeux verts ?")

        client!!.requeteDonnerReponse(partie, id2.id, id2.cle, "oui")

        //le joueur 1 se trompe
        client!!.requeteTrouve(partie, id1.id,id1.cle, 3,3)

        client!!.requetePoserQuestion(partie, id2.id, id2.cle, "test")

        assertEquals(EtatPartie(id1.id, id2.id, ETAPE.ATTENTE_REPONSE, id2.id, "test", id1.id, ""), client!!.requeteEtatPartie(partie))


    }

    @Test
    fun requeteEtatPartieAttenteReflexion2(){
        val id1 = client!!.requeteCreationJoueur("CHELLI", "Enzo")

        val id2 = client!!.requeteCreationJoueur("GUCHET", "Pierre")

        var partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 1,1)


        client!!.requetePoserQuestion(partie, id1.id, id1.cle, "A-t-il les yeux verts ?")

        client!!.requeteDonnerReponse(partie, id2.id, id2.cle, "oui")

        //le joueur 1 se trompe
        client!!.requeteTrouve(partie, id1.id,id1.cle, 3,3)

        client!!.requetePoserQuestion(partie, id2.id, id2.cle, "test")

        client!!.requeteDonnerReponse(partie, id1.id, id1.cle, "oui")

        assertEquals(EtatPartie(id1.id, id2.id, ETAPE.ATTENTE_REFLEXION, id2.id, "test", id1.id, "oui"), client!!.requeteEtatPartie(partie))


    }

    @Test
    fun requeteEtatPartieTerminee2(){
        val id1 = client!!.requeteCreationJoueur("CHELLI", "Enzo")

        val id2 = client!!.requeteCreationJoueur("GUCHET", "Pierre")

        var partie = client!!.requeteCreationPartie(id1.id, id1.cle)

        client!!.requeteRejoindrePartie(partie, id2.id, id2.cle)

        client!!.requeteChoixPersonnage(partie, id1.id, id1.cle, 0, 0)

        client!!.requeteChoixPersonnage(partie, id2.id, id2.cle, 1,1)


        client!!.requetePoserQuestion(partie, id1.id, id1.cle, "A-t-il les yeux verts ?")

        client!!.requeteDonnerReponse(partie, id2.id, id2.cle, "oui")

        //le joueur 1 se trompe
        client!!.requeteTrouve(partie, id1.id,id1.cle, 3,3)

        client!!.requetePoserQuestion(partie, id2.id, id2.cle, "test")

        client!!.requeteDonnerReponse(partie, id1.id, id1.cle, "oui")

        //Le joueur 2 devine le personnage du joueur 1 et donc trouve la bonne réponse
        client!!.requeteTrouve(partie, id2.id, id2.cle, 0,0)

        //l'etat doit donc passer à termine

        assertEquals(EtatPartie(id1.id, id2.id, ETAPE.TERMINEE, id2.id, "test", id1.id, "oui"), client!!.requeteEtatPartie(partie))




    }


    @AfterEach
    fun finalisation_client(){
        stopServer(process!!)
    }










}