package com.example.claude_lecture.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.dp

// ─────────────────────────────────────────────
// 모양 (모서리)
//    새 모양이 필요하면 여기에 한 줄 추가
//        val 이름 = RoundedCornerShape(n.dp)
//    화면에서는 AppTheme.shapes.이름 으로 사용
// ─────────────────────────────────────────────
@Immutable
class AppShapes {
    val small = RoundedCornerShape(4.dp)
    val medium = RoundedCornerShape(8.dp)
    val card = RoundedCornerShape(12.dp)
    val large = RoundedCornerShape(16.dp)
    val circle = CircleShape
}
