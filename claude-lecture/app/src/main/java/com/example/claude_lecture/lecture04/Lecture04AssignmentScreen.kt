package com.example.claude_lecture.lecture04

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.claude_lecture.R
import com.example.claude_lecture.lecture02.ProfileCard
import com.example.claude_lecture.ui.theme.AppTheme
import com.example.claude_lecture.ui.theme.ClaudelectureTheme

// 4강 과제
/*
과제 3은 3강 로그인 화면을 다시 쓰는 것이니, 3강 리뷰(LoginScreen 이름, ProfileCardWithCard 수정)를 먼저 반영할 것

[ ] 과제 1: BrokenCounter를 그대로 쳐서 숫자가 안 오르는 것을 확인하고,
           ① mutableStateOf만 추가 ② remember까지 추가, 두 단계에서 각각 어떻게 동작하는지 주석으로 적기
           -> mutableStateOf만: 빨간 줄은 린트 경고라 실행은 됨. 하지만 다시 그릴 때마다 새로 만들어져서 계속 0
           -> remember로 감싸면 숫자 증가
[ ] 과제 2: 카운터를 만들고 +1, -1, 초기화 버튼 달기. 0 미만으로는 내려가지 않게 하고,
           에뮬레이터를 회전했을 때 remember와 rememberSaveable의 차이를 확인하기
           -> -> 회전하면 remember는 초기화되고, rememberSaveable은 숫자가 유지됨
[ ] 과제 3: 로그인 화면을 상태 끌어올리기로 나누기.
           LoginContent(email, password, onEmailChange, onPasswordChange, onLoginClick)는 상태 없이 만들고,
           상태는 LoginScreen이 rememberSaveable로 갖기
[ ] 과제 4: 이메일에 @가 있고 비밀번호가 8자 이상일 때만 로그인 버튼이 눌리게(enabled) 하고,
           누르면 버튼 아래에 "환영합니다, 이메일 님" 문구 띄우기
[ ] 과제 5(도전): LoginContent의 Preview를 ① 빈 화면 ② 입력이 끝난 화면, 두 개 만들기.
           상태를 끌어올렸기 때문에 가능한 일

스스로 점검하기
- 리컴포지션이란 무엇이고, 언제 일어나나요?
-> mutableStateOf 변수 값을 변경할 때, 그 값을 읽고 있는 Composable만 다시 실행된다
- mutableStateOf만 있고 remember가 없으면 어떻게 되나요? 반대로 remember만 있고 mutableStateOf가 없으면요?
-> mutableStateOf만: 실행은 되지만 리컴포지션마다 새 상태가 만들어져서 값이 0으로 돌아감
   remember만: 값은 기억하지만 Compose가 바뀐 걸 몰라서 화면이 안 바뀜. 결론은 둘 다 필요.
- 상태를 끌어올리면 어떤 점이 좋아지나요? 과제 5를 예로 들어 설명해 보세요.
-> 하위뷰를 공통 컴포넌트로 사용할 수 있고, 상태를 위에서 관리하므로써 데이터 관리도 유용
 */

@Composable
fun Lecture04AssignmentScreen(
    modifier: Modifier = Modifier,
) {
    var number by rememberSaveable() {
        mutableStateOf(0)
    }

    Column(modifier = modifier) {
        Text(text = "4강 과제 화면")
        Counter(
            number = number,
            add = {
                number += 1
            },
            minus = {
                if(number > 0) {
                    number -= 1
                }
            },
            init = {
                number = 0
            },
        )
        LoginScreen()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen() {
    val email = rememberSaveable { mutableStateOf("") }
    val password = rememberSaveable { mutableStateOf("") }
    val isLoggedIn = rememberSaveable { mutableStateOf(false) }

    val btnEnable = email.value.contains("@") && password.value.length >= 8   // 수정: 상태 대신 계산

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
            LoginContent(
                modifier = Modifier.padding(innerPadding),
                email = email.value,
                password = password.value,
                onEmailChange = {
                    email.value = it
                    isLoggedIn.value = false   // 수정: 본문 if 문에서 이리로
                },
                onPasswordChange = {
                    password.value = it
                    isLoggedIn.value = false   // 수정: 본문 if 문에서 이리로
                },
                onLoginClick = {
                    isLoggedIn.value = true
                },
                btnEnable = btnEnable,
                isLoggedIn = isLoggedIn.value
            )
        }
    }
}

