# MyApp

一个基于 Kotlin + Gradle 的 Android 项目框架，采用 MVVM 架构分层。

## 项目结构

```
.
├── settings.gradle.kts          # 项目与模块声明
├── build.gradle.kts             # 顶层构建脚本
├── gradle.properties            # Gradle / AndroidX 配置
├── gradle/wrapper/              # Gradle Wrapper 配置
└── app/
    ├── build.gradle.kts         # 应用模块构建脚本
    ├── proguard-rules.pro       # 代码混淆规则
    └── src/main/
        ├── AndroidManifest.xml  # 应用清单
        ├── java/com/example/myapp/
        │   ├── MainActivity.kt       # 入口 Activity（UI 层）
        │   ├── data/                 # 数据层
        │   │   ├── User.kt
        │   │   └── UserRepository.kt
        │   └── ui/                   # UI / ViewModel 层
        │       └── MainViewModel.kt
        └── res/                 # 资源文件
            ├── layout/
            ├── values/
            ├── drawable/
            └── mipmap-anydpi-v26/
```

## 架构分层（MVVM）

- **View（`MainActivity`）**：负责绑定布局、观察 ViewModel 状态并更新视图。
- **ViewModel（`MainViewModel`）**：持有 UI 状态，通过 `LiveData` 暴露数据，从 Repository 获取数据。
- **Data（`UserRepository`）**：数据层接口与实现，可替换为 Room / Retrofit 等真实数据源。

## 运行方式

1. 使用 Android Studio 打开项目根目录，等待 Gradle 同步完成。
2. 连接真机或启动模拟器。
3. 点击 Run 运行 `app` 模块，或命令行执行：

```bash
./gradlew assembleDebug
```

## 技术栈

- Kotlin 1.9.10
- Android Gradle Plugin 8.2.0 / Gradle 8.2
- minSdk 24 / targetSdk 34
- AndroidX、Material Components、Lifecycle（ViewModel + LiveData）、ViewBinding、协程
