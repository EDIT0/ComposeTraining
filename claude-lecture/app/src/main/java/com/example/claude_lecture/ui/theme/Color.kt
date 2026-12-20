package com.example.claude_lecture.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

// ─────────────────────────────────────────────
// 1) 팔레트: 실제 색 값 (색상 코드 이름 그대로)
//    새 색이 필요하면 여기에 한 줄 추가
//    ⚠️ 화면에서 직접 쓰면 다크 모드에서 안 바뀜 → 화면에서는 AppTheme.colors 사용
// ─────────────────────────────────────────────
val color_ffffff = Color(0xFFFFFFFF)
val color_000000 = Color(0xFF000000)

// 회색
val color_f5f5f5 = Color(0xFFF5F5F5)
val color_e0e0e0 = Color(0xFFE0E0E0)
val color_9e9e9e = Color(0xFF9E9E9E)
val color_616161 = Color(0xFF616161)
val color_424242 = Color(0xFF424242)
val color_1e1e1e = Color(0xFF1E1E1E)
val color_121212 = Color(0xFF121212)

// 글자
val color_1c1b1f = Color(0xFF1C1B1F)
val color_e6e1e5 = Color(0xFFE6E1E5)

// 브랜드 (보라)
val color_6650a4 = Color(0xFF6650A4)
val color_d0bcff = Color(0xFFD0BCFF)
val color_381e72 = Color(0xFF381E72)
val color_eaddff = Color(0xFFEADDFF)
val color_4f378b = Color(0xFF4F378B)
val color_21005d = Color(0xFF21005D)

// 보조 (연보라)
val color_e8def8 = Color(0xFFE8DEF8)
val color_4a4458 = Color(0xFF4A4458)
val color_1d192b = Color(0xFF1D192B)

// 포인트 (분홍)
val color_ffd8e4 = Color(0xFFFFD8E4)
val color_633b48 = Color(0xFF633B48)
val color_31111d = Color(0xFF31111D)

// 테두리
val color_79747e = Color(0xFF79747E)
val color_938f99 = Color(0xFF938F99)

// 에러 (빨강)
val color_b3261e = Color(0xFFB3261E)
val color_f2b8b5 = Color(0xFFF2B8B5)
val color_601410 = Color(0xFF601410)

// ─────────────────────────────────────────────
// 2) 역할: 화면에서 쓰는 색 (라이트 / 다크 자동 전환)
//    새 역할이 필요하면 여기에 한 줄 추가
//        val 이름 = pick(light = 라이트색, dark = 다크색)
//    화면에서는 AppTheme.colors.이름 으로 사용
// ─────────────────────────────────────────────
@Immutable
class AppColors(private val isDark: Boolean) {
    private fun pick(light: Color, dark: Color) = if (isDark) dark else light

    // 브랜드
    val primary = pick(light = color_6650a4, dark = color_d0bcff)
    val onPrimary = pick(light = color_ffffff, dark = color_381e72)
    val primaryContainer = pick(light = color_eaddff, dark = color_4f378b)
    val onPrimaryContainer = pick(light = color_21005d, dark = color_eaddff)

    // 보조 / 포인트 (3강 과제 3에서 추가)
    val secondaryContainer = pick(light = color_e8def8, dark = color_4a4458)
    val onSecondaryContainer = pick(light = color_1d192b, dark = color_e8def8)
    val tertiaryContainer = pick(light = color_ffd8e4, dark = color_633b48)
    val onTertiaryContainer = pick(light = color_31111d, dark = color_ffd8e4)

    // 배경
    val background = pick(light = color_ffffff, dark = color_121212)
    val surface = pick(light = color_f5f5f5, dark = color_1e1e1e)

    // 글자
    val textPrimary = pick(light = color_1c1b1f, dark = color_e6e1e5)
    val textSecondary = pick(light = color_616161, dark = color_9e9e9e)

    // 선
    val divider = pick(light = color_e0e0e0, dark = color_424242)
    val outline = pick(light = color_79747e, dark = color_938f99) // 3강 과제 3에서 추가

    // 상태
    val error = pick(light = color_b3261e, dark = color_f2b8b5)
    val onError = pick(light = color_ffffff, dark = color_601410)
}

// ═════════════════════════════════════════════
// [비교용] 기존 Color.kt (Android Studio 기본 생성 코드)
//
// 무엇으로 바뀌었나
// - Purple40 (0xFF6650a4)  → color_6650a4  → AppColors.primary 의 라이트 값
// - Purple80 (0xFFD0BCFF)  → color_d0bcff  → AppColors.primary 의 다크 값
// - PurpleGrey40/80, Pink40/80 → 삭제
//     기존엔 secondary/tertiary 로 쓰였는데, 지금은 Material 기본값을 씀
//     (필요하면 팔레트에 추가하고 AppColors 에 역할을 만들면 됨)
// - 기존엔 "색 이름"만 있고 라이트/다크 짝은 Theme.kt 에서 따로 정했음
//   → 지금은 AppColors 에서 pick(light, dark) 한 줄로 같이 정함
// ═════════════════════════════════════════════
// val Purple80 = Color(0xFFD0BCFF)
// val PurpleGrey80 = Color(0xFFCCC2DC)
// val Pink80 = Color(0xFFEFB8C8)
//
// val Purple40 = Color(0xFF6650a4)
// val PurpleGrey40 = Color(0xFF625b71)
// val Pink40 = Color(0xFF7D5260)
