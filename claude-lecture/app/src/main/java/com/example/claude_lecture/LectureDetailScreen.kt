package com.example.claude_lecture

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// 강의 화면 + (과제가 있으면) 아래쪽에 "과제 하기" 버튼
@Composable
fun LectureDetailScreen(
    lecture: Lecture,
    onAssignmentClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        lecture.content(Modifier.weight(1f))
        if (lecture.assignment != null) {
            Button(
                onClick = onAssignmentClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            ) {
                Text(text = "과제 하기")
            }
        }
    }
}
