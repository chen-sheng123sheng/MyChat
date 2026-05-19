plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.dagger.hilt.android)
    alias(libs.plugins.ksp)
    id("kotlin-parcelize")
}

android {
    namespace = "com.example.mychat"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.mychat"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // Room数据库schema导出目录
        javaCompileOptions {
            annotationProcessorOptions {
                arguments += mapOf("room.schemaLocation" to "$projectDir/schemas")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }

    // 启用视图绑定 (先只启用ViewBinding，DataBinding稍后添加)
    buildFeatures {
        viewBinding = true
        // dataBinding = true  // 暂时注释，避免复杂性
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.core)
    implementation(libs.androidx.compose.material.icons.extended)
    // 添加SplashScreen API依赖
    implementation(libs.androidx.core.splashscreen)
    // 添加MMKV依赖
    implementation(libs.mmkv)
    // 添加Coil图片加载依赖
    implementation(libs.coil.compose)
    implementation(libs.coil.gif)

    // Navigation
//    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)
    implementation(libs.androidx.hilt.navigation.compose)

    // Hilt
    implementation(libs.hilt.android)
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    implementation(libs.androidx.compose.material)
    implementation(libs.androidx.lifecycle.process)
    implementation(libs.androidx.compose.runtime)
    ksp(libs.hilt.compiler)
    ksp(libs.androidx.room.compiler)

    // Retrofit
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.okhttp.logging.interceptor)

    // Lifecycle
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)

    // AutoSize 屏幕适配框架
    implementation(libs.autosize)

    // CameraX dependencies
    implementation(libs.androidx.camera.camera2)
    implementation(libs.androidx.camera.lifecycle)
    implementation(libs.androidx.camera.view)
    implementation(libs.androidx.camera.extensions)

    // uCrop
    implementation(libs.ucrop)
    
    // MediaPipe dependencies（根据 attention_fatigue AAR 文档升级到 0.10.9）
    implementation(libs.tasks.vision)
    // 阿里云OSS依赖
    implementation(libs.oss.android.sdk)
    // Google Guava - 支持ListenableFuture
    implementation(libs.guava)
    
    // Paging
    implementation(libs.androidx.paging.runtime.ktx)
    implementation(libs.androidx.paging.compose)

    // Kotlin Coroutines
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.serialization.core)

    // Gson
    implementation(libs.gson)

    // MPAndroidChart
    implementation(libs.mpandroidchart)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    implementation(libs.lottie.compose)
    
    // Media3 ExoPlayer依赖，替换旧版ExoPlayer，消除过期API警告
    implementation(libs.androidx.media3.exoplayer)
    implementation(libs.androidx.media3.datasource)
    implementation(libs.androidx.media3.ui)

    // Markwon
    implementation(libs.core)
    implementation(libs.ext.latex)
    implementation(libs.image.coil)
    implementation(libs.ext.strikethrough)
    implementation(libs.ext.tables)
    implementation(libs.inline.parser)
    
    // SVGA 动画支持
    implementation(libs.svga)

    //刷新控件(上拉加载 下拉刷新)
    implementation(libs.composesmartrefresh)
    // Compose UI 系统的基础几何工具包，提供了所有与位置、尺寸、形状相关的核心类
    implementation(libs.androidx.compose.ui.geometry)

    //腾讯IM
    implementation(libs.imsdk.plus)
    implementation(libs.liteav)
}