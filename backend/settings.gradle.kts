/**
 * Das ist die Einstellungsdatei für das Backend-Projekt.
 * Hier wird der Name des Projekts festgelegt, damit es in der Build-Umgebung korrekt identifiziert werden kann.
 * Außerdem wird das Plugin für die Verwaltung von Java-Toolchains eingebunden, um sicherzustellen, dass die richtige Java-Version
 * für den Bau und die Ausführung der Anwendung verwendet wird.
 */
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention").version("1.0.0")
}

rootProject.name = "backend"
