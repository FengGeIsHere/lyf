# ProGuard / R8 代码混淆规则

# 保留 Kotlin 元数据，反射相关库依赖此信息
-keep class kotlin.Metadata { *; }

# 保留泛型签名信息（用于类型反射）
-keepattributes Signature
-keepattributes *Annotation*
-keepattributes EnclosingMethod
-keepattributes InnerClasses

# AndroidX 相关规则由库自身通过 consumer rules 提供
-dontwarn androidx.**
