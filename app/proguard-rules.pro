# ML Kit discovers and instantiates these registrars via reflection.
# R8 full mode removes their no-arg constructors without explicit keep rules.
-keep class com.google.mlkit.nl.translate.NaturalLanguageTranslateRegistrar {
    public <init>();
}
-keep class com.google.mlkit.common.internal.CommonComponentRegistrar {
    public <init>();
}
