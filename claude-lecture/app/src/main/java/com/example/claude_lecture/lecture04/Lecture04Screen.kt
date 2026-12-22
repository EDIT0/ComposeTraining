package com.example.claude_lecture.lecture04

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.claude_lecture.ui.theme.AppTheme
import com.example.claude_lecture.ui.theme.ClaudelectureTheme

// 4강: 상태(State) 기초
// 화면이 언제 다시 그려지는지 설명하고, remember와 rememberSaveable로 값을 기억하고,
// 상태를 부모로 끌어올려 재사용하기 쉬운 Composable을 만든다.
// Compose에서 가장 중요한 강의.
//
// ※ 과제 1에서 BrokenCounter 를 직접 쳐야 하므로, 강의 예제는 이름 끝에 Example 을 붙이고
//   private 으로 만들어 이 파일 안에서만 쓰이게 함 (같은 패키지에서 이름이 겹치지 않도록)

@Composable
fun Lecture04Screen(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp),
    ) {
        RecompositionSection()
        WhyNotPlainVariableSection()
        ByAndValueSection()
        RememberSaveableSection()
        StateHoistingSection()
        CommonMistakesSection()
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = AppTheme.typography.title,
        color = AppTheme.colors.primary,
    )
}

@Composable
private fun Caption(text: String) {
    Text(
        text = text,
        style = AppTheme.typography.bodySmall,
        color = AppTheme.colors.textSecondary,
    )
}

// ─────────────────────────────────────────────
// 1. 상태와 리컴포지션
//    상태 = 시간이 지나면서 바뀌는 값 (입력창 글자, 체크박스 선택 여부, 카운터 숫자 ...)
//    Compose 는 상태가 바뀌면 그 상태를 "읽는" Composable 함수를 다시 실행해서 화면을 새로 그림
//    → 이것이 리컴포지션(recomposition)
//    화면을 직접 고치는 코드는 없고, 상태만 바꾸면 화면이 따라옴
//
//    ① 사용자가 버튼을 누름
//    ② onClick 에서 상태 값을 바꿈
//    ③ Compose 가 그 상태를 읽는 함수를 다시 실행 (리컴포지션)
//    ④ 새 값으로 화면이 그려짐
// ─────────────────────────────────────────────
@Composable
private fun RecompositionSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionTitle("1. 상태와 리컴포지션")
        Caption("① 버튼을 누름 → ② onClick에서 상태를 바꿈 → ③ 그 상태를 읽는 함수가 다시 실행 → ④ 새 값으로 그려짐")
        CounterExample()
    }
}

// ─────────────────────────────────────────────
// 2. 그냥 변수로는 안 되는 이유
//    BrokenCounter 에는 두 가지가 빠져 있음
//    - Compose 는 일반 변수가 바뀐 것을 모름 → 다시 그리지 않음
//      → mutableStateOf 로 "지켜보는 값"을 만든다
//    - 다시 그려지더라도 함수가 처음부터 실행되면서 count = 0 으로 돌아감
//      → remember 로 리컴포지션 사이에 값을 기억한다
// ─────────────────────────────────────────────
@Composable
private fun BrokenCounterExample() {
    var count = 0                       // 일반 변수
    Button(onClick = { count++ }) {
        Text("눌린 횟수: $count")         // 항상 0
    }
}

@Composable
private fun CounterExample() {
    var count by remember { mutableStateOf(0) }
    Button(onClick = { count++ }) {
        Text("눌린 횟수: $count")
    }
}

@Composable
private fun WhyNotPlainVariableSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionTitle("2. 그냥 변수로는 안 되는 이유")

        Caption("일반 변수 (var count = 0): 눌러도 계속 0")
        BrokenCounterExample()

        Caption("remember { mutableStateOf(0) }: 누를 때마다 올라감")
        CounterExample()

        Caption("빠진 것 ① mutableStateOf: 값이 바뀐 걸 Compose에 알림\n빠진 것 ② remember: 다시 그려도 값을 기억")
    }
}

// ─────────────────────────────────────────────
// 3. by 와 .value
//    두 코드는 똑같이 동작함. by 는 .value 를 매번 쓰지 않게 해주는 Kotlin 문법(위임)
//
//    쓰는 법 | 선언                                         | 읽기         | 쓰기
//    .value  | val count = remember { mutableStateOf(0) }   | count.value  | count.value = 1
//    by      | var count by remember { mutableStateOf(0) }  | count        | count = 1
//
//    by 를 쓰면 빨간 줄이 뜰 수 있는데, Alt + Enter 로 getValue, setValue import 를 추가하면 됨
// ─────────────────────────────────────────────
@Composable
private fun ValueCounterExample() {
    val count = remember { mutableStateOf(0) }      // count 는 "상자"(MutableState<Int>)
    Button(onClick = { count.value++ }) {            // 쓰기: count.value = ...
        Text(".value: ${count.value}")               // 읽기: count.value
    }
}

@Composable
private fun ByCounterExample() {
    var count by remember { mutableStateOf(0) }     // by 가 .value 를 대신 붙여줌 → var 로 선언
    Button(onClick = { count++ }) {                  // 쓰기: count = ...
        Text("by: $count")                           // 읽기: count
    }
}

@Composable
private fun ByAndValueSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionTitle("3. by와 .value")
        Caption("둘 다 똑같이 동작합니다. by는 .value를 생략하게 해주는 문법입니다.")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ValueCounterExample()
            ByCounterExample()
        }
    }
}

