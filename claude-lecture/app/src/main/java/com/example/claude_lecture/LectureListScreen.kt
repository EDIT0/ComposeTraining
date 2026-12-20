package com.example.claude_lecture

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.claude_lecture.ui.theme.AppTheme
import com.example.claude_lecture.ui.theme.ClaudelectureTheme

@Composable
fun LectureListScreen(
    lectures: List<Lecture>,
    onLectureClick: (Lecture) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Text(
            text = "Compose 강의 목록",
            style = AppTheme.typography.headline,
            modifier = Modifier.padding(16.dp),
        )
        LazyColumn {
            items(lectures) { lecture ->
                Text(
                    text = "%02d강. %s".format(lecture.number, lecture.title),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onLectureClick(lecture) }
                        .padding(16.dp),
                )
                HorizontalDivider()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LectureListPreview() {
    ClaudelectureTheme {
        LectureListScreen(lectures = lectures, onLectureClick = {})
    }
}
