
import info.but1.sae2025.QuiEstCeClient
import info.but1.sae2025.data.Personnage
import javafx.application.Application
import javafx.scene.Scene
import javafx.stage.Screen
import javafx.stage.Stage
import kotlinx.io.IOException
import quiestcegame.controller.ControleurChoixPersonnageBouton
import quiestcegame.controller.ControleurCompteurColonne
import quiestcegame.controller.ControleurCompteurLigne
import quiestcegame.controller.ControleurCreerPartieBouton
import quiestcegame.controller.ControleurEnvoyerQuestionBouton
import quiestcegame.controller.ControleurGrilleJ2Bouton
import quiestcegame.controller.ControleurGrilleMoiBouton
import quiestcegame.controller.ControleurIndentificationBouton
import quiestcegame.controller.ControleurNewGameBouton
import quiestcegame.controller.ControleurReponseQuestionBouton
import quiestcegame.controller.*
import quiestcegame.model.Modele
import quiestcegame.controller.ControleurRejoindrePartieBouton
import quiestcegame.timer.TimerTaskConnex
import java.awt.Toolkit
import java.io.File
import java.util.concurrent.atomic.AtomicBoolean

class Main : Application() {

    override fun start(stage : Stage) {

        var vue = Vue()
        val modele = Modele()

        var connexTask = TimerTaskConnex(vue, modele)
        vue.timerConnexion.schedule(connexTask, 1000, 2000)


        vue.initialisation_ident()

        //pour les tests
        //vue.initialisation_Connex()

        var liste_image = listOf<List<Personnage>>(listOf<Personnage>(
            Personnage("", "", "POIRIER_Alex.jpg"),
            Personnage("", "", "POIRIER_Alex.jpg"),
            Personnage("", "", "POIRIER_Alex.jpg"),
            Personnage("", "", "POIRIER_Alex.jpg"),
            Personnage("", "", "POIRIER_Alex.jpg"),
            Personnage("", "", "POIRIER_Alex.jpg")),

            listOf<Personnage>(
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg")),

            listOf<Personnage>(
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg")),

            listOf<Personnage>(
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg"),
                Personnage("", "", "POIRIER_Alex.jpg")))
        //pour les tests
        //vue.initialisation_partie(123, liste_image, "Initialisation: selectionnez votre personnage")

        //controleurs
        var controleurCP = ControleurCreerPartieBouton(vue,modele)
        vue.abonneBoutonCreerPartie(controleurCP)

        var controleurNG = ControleurNewGameBouton(vue, modele)
        vue.abonneBoutonNewGame(controleurNG)

        var controleurCL = ControleurCompteurLigne(vue, modele)
        vue.abonneBoutonContLigne(controleurCL)

        var controleurCC = ControleurCompteurColonne(vue, modele)
        vue.abonneBoutonContColonne(controleurCC)

        var controleurEQB = ControleurEnvoyerQuestionBouton(vue, modele)
        vue.abonneBoutonEnvoieQuestion(controleurEQB)
        //vue.envQuesB.isDisable = false

        var controleurRQB = ControleurReponseQuestionBouton(vue,  modele)
        vue.abonneBoutonEnvoieReponse(controleurRQB)
        //vue.j2QestTF.text = "test test"
        //vue.ouiB.isDisable = false
        //vue.nonB.isDisable = false

        var controleurGJB = ControleurGrilleJ2Bouton(vue, modele)
        vue.abonneJ2GrilleBouton(controleurGJB)

        var controleurGMB = ControleurGrilleMoiBouton(vue, modele)
        vue.abonneMoiGrilleBouton(controleurGMB)

        var controleurIdent = ControleurIndentificationBouton(vue, modele)
        vue.abonneIdentification(controleurIdent)

        // pour les tests
        var controleurGP = ControleurGriserPerso(vue, modele)
        vue.abonneImagePersonnage(controleurGP)


        var controleurCPB = ControleurChoixPersonnageBouton(vue, modele)
        vue.abonneChoisirJoueurBouton(controleurCPB)
        //vue.devPersB.isDisable = false

        var controleurRPB = ControleurRejoindrePartieBouton(vue,modele)
        vue.abonneRejoindrePartieBouton(controleurRPB)

        /*
        var controleurCNTC = ControleurCompteurNavigueTouchesColonne(vue, modele)
        var controleurCNTL = ControleurCompteurNavigueTouchesLigne(vue, modele)
        vue.addEventHandler<KeyEvent>(KeyEvent.KEY_PRESSED,controleurCNTC)
        vue.addEventHandler<KeyEvent>(KeyEvent.KEY_PRESSED,controleurCNTL)
        */

        //var controleurHover = ControleurHover(vue, modele)
        //vue.abonneHover(controleurHover)
        vue.requestFocus()

        //arrete le timer à la fermeture de la fenêtre
        val fermetureF = FermetureFenetre(vue)
        stage.onCloseRequest = fermetureF

        val screenBounds = Screen.getPrimary().bounds
        val width = screenBounds.width / 2.01
        val height = screenBounds.height / 1.2

        val scene = Scene(vue, width, height)
        //scene.stylesheets.add(Vue::class.java.getResource("style.css").toExternalForm())
        stage.title = "Qui-Est-Ce ?"
        stage.scene = scene
        stage.show()
    }

}

fun main() {
    Application.launch(Main::class.java)
}


fun serverRun(): Pair<Process, Int> {
    val javapath = System.getenv("JAVA_HOME")?.let { "$it/bin/java" } ?: "java"
    val port = findFreePort().toString()
    // val logFile = File("server-log-$port.txt").apply { createNewFile() }

    val process = ProcessBuilder(javapath, "-jar", "server-all.jar", "127.0.0.1", port, "resources/")
        .directory(File("client"))
        .redirectErrorStream(true)
        .start()

    val serverReady = AtomicBoolean(false)

    val logThread = Thread {
        try {
            process.inputStream.bufferedReader().useLines { lines ->
                lines.forEach { line ->
                    // Affiche les logs du serveur
                    // println("[serveur] $line")
                    // logFile.appendText("$line\n")
                    if ("Responding at" in line) {
                        serverReady.set(true)
                    }
                }
            }
        } catch (e: IOException) {
            if (!process.isAlive) {
                println("💡 Le processus est terminé, arrêt normal du thread de log.")
            } else {
                println("❌ Erreur lors de la lecture du flux : ${e.message}")
            }
        }
    }

    logThread.start()

    val start = System.currentTimeMillis()
    while (!serverReady.get()) {
        if (System.currentTimeMillis() - start > 10_000) {
            throw RuntimeException("⏰ Timeout : le serveur ne s'est pas lancé à temps.\n")
        }
        Thread.sleep(100)
    }

    println("✅ Serveur prêt sur le port $port")
    return process to port.toInt()
}


// Stop l'éxécution du serveur
fun stopServer(process: Process) {
    process.destroy()
    process.waitFor()
    println("🛑 Serveur arrêté (code ${process.exitValue()})")
}

// Trouve un port libre
fun findFreePort(): Int {
    java.net.ServerSocket(0).use { socket ->
        return socket.localPort
    }
}