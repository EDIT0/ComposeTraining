package com.example.claude_lecture.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf

// ─────────────────────────────────────────────
// 화면에서 꺼내 쓰는 입구
//    AppTheme.colors.primary
//    AppTheme.typography.title
//    AppTheme.shapes.card
// ─────────────────────────────────────────────
object AppTheme {
    val colors: AppColors
        @Composable @ReadOnlyComposable get() = LocalAppColors.current

    val typography: AppTypography
        @Composable @ReadOnlyComposable get() = LocalAppTypography.current

    val shapes: AppShapes
        @Composable @ReadOnlyComposable get() = LocalAppShapes.current
}

private val LocalAppColors = staticCompositionLocalOf { AppColors(isDark = false) }
private val LocalAppTypography = staticCompositionLocalOf { AppTypography() }
private val LocalAppShapes = staticCompositionLocalOf { AppShapes() }

@Composable
fun ClaudelectureTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = remember(darkTheme) { AppColors(isDark = darkTheme) }
    val typography = remember { AppTypography() }
    val shapes = remember { AppShapes() }

    CompositionLocalProvider(
        LocalAppColors provides colors,
        LocalAppTypography provides typography,
        LocalAppShapes provides shapes,
    ) {
        // Button, Card, TextField 같은 Material 컴포넌트도 우리 값을 쓰도록 연결
        MaterialTheme(
            colorScheme = colors.toMaterial(darkTheme),
            typography = typography.toMaterial(),
            shapes = shapes.toMaterial(),
            content = content,
        )
    }
}

// ─────────────────────────────────────────────
// 우리 값 → Material 값 연결
// (여기 연결하지 않은 Material 색은 Material 기본값을 씀)
// ─────────────────────────────────────────────
private fun AppColors.toMaterial(isDark: Boolean): ColorScheme {
    val base = if (isDark) darkColorScheme() else lightColorScheme()
    return base.copy(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = primaryContainer,
        onPrimaryContainer = onPrimaryContainer,
        secondaryContainer = secondaryContainer,
        onSecondaryContainer = onSecondaryContainer,
        tertiaryContainer = tertiaryContainer,
        onTertiaryContainer = onTertiaryContainer,
        background = background,
        onBackground = textPrimary,
        surface = background,
        onSurface = textPrimary,
        surfaceVariant = surface,
        onSurfaceVariant = textSecondary,
        outlineVariant = divider,
        outline = outline,
        error = error,
        onError = onError,
    )
}

private fun AppTypography.toMaterial() = Typography().copy(
    headlineSmall = headline,
    titleLarge = title,
    titleMedium = title,
    titleSmall = subtitle,
    bodyLarge = body,
    bodyMedium = bodySmall,
    bodySmall = caption,
    labelLarge = button,
)

private fun AppShapes.toMaterial() = Shapes(
    small = small,
    medium = medium,
    large = large,
)

// ═════════════════════════════════════════════
// [비교용] 기존 Theme.kt (Android Studio 기본 생성 코드)
//
// 무엇으로 바뀌었나
// 1. DarkColorScheme / LightColorScheme (라이트·다크 색을 따로 두 벌 정의)
//    → AppColors(isDark) 하나로 합침. 역할마다 pick(light, dark) 로 짝을 같이 적음
//    → Material 쪽에는 AppColors.toMaterial() 로 연결
//
// 2. dynamicColor (Android 12+ 에서 배경화면 색 따라가기)
//    → 삭제. 켜져 있으면 내가 정한 색이 무시되기 때문
//
// 3. MaterialTheme(colorScheme, typography) 만 제공
//    → 그대로 제공하면서, 추가로 CompositionLocalProvider 로
//      AppTheme.colors / typography / shapes 를 꺼내 쓸 수 있게 함
//
// 4. shapes 는 기존엔 아예 없었음 (Material 기본값)
//    → AppShapes 추가 + AppShapes.toMaterial() 로 연결
//
// 화면에서 쓰는 법 비교
//    기존: MaterialTheme.colorScheme.primary   (Material 이 정한 이름만)
//    지금: AppTheme.colors.primary             (내가 추가한 이름도 가능)
//          MaterialTheme.colorScheme.primary 도 여전히 동작함
// ═════════════════════════════════════════════
// private val DarkColorScheme = darkColorScheme(
//     primary = Purple80,
//     secondary = PurpleGrey80,
//     tertiary = Pink80
// )
//
// private val LightColorScheme = lightColorScheme(
//     primary = Purple40,
//     secondary = PurpleGrey40,
//     tertiary = Pink40
//
//     /* Other default colors to override
//     background = Color(0xFFFFFBFE),
//     surface = Color(0xFFFFFBFE),
//     onPrimary = Color.White,
//     onSecondary = Color.White,
//     onTertiary = Color.White,
//     onBackground = Color(0xFF1C1B1F),
//     onSurface = Color(0xFF1C1B1F),
//     */
// )
//
// @Composable
// fun ClaudelectureTheme(
//     darkTheme: Boolean = isSystemInDarkTheme(),
//     // Dynamic color is available on Android 12+
//     dynamicColor: Boolean = true,
//     content: @Composable () -> Unit
// ) {
//     val colorScheme = when {
//         dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
//             val context = LocalContext.current
//             if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
//         }
//
//         darkTheme -> DarkColorScheme
//         else -> LightColorScheme
//     }
//
//     MaterialTheme(
//         colorScheme = colorScheme,
//         typography = Typography,
//         content = content
//     )
// }
