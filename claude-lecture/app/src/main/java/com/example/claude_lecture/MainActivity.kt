package com.example.claude_lecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.claude_lecture.ui.theme.ClaudelectureTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClaudelectureTheme {
                var selectedNumber by rememberSaveable { mutableStateOf<Int?>(null) }
                val selectedLecture = lectures.find { it.number == selectedNumber }
                // 과제 화면을 보고 있는지 여부
                var showAssignment by rememberSaveable { mutableStateOf(false) }

                // 뒤로가기: 과제 → 강의 → 목록 순서로 돌아감
                BackHandler(
                    enabled = selectedLecture != null,
                    onBack = {
                        if (showAssignment) {
                            showAssignment = false
                        } else {
                            selectedNumber = null
                        }
                    }
                )

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val assignment = selectedLecture?.assignment
                    when {
                        selectedLecture == null -> LectureListScreen(
                            lectures = lectures,
                            onLectureClick = { selectedNumber = it.number },
                            modifier = Modifier.padding(innerPadding),
                        )

                        showAssignment && assignment != null -> {
                            assignment.invoke(Modifier.padding(innerPadding))
                        }


                        else -> LectureDetailScreen(
                            lecture = selectedLecture,
                            onAssignmentClick = { showAssignment = true },
                            modifier = Modifier.padding(innerPadding),
                        )
                    }
                }
            }
        }
    }
}
