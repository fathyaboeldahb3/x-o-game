# Proguard rules for the application
-keep class com.game.tictactoe.** { *; }
-keep class androidx.** { *; }
-keep class kotlinx.** { *; }

# Keep enums
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Keep Compose related
-keep @androidx.compose.** class * { *; }
