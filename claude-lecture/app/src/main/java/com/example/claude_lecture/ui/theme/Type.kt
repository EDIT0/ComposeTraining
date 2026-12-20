package com.example.claude_lecture.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ─────────────────────────────────────────────
// 글자 스타일
//    새 스타일이 필요하면 여기에 한 줄 추가
//        val 이름 = TextStyle(fontSize = .., lineHeight = .., fontWeight = ..)
//    화면에서는 AppTheme.typography.이름 으로 사용
//    (글자색은 넣지 않음 → 배경에 맞는 색이 자동 적용되어 다크 모드에서도 잘 보임)
// ─────────────────────────────────────────────
@Immutable
class AppTypography {
    private val font = FontFamily.Default

    val headline = TextStyle(fontFamily = font, fontSize = 24.sp, lineHeight = 32.sp, fontWeight = FontWeight.Bold)
    val title = TextStyle(fontFamily = font, fontSize = 18.sp, lineHeight = 26.sp, fontWeight = FontWeight.SemiBold)
    val subtitle = TextStyle(fontFamily = font, fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium) // 3강 과제 3에서 추가
    val body = TextStyle(fontFamily = font, fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.Normal)
    val bodySmall = TextStyle(fontFamily = font, fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Normal)
    val caption = TextStyle(fontFamily = font, fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Normal)
    val button = TextStyle(fontFamily = font, fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium)
}

// ═════════════════════════════════════════════
// [비교용] 기존 Type.kt (Android Studio 기본 생성 코드)
//
// 무엇으로 바뀌었나
// - 기존: Material 의 Typography 하나만 있고, 이름이 Material 고정
//         (bodyLarge, titleLarge ... 만 쓸 수 있고 새 이름 추가 불가)
// - 지금: AppTypography 에 원하는 이름으로 추가 (headline, title, body, price ...)
//         Material 이름과의 연결은 Theme.kt 의 AppTypography.toMaterial() 에서 함
//
// 기존 bodyLarge(16sp)  → 지금 body(16sp)       (같은 값)
// 기존 titleLarge(22sp, 주석 처리돼 있었음) → 지금 title(18sp)
// ═════════════════════════════════════════════
// // Set of Material typography styles to start with
// val Typography = Typography(
//     bodyLarge = TextStyle(
//         fontFamily = FontFamily.Default,
//         fontWeight = FontWeight.Normal,
//         fontSize = 16.sp,
//         lineHeight = 24.sp,
//         letterSpacing = 0.5.sp
//     )
//     /* Other default text styles to override
//     titleLarge = TextStyle(
//         fontFamily = FontFamily.Default,
//         fontWeight = FontWeight.Normal,
//         fontSize = 22.sp,
//         lineHeight = 28.sp,
//         letterSpacing = 0.sp
//     ),
//     labelSmall = TextStyle(
//         fontFamily = FontFamily.Default,
//         fontWeight = FontWeight.Medium,
//         fontSize = 11.sp,
//         lineHeight = 16.sp,
//         letterSpacing = 0.5.sp
//     )
//     */
// )
