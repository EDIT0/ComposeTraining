package com.example.claude_lecture

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.claude_lecture.lecture01.Lecture01AssignmentScreen
import com.example.claude_lecture.lecture01.Lecture01Screen
import com.example.claude_lecture.lecture02.Lecture02AssignmentScreen
import com.example.claude_lecture.lecture02.Lecture02Screen
import com.example.claude_lecture.lecture03.Lecture03AssignmentScreen
import com.example.claude_lecture.lecture03.Lecture03Screen
import com.example.claude_lecture.lecture04.Lecture04AssignmentScreen
import com.example.claude_lecture.lecture04.Lecture04Screen

data class Lecture(
    val number: Int,
    val title: String,
    val content: @Composable (modifier: Modifier) -> Unit,
    // 과제가 없는 강의는 null (과제 버튼이 표시되지 않음)
    val assignment: (@Composable (modifier: Modifier) -> Unit)? = null,
)

// 새 강의를 만들면 여기에 추가하면 목록에 나타납니다.
val lectures = listOf(
    Lecture(
        number = 1,
        title = "Composable과 Text 기초",
        content = { modifier -> Lecture01Screen(modifier = modifier) },
        assignment = { modifier -> Lecture01AssignmentScreen(modifier = modifier) },
    ),
    Lecture(
        number = 2,
        title = "Modifier와 레이아웃",
        content = { modifier -> Lecture02Screen(modifier = modifier) },
        assignment = { modifier -> Lecture02AssignmentScreen(modifier = modifier) },
    ),
    Lecture(
        number = 3,
        title = "기본 컴포넌트와 Material 3",
        content = { modifier -> Lecture03Screen(modifier = modifier) },
        assignment = { modifier -> Lecture03AssignmentScreen(modifier = modifier) },
    ),
    Lecture(
        number = 4,
        title = "상태(State) 기초",
        content = { modifier -> Lecture04Screen(modifier = modifier) },
        assignment = { modifier -> Lecture04AssignmentScreen(modifier = modifier) },
    ),
)