/*
[ ] 과제 3: 로그인 화면을 상태 끌어올리기로 나누기.
           LoginContent(email, password, onEmailChange, onPasswordChange, onLoginClick)는 상태 없이 만들고,
           상태는 LoginScreen이 rememberSaveable로 갖기

[ ] 과제 4: 이메일에 @가 있고 비밀번호가 8자 이상일 때만 로그인 버튼이 눌리게(enabled) 하고,
           누르면 버튼 아래에 "환영합니다, 이메일 님" 문구 띄우기
 */
@Composable
fun LoginContent(
    modifier: Modifier = Modifier,
    email: String,
    password: String,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    btnEnable: Boolean,
    isLoggedIn: Boolean
) {
    Column(
        modifier = modifier
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 본문에 위에서부터 앱 로고(Image 또는 Icon),
        Image(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = null,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        // 이메일 OutlinedTextField,
        OutlinedTextField(
            value = email,
            onValueChange = { onEmailChange.invoke(it) },
            label = { Text("이메일") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        // 비밀번호 OutlinedTextField(점으로 가리기),
        OutlinedTextField(
            value = password,
            onValueChange = { onPasswordChange.invoke(it) },
            label = { Text("비밀번호") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
        )
        // 가로 전체 Button("로그인"),
        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = btnEnable,
            onClick = {
                onLoginClick.invoke()
            }
        ) {
            Text(text = "로그인")
        }
        if(isLoggedIn) {
            Text(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                text = "환영합니다, ${email} 님"
            )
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

@Composable
fun ProfileCardWithCard(
    name: String,
    intro: String,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier                       // 수정: 받은 modifier 는 가장 바깥(Card)에
            .fillMaxWidth(),
        shape = AppTheme.shapes.card,             // 수정: .background(..., RoundedCornerShape(12.dp)) 대신
        colors = CardDefaults.cardColors(containerColor = AppTheme.colors.surface),
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp),                  // 수정: Card 에 있던 padding 을 안쪽 Row 로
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

/*
[ ] 과제 2: 카운터를 만들고 +1, -1, 초기화 버튼 달기. 0 미만으로는 내려가지 않게 하고,
           에뮬레이터를 회전했을 때 remember와 rememberSaveable의 차이를 확인하기
 */
@Composable
fun Counter(
    number: Int,
    add: () -> Unit,
    minus: () -> Unit,
    init: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("현재 카운트: ${number}")
        Button(
            onClick = {
                add.invoke()
            }
        ) {
            Text("+")
        }
        Button(
            onClick = {
                minus.invoke()
            }
        ) {
            Text("-")
        }
        Button(
            onClick = {
                init.invoke()
            }
        ) {
            Text("init")
        }
    }
}

@Preview(showBackground = true, name = "4강 과제 전체")
@Composable
fun Lecture04AssignmentPreview() {
    ClaudelectureTheme {
        Lecture04AssignmentScreen()
    }
}

/*
[ ] 과제 5(도전): LoginContent의 Preview를 ① 빈 화면 ② 입력이 끝난 화면, 두 개 만들기.
           상태를 끌어올렸기 때문에 가능한 일
 */
@Preview(showBackground = true)
@Composable
fun LoginContentEmptyPreview() {
    ClaudelectureTheme {
        LoginContent(
            email = "",
            password = "",
            onEmailChange = {},
            onPasswordChange = {},
            onLoginClick = {},
            btnEnable = false,
            isLoggedIn = false
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoginContentFullPreview() {
    ClaudelectureTheme {
        LoginContent(
            email = "email@gmail.com",
            password = "12345678",
            onEmailChange = {},
            onPasswordChange = {},
            onLoginClick = {},
            btnEnable = true,
            isLoggedIn = true
        )
    }
}

// 3강 과제 4: 2강 ProfileCard(background + RoundedCornerShape) vs Card 버전 비교
@Preview(showBackground = true, name = "ProfileCard 비교")
@Composable
fun ProfileCardComparePreview() {
    ClaudelectureTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text("2강: background + RoundedCornerShape")
            ProfileCard(name = "김민지", intro = "Compose를 배우는 중입니다.")

            Text("3강: Card")
            ProfileCardWithCard(name = "김민지", intro = "Compose를 배우는 중입니다.")
        }
    }
}
