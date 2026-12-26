-dontobfuscate
-keep class dev.codesurgen.ruta.** { *; }
-keep class kotlin.Unit { *; }
-keep interface kotlinx.coroutines.** { *; }
-keep class kotlinx.coroutines.** { *; }
-keep class androidx.startup.** { *; }
-keep class androidx.lifecycle.** { *; }
-keep class androidx.savedstate.** { *; }
-keep class androidx.activity.** { *; }
-keep class androidx.compose.** { *; }
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}
-dontwarn android.os.**
-dontwarn java.lang.invoke.**
-dontwarn org.codehaus.mojo.animal_sniffer.**
