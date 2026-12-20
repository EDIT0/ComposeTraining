package com.example.claude_lecture.lecture01

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.claude_lecture.ui.theme.AppTheme
import com.example.claude_lecture.ui.theme.ClaudelectureTheme

// 1강: Composable 함수와 Text 기초

@Composable
fun Lecture01Screen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        ComposableSection()
        ParameterSection()
        ColumnSection()
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text = text, style = AppTheme.typography.title)
}

// ─────────────────────────────────────────────
// 1. @Composable 함수
//    - 화면 조각을 그리는 함수. 반환값 없이 UI를 "내보낸다"
//    - 이름은 대문자로 시작 (명사형: HelloText, ProfileCard ...)
//    - Text(...)도 Compose가 제공하는 Composable
// ─────────────────────────────────────────────
@Composable
fun HelloText() {
    Text(text = "Hello Compose!")
}

@Composable
private fun ComposableSection() {
    Column {
        SectionTitle("1. @Composable 함수와 Text")
        HelloText()
    }
}

// ─────────────────────────────────────────────
// 2. 파라미터로 재사용하기
//    같은 Composable에 다른 값을 넘기면 다른 내용을 그린다
//    문자열 안에서 $변수 로 값을 끼워 넣을 수 있다
// ─────────────────────────────────────────────
@Composable
fun NameTag(name: String) {
    Text(text = "이름: $name")
}

@Composable
private fun ParameterSection() {
    Column {
        SectionTitle("2. 파라미터")
        NameTag(name = "철수")
        NameTag(name = "영희")
    }
}

// ─────────────────────────────────────────────
// 3. 여러 Text를 쌓으려면 Column
//    Column 없이 Text 여러 개를 내보내면, 부모 레이아웃에 따라
//    글자가 겹쳐 보일 수 있다 (예: Box 안, Preview 단독 표시)
//    → 여러 줄을 그리는 Composable은 안에서 Column으로 감싸는 게 안전
// ─────────────────────────────────────────────
@Composable
fun TwoLines() {
    Column {
        Text(text = "첫 번째 줄")
        Text(text = "두 번째 줄")
    }
}

@Composable
private fun ColumnSection() {
    Column {
        SectionTitle("3. Column으로 세로 쌓기")
        TwoLines()
    }
}

@Preview(showBackground = true, name = "1강 강의")
@Composable
fun Lecture01Preview() {
    ClaudelectureTheme {
        Lecture01Screen()
    }
}