// ─────────────────────────────────────────────
// 4. remember 와 rememberSaveable
//    remember: 리컴포지션 동안만 기억. 화면 회전·다크 모드 변경 시 액티비티가 다시 만들어지면서 사라짐
//    rememberSaveable: 회전·다크 모드 변경에도 값을 지켜줌
//
//                     | 리컴포지션 | 화면 회전, 다크 모드 변경 | 앱 완전 종료
//    remember         | 유지       | 사라짐                    | 사라짐
//    rememberSaveable | 유지       | 유지                      | 사라짐
//
//    사용자가 입력한 글자처럼 잃어버리면 곤란한 값 → rememberSaveable
//    앱을 꺼도 남아야 하는 값 → 8주차 저장소(Room, DataStore)
// ─────────────────────────────────────────────
@Composable
private fun RememberCounterExample() {
    var count by remember { mutableStateOf(0) }
    Button(onClick = { count++ }) {
        Text("remember: $count")
    }
}

@Composable
private fun RememberSaveableCounterExample() {
    var count by rememberSaveable { mutableStateOf(0) }
    Button(onClick = { count++ }) {
        Text("rememberSaveable: $count")
    }
}

@Composable
private fun RememberSaveableSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionTitle("4. remember와 rememberSaveable")
        Caption("두 버튼을 몇 번 누른 뒤 에뮬레이터를 회전하거나 다크 모드를 바꿔보세요.\nremember 쪽만 0으로 돌아갑니다.")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            RememberCounterExample()
            RememberSaveableCounterExample()
        }
    }
}

// ─────────────────────────────────────────────
// 5. 상태 끌어올리기 (State Hoisting)
//    상태를 Composable 안에 두면 혼자서는 편하지만, 바깥에서 값을 알거나 바꿀 수 없음
//    → 상태를 부모로 올리고, 자식은 "값"과 "바뀌면 알려줄 함수"만 받게 만든다
//
//    데이터는 위에서 아래로(값), 이벤트는 아래에서 위로(콜백) → 단방향 데이터 흐름
//    7주차 ViewModel 도 같은 원리.
//    TextField 가 value 와 onValueChange 를 따로 받는 것도 이 구조라서,
//    3강에서 상태 변수를 직접 만들어 넘겨야 했던 것
// ─────────────────────────────────────────────

// 상태 없는(stateless) Composable: 보여주기만 하고, 바뀌면 알려준다
@Composable
private fun EmailFieldExample(
    email: String,
    onEmailChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = email,
        onValueChange = onEmailChange,
        label = { Text("이메일") },
        modifier = modifier,
    )
}

// 상태를 가진(stateful) 부모
@Composable
private fun LoginFormExample() {
    var email by rememberSaveable { mutableStateOf("") }
    Column {
        EmailFieldExample(
            email = email,
            onEmailChange = { email = it },
            modifier = Modifier.fillMaxWidth(),
        )
        Text("입력 중: $email")      // 부모가 값을 알기 때문에 가능
    }
}

@Composable
private fun StateHoistingSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionTitle("5. 상태 끌어올리기 (State Hoisting)")
        Caption("LoginForm(부모)이 email 상태를 갖고, EmailField(자식)는 값과 콜백만 받습니다.")
        Caption("값: 부모 → 자식 (email)\n이벤트: 자식 → 부모 (onEmailChange)")
        LoginFormExample()
    }
}

// ─────────────────────────────────────────────
// 6. 자주 하는 실수
//    - remember 없이 mutableStateOf 만 쓰기
//      → 리컴포지션마다 새 상태가 만들어져 값이 초기화됨
//    - 리스트를 mutableListOf() 로 만들고 add() 하기
//      → Compose 가 변화를 모름. mutableStateListOf() 를 쓰거나,
//        새 리스트를 만들어 상태에 다시 넣음 (items = items + newItem). 5주차에서 자세히
//    - 자식 Composable 마다 같은 값을 각자 remember 하기
//      → 값이 둘로 갈라져 서로 안 맞게 됨. 공통 부모로 끌어올리기
// ─────────────────────────────────────────────
@Composable
private fun CommonMistakesSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionTitle("6. 자주 하는 실수")
        MistakeItem(
            title = "remember 없이 mutableStateOf만 쓰기",
            detail = "리컴포지션마다 새 상태가 만들어져 값이 초기화됩니다.",
        )
        MistakeItem(
            title = "mutableListOf()에 add()하기",
            detail = "Compose가 변화를 모릅니다. mutableStateListOf()를 쓰거나 items = items + newItem 처럼 새 리스트를 넣으세요. (5주차)",
        )
        MistakeItem(
            title = "자식마다 같은 값을 각자 remember하기",
            detail = "값이 둘로 갈라져 서로 안 맞게 됩니다. 공통 부모로 끌어올리세요.",
        )
    }
}

@Composable
private fun MistakeItem(title: String, detail: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppTheme.colors.surface, AppTheme.shapes.medium)
            .padding(12.dp),
        horizontalAlignment = Alignment.Start,
    ) {
        Text(text = title, style = AppTheme.typography.subtitle, color = AppTheme.colors.error)
        Text(text = detail, style = AppTheme.typography.bodySmall, color = AppTheme.colors.textSecondary)
    }
}

@Preview(showBackground = true, name = "4강 강의", heightDp = 1800)
@Composable
fun Lecture04Preview() {
    ClaudelectureTheme {
        Lecture04Screen()
    }
}
