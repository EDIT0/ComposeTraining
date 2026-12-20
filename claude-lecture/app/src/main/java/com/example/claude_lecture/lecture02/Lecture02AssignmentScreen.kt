package com.example.claude_lecture.lecture02

import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.claude_lecture.lecture01.SelfIntroduction
import com.example.claude_lecture.ui.theme.AppTheme
import com.example.claude_lecture.ui.theme.ClaudelectureTheme

// 2강 과제
// [x] 과제 1: SelfIntroduction에 modifier 파라미터 + padding(16.dp) → 아래 SelfIntroductionModifierSection (수정 코드는 lecture01/Lecture01AssignmentScreen.kt)
// [x] 과제 2: Modifier 순서 예제 A와 B를 Preview에 나란히 → 아래 ModifierOrderComparePreview
// [x] 과제 3: ProfileCard (원형 이니셜 + 이름/소개, 배경색 + 둥근 모서리)
// [x] 과제 4: ProfileCard 3개를 Arrangement.spacedBy(8.dp)로 세로 배치

@Composable
fun Lecture02AssignmentScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        SelfIntroductionModifierSection()
        ModifierOrderCompareSection()
        ProfileCardSection()
    }
}

@Composable
private fun AssignmentTitle(text: String) {
    Text(text = text, style = AppTheme.typography.title)
}

// ─────────────────────────────────────────────
// 과제 1: SelfIntroduction에 modifier 파라미터 + 안쪽 여백 16.dp
// 실제 수정은 1강의 SelfIntroduction에 했음 (lecture01/Lecture01AssignmentScreen.kt)
//
//   @Composable
//   fun SelfIntroduction(modifier: Modifier = Modifier) {
//       Column(modifier = modifier.padding(16.dp)) { ... }
//   }
//
// 아래처럼 부르는 쪽에서 modifier를 넘겨 모양을 바꿀 수 있게 됨
// ─────────────────────────────────────────────
@Composable
private fun SelfIntroductionModifierSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        AssignmentTitle("과제 1. SelfIntroduction(modifier)")
        Text("기본 (padding 16.dp만 적용)")
        SelfIntroduction()
        Text("부르는 쪽에서 배경색 + 둥근 모서리 추가")
        SelfIntroduction(
            modifier = Modifier.background(
                color = AppTheme.colors.secondaryContainer,
                shape = RoundedCornerShape(12.dp),
            )
        )
    }
}

// 과제 2: 예제 A와 B를 나란히 (아래 ModifierOrderComparePreview 와 같은 내용)
@Composable
private fun ModifierOrderCompareSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        AssignmentTitle("과제 2. Modifier 순서 A vs B")
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            ModifierOrderExampleA()
            ModifierOrderExampleB()
        }
    }
}

// 과제 3: ProfileCard
// Row [ 원형 이니셜(Box + CircleShape) | Column(이름, 한 줄 소개) ]
@Composable
fun ProfileCard(
    name: String,
    intro: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = AppTheme.colors.surface,
                shape = RoundedCornerShape(12.dp),
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(AppTheme.colors.primary),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = name.take(1),
                color = AppTheme.colors.onPrimary,
                style = AppTheme.typography.title,
            )
        }
        Column {
            Text(text = name, style = AppTheme.typography.title)
            Text(text = intro, style = AppTheme.typography.bodySmall)
        }
    }
}

// 과제 4: 카드 3개를 Spacer 없이 spacedBy로 간격 주기
@Composable
private fun ProfileCardSection() {
    Column {
        AssignmentTitle("과제 3·4. ProfileCard 3개")
        ProfileCardList()
    }
}

@Composable
fun ProfileCardList(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        ProfileCard(name = "김민지", intro = "Compose를 배우는 중입니다.")
        ProfileCard(name = "이준호", intro = "안드로이드 개발자가 되고 싶어요.")
        ProfileCard(name = "박서연", intro = "매일 조금씩 성장하기!")
    }
}

@Preview(showBackground = true, name = "과제 1: SelfIntroduction(modifier)")
@Composable
fun SelfIntroductionModifierPreview() {
    ClaudelectureTheme {
        SelfIntroductionModifierSection()
    }
}

// 과제 2: 예제 A와 B를 나란히
// A(padding → background): 바깥에 여백이 생기고, 색은 글자 딱 맞게만 칠해짐
// B(background → padding): 색칠된 영역 안에 여백이 생겨서 색 영역이 더 넓어 보임
@Preview(showBackground = true, name = "과제 2: Modifier 순서 A vs B")
@Composable
fun ModifierOrderComparePreview() {
    ClaudelectureTheme {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            ModifierOrderExampleA()
            ModifierOrderExampleB()
        }
    }
}

@Preview(showBackground = true, name = "과제 3: ProfileCard")
@Composable
fun ProfileCardPreview() {
    ClaudelectureTheme {
        ProfileCard(
            name = "김민지",
            intro = "Compose를 배우는 중입니다.",
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, name = "과제 4: 카드 3개")
@Composable
fun ProfileCardListPreview() {
    ClaudelectureTheme {
        ProfileCardList(modifier = Modifier.padding(16.dp))
    }
}

@Preview(showBackground = true, name = "2강 과제 전체", heightDp = 900)
@Composable
fun Lecture02AssignmentPreview() {
    ClaudelectureTheme {
        Lecture02AssignmentScreen()
    }
}
