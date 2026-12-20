package com.example.claude_lecture.lecture03

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.claude_lecture.R
import com.example.claude_lecture.ui.theme.AppTheme
import com.example.claude_lecture.ui.theme.ClaudelectureTheme

// 3강 과제
/*
[ ] 과제 0(2강 리뷰 반영): 각 강의/과제 화면 함수가 modifier: Modifier = Modifier를 받게 바꾸고, MainActivity의 감싸는 Box를 없애기
[ ] 과제 1: LoginScreen을 Scaffold + TopAppBar("로그인")으로 만들고, 본문에 innerPadding 적용하기
[ ] 과제 2: 본문에 위에서부터 앱 로고(Image 또는 Icon), 이메일 OutlinedTextField, 비밀번호 OutlinedTextField(점으로 가리기), 가로 전체 Button("로그인"), TextButton("비밀번호를 잊으셨나요?") 배치하기
[ ] 과제 3: 직접 적은 Color(0xFF...)와 글자 크기를 모두 MaterialTheme.colorScheme, MaterialTheme.typography로 바꾸기
[ ] 과제 4(도전): 2강 ProfileCard를 Card로 다시 만들고, 2강 버전과 Preview로 비교하기
 */

@Composable
fun Lecture03AssignmentScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        LoginScreen()
        ProfileCardWithCard(
            name = "김민지",
            intro = "Compose를 배우는 중입니다."
        )
    }
}

// ─────────────────────────────────────────────
// 과제 1: LoginScreen을 Scaffold + TopAppBar("로그인")으로, 본문에 innerPadding 적용
// 과제 3: 색·글자·모양은 AppTheme 사용
// ─────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(500.dp)
            .border(1.dp, AppTheme.colors.outline, AppTheme.shapes.medium)
            .clip(AppTheme.shapes.medium),
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = "로그인"
                        )
                    },
                    windowInsets = WindowInsets(0)
                )
            },
            contentWindowInsets = WindowInsets(0)
        ) { innerPadding ->
            LoginContent(Modifier.padding(innerPadding))
        }
    }
}

// 과제 2: 로고, 이메일, 비밀번호(점으로 가리기), 로그인 버튼, 비밀번호 찾기 버튼
@Composable
fun LoginContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        val email = remember { mutableStateOf("") }
        val password = remember { mutableStateOf("") }
    // 본문에 위에서부터 앱 로고(Image 또는 Icon),
        Image(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = null,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    // 이메일 OutlinedTextField,
        OutlinedTextField(
            value = email.value,
            onValueChange = { email.value = it },
            label = { Text("이메일") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
    // 비밀번호 OutlinedTextField(점으로 가리기),
        OutlinedTextField(
            value = password.value,
            onValueChange = { password.value = it },
            label = { Text("비밀번호") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
        )
    // 가로 전체 Button("로그인"),
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {

            }
        ) {
            Text(text = "로그인")
        }
    // TextButton("비밀번호를 잊으셨나요?") 배치하기
        TextButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = {

            }
        ) {
            Text(text = "비밀번호를 잊으셨나요?")
        }
    }
}

// ─────────────────────────────────────────────
// 과제 4(도전): 2강 ProfileCard를 Card로 다시 만들기
//   꾸미기(배경·모서리)는 Card, 배치(가로 나란히)는 안쪽 Row가 담당
// ─────────────────────────────────────────────
@Composable
fun ProfileCardWithCard(
    name: String,
    intro: String,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = AppTheme.colors.surface,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp)
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth(),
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
}

@Preview(showBackground = true, name = "3강 과제 전체")
@Composable
fun Lecture03AssignmentPreview() {
    ClaudelectureTheme {
        Lecture03AssignmentScreen()
    }
}
