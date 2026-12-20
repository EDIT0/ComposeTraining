package com.example.claude_lecture.lecture02

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.claude_lecture.ui.theme.AppTheme
import com.example.claude_lecture.ui.theme.ClaudelectureTheme

// 2강: Modifier와 레이아웃 (Row, Column, Box)
//
// 3강 과제 3: 화면의 색·글자·모양은 모두 AppTheme(ui/theme)에서 꺼내 씀
//   MaterialTheme.colorScheme.surfaceVariant   → AppTheme.colors.surface
//   MaterialTheme.colorScheme.onSurfaceVariant → AppTheme.colors.textSecondary
//   MaterialTheme.colorScheme.outlineVariant   → AppTheme.colors.divider
//   MaterialTheme.typography.headlineSmall     → AppTheme.typography.headline
//   MaterialTheme.typography.titleLarge/Medium → AppTheme.typography.title
//   MaterialTheme.typography.titleSmall        → AppTheme.typography.subtitle
//   MaterialTheme.typography.bodyMedium        → AppTheme.typography.bodySmall
//   그 밖의 이름(primary, primaryContainer, shapes.medium ...)은 AppTheme 에서도 같은 이름

@Composable
fun Lecture02Screen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        ModifierParameterSection()
        ModifierOrderSection()
        LayoutSection()
        ShapeSection()
        ArrangementSection()
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text = text, style = AppTheme.typography.title)
}

// ─────────────────────────────────────────────
// 1. Composable은 modifier 파라미터를 받는 게 관례
//    - 기본값은 Modifier (아무 효과 없음)
//    - 받은 modifier는 가장 바깥 레이아웃에 붙임
//    → 부르는 쪽에서 여백·크기 등을 바꿀 수 있게 됨
// ─────────────────────────────────────────────
@Composable
fun Badge(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        // 3강 과제 3: 글자색 → 배경(surface)의 짝인 textSecondary
        color = AppTheme.colors.textSecondary,
        modifier = modifier
            // 3강 과제 3: Color(0xFFE0E0E0) 회색 → AppTheme.colors.surface
            .background(AppTheme.colors.surface)
            .padding(8.dp),
    )
}

@Composable
private fun ModifierParameterSection() {
    Column {
        SectionTitle("1. modifier 파라미터")
        Badge(text = "기본 Badge")
        Badge(text = "부르는 쪽에서 위쪽 여백 추가", modifier = Modifier.padding(top = 8.dp))
    }
}

// ─────────────────────────────────────────────
// 2. Modifier는 위에서 아래로 순서대로 적용된다
//    A: padding → background  : 여백을 먼저 주고 그 안쪽만 색칠
//    B: background → padding  : 먼저 색칠하고 그 안쪽에 여백
// ─────────────────────────────────────────────
@Composable
fun ModifierOrderExampleA() {
    Text(
        text = "예제 A",
        color = AppTheme.colors.onPrimaryContainer,
        modifier = Modifier
            .padding(16.dp)
            // 3강 과제 3: Color(0xFF90CAF9) 하늘색 → AppTheme.colors.primaryContainer
            .background(AppTheme.colors.primaryContainer),
    )
}

@Composable
fun ModifierOrderExampleB() {
    Text(
        text = "예제 B",
        color = AppTheme.colors.onPrimaryContainer,
        modifier = Modifier
            // 3강 과제 3: Color(0xFF90CAF9) 하늘색 → AppTheme.colors.primaryContainer
            .background(AppTheme.colors.primaryContainer)
            .padding(16.dp),
    )
}

@Composable
private fun ModifierOrderSection() {
    Column {
        SectionTitle("2. Modifier 순서")
        Row {
            ModifierOrderExampleA()
            ModifierOrderExampleB()
        }
    }
}

// ─────────────────────────────────────────────
// 3. 기본 레이아웃
//    Column: 세로로 쌓기 / Row: 가로로 놓기 / Box: 겹쳐 놓기
//    verticalAlignment, contentAlignment 로 정렬
// ─────────────────────────────────────────────
@Composable
private fun LayoutSection() {
    Column {
        SectionTitle("3. Row / Column / Box")
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    // 3강 과제 3: Color(0xFFFFCC80) 주황 → AppTheme.colors.tertiaryContainer
                    .background(AppTheme.colors.tertiaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Text("Box", color = AppTheme.colors.onTertiaryContainer)
            }
            Spacer(modifier = Modifier.padding(start = 8.dp))
            Column {
                Text("Row 안의 Column")
                Text("두 번째 줄")
            }
        }
    }
}

// ─────────────────────────────────────────────
// 4. 모양 (Shape)
//    clip(shape) 또는 background(color, shape) 로 모양을 줌
//    CircleShape: 원 / RoundedCornerShape(n.dp): 둥근 모서리
// ─────────────────────────────────────────────
@Composable
private fun ShapeSection() {
    Column {
        SectionTitle("4. CircleShape / RoundedCornerShape")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    // 3강 과제 3: Color(0xFFA5D6A7) 초록 → AppTheme.colors.secondaryContainer
                    .background(AppTheme.colors.secondaryContainer),
            )
            Box(
                modifier = Modifier
                    .size(48.dp)
                    // 3강 과제 3: Color(0xFFCE93D8) 보라 → AppTheme.colors.tertiaryContainer
                    .background(AppTheme.colors.tertiaryContainer, RoundedCornerShape(12.dp)),
            )
        }
    }
}

// ─────────────────────────────────────────────
// 5. 간격 주기
//    Spacer: 원하는 곳에 빈 공간을 하나씩 끼워 넣음
//    Arrangement.spacedBy: 자식들 사이에 같은 간격을 한 번에
// ─────────────────────────────────────────────
@Composable
private fun ArrangementSection() {
    Column {
        SectionTitle("5. Spacer vs Arrangement.spacedBy")
        Row {
            Column(modifier = Modifier.weight(1f)) {
                Text("Spacer 사용")
                GrayBar()
                Spacer(modifier = Modifier.height(8.dp))
                GrayBar()
                Spacer(modifier = Modifier.height(8.dp))
                GrayBar()
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("spacedBy 사용")
                GrayBar()
                GrayBar()
                GrayBar()
            }
        }
    }
}

@Composable
private fun GrayBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth(0.8f)
            .height(16.dp)
            // 3강 과제 3: Color.LightGray → AppTheme.colors.divider
            .background(AppTheme.colors.divider),
    )
}

@Preview(showBackground = true, heightDp = 900)
@Composable
fun Lecture02Preview() {
    ClaudelectureTheme {
        Lecture02Screen()
    }
}
