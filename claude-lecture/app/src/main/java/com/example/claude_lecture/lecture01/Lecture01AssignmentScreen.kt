package com.example.claude_lecture.lecture01

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.claude_lecture.ui.theme.ClaudelectureTheme

// 1강 과제
// - 이름을 받아 인사하는 Greeting 만들기
// - 자기소개(SelfIntroduction) 만들기
// 리뷰 반영
// [x] 각 Composable 안에 Column 넣기
// [x] 친구용 Preview 따로 만들기

@Composable
fun Lecture01AssignmentScreen(
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Greeting(name = "Android")
        Greeting(name = "친구")
        SelfIntroduction()
    }
}

@Composable
fun Greeting(name: String) {
    Column {
        Text(text = "안녕하세요, $name 님!")
        Text(text = "오늘부터 Compose를 배웁니다.")
    }
}

// 2강 과제 1: modifier 파라미터를 받고, 안쪽 여백 16.dp
@Composable
fun SelfIntroduction(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "공부")
        Text(text = "취업")
        Text(text = "성장")
    }
}

@Preview(showBackground = true, name = "1강 과제 전체")
@Composable
fun Lecture01AssignmentPreview() {
    ClaudelectureTheme {
        Lecture01AssignmentScreen()
    }
}

@Preview(showBackground = true, name = "Android 인사")
@Composable
fun GreetingAndroidPreview() {
    ClaudelectureTheme {
        Greeting(name = "Android")
    }
}

@Preview(showBackground = true, name = "친구 인사")
@Composable
fun GreetingFriendPreview() {
    ClaudelectureTheme {
        Greeting(name = "친구")
    }
}

@Preview(showBackground = true, name = "자기소개")
@Composable
fun SelfIntroductionPreview() {
    ClaudelectureTheme {
        SelfIntroduction()
    }
}
