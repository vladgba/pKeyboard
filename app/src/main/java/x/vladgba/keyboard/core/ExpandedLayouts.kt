package x.vladgba.keyboard.core

object ExpandedLayouts {
    val names = setOf("ar", "he", "el", "tr", "it", "pt", "cs", "hu", "sv", "fi", "nb", "da")
    fun enabled(name: String) = name.removePrefix("gboardStyle_") !in names || Settings.bool(SETTING_EXPANDED_LAYOUTS, true)
}
