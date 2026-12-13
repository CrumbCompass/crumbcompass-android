# R8 rules for release builds.

# Gson maps API JSON onto these classes by field name via reflection.
-keep class com.crumbcompass.android.data.model.** { *; }
-keepattributes Signature, *Annotation*, InnerClasses, EnclosingMethod

# Retrofit: keep generic signatures of the API interface and suspend functions.
-keep,allowobfuscation interface com.crumbcompass.android.data.remote.ApiService
-keep,allowobfuscation,allowshrinking interface retrofit2.Call
-keep,allowobfuscation,allowshrinking class retrofit2.Response
-keep,allowobfuscation,allowshrinking class kotlin.coroutines.Continuation
