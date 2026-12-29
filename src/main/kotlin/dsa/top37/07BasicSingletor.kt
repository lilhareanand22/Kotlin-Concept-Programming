package dsa.top37



fun main() {
    AppConfig.theme = "Dark"
    AppConfig.showConfig()
}



object AppConfig {
    var theme: String = "Light"
    var language: String = "English"

    fun showConfig() {
        println("Theme: $theme, Language: $language")
    }
}