package com.example.claude_lecture.lecture03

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.claude_lecture.R
import com.example.claude_lecture.ui.theme.AppTheme
import com.example.claude_lecture.ui.theme.ClaudelectureTheme

// 3강: 기본 컴포넌트와 Material 3
// 버튼, 이미지, 아이콘, 입력창, 카드를 쓰고,
// Scaffold로 상단 바가 있는 화면 뼈대를 만들고,
// 테마의 색과 글꼴을 가져다 쓴다.

@Composable
fun Lecture03Screen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp),
    ) {
        ThemeSection()
        ButtonSection()
        ImageIconSection()
        TextFieldSection()
        CardSection()
        ScaffoldSection()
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

// ※ 3강 과제 3: 이 섹션은 "MaterialTheme 사용법" 자체를 보여주는 강의 내용이라
//   일부러 MaterialTheme 을 그대로 둠. 나머지 화면 코드는 AppTheme 사용
// ─────────────────────────────────────────────
// 1. Material 3와 테마
//    ui/theme/Theme.kt 가 정한 값을 MaterialTheme 으로 꺼내 쓴다
//    - MaterialTheme.colorScheme : 색 (primary, onPrimary, surfaceVariant ...)
//    - MaterialTheme.typography  : 글자 (headlineSmall, titleMedium, bodyMedium ...)
//    - MaterialTheme.shapes      : 모서리 (small, medium, large)
//    on○○ = "○○ 배경 위에 올리는 글자색"  (primary 배경 → onPrimary 글자)
// ─────────────────────────────────────────────
@Composable
private fun ThemeSection() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionTitle("1. Material 3와 테마")

        Text("colorScheme: 배경색 + 그 위의 on 글자색", style = MaterialTheme.typography.titleSmall)
        ColorSwatch("primary / onPrimary", MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.onPrimary)
        ColorSwatch("secondaryContainer / onSecondaryContainer", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer)
        ColorSwatch("surfaceVariant / onSurfaceVariant", MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant)

        Text("typography: 글자 크기와 굵기", style = MaterialTheme.typography.titleSmall)
        Text("headlineSmall", style = MaterialTheme.typography.headlineSmall)
        Text("titleMedium", style = MaterialTheme.typography.titleMedium)
        Text("bodyMedium", style = MaterialTheme.typography.bodyMedium)

        Text("shapes: 둥근 모서리", style = MaterialTheme.typography.titleSmall)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ShapeBox("small", MaterialTheme.shapes.small)
            ShapeBox("medium", MaterialTheme.shapes.medium)
            ShapeBox("large", MaterialTheme.shapes.large)
        }
    }
}

@Composable
private fun ColorSwatch(label: String, background: Color, content: Color) {
    Text(
        text = label,
        color = content,
        modifier = Modifier
            .fillMaxWidth()
            .background(background, MaterialTheme.shapes.small)
            .padding(12.dp),
    )
}

@Composable
private fun ShapeBox(label: String, shape: androidx.compose.ui.graphics.Shape) {
    Box(
        modifier = Modifier
            .size(72.dp)
            .background(MaterialTheme.colorScheme.tertiaryContainer, shape),
        contentAlignment = Alignment.Center,
    ) {
        Text(label, color = MaterialTheme.colorScheme.onTertiaryContainer)
    }
}

// ─────────────────────────────────────────────
// 2. 버튼
//    onClick(눌렀을 때 할 일) + content(버튼 안에 그릴 것)
//    중요도에 따라 고른다
//    Button > FilledTonalButton > OutlinedButton > TextButton,  IconButton(아이콘만)
// ─────────────────────────────────────────────
@Composable
private fun ButtonSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionTitle("2. 버튼")

        Button(onClick = { }) { Text("Button · 저장, 로그인") }
        FilledTonalButton(onClick = { }) { Text("FilledTonalButton · 보조 동작") }
        OutlinedButton(onClick = { }) { Text("OutlinedButton · 취소") }
        TextButton(onClick = { }) { Text("TextButton · 비밀번호 찾기") }
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { }) {
                Icon(Icons.Default.Menu, contentDescription = "메뉴")
            }
            Text("IconButton · 상단 바의 메뉴, 뒤로 가기")
        }

        Text("자주 쓰는 조합: 취소 + 저장", style = AppTheme.typography.subtitle)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { /* 취소 */ }) { Text("취소") }
            Button(onClick = { /* 저장 */ }) { Text("저장") }
        }
    }
}

// ─────────────────────────────────────────────
// 3. 이미지와 아이콘
//    Image : res/drawable 의 그림을 painterResource(R.drawable.이름) 으로 불러옴
//            contentDescription = 화면 읽기 기능이 읽어주는 설명 (장식용이면 null)
//            ContentScale.Crop = 정해진 크기에 맞게 잘라 채움 → clip(CircleShape)와 함께 원형 프로필
//    Icon  : Icons.Default.○○ 로 Material 아이콘을 그림
//
//    ※ 여기서는 프로젝트에 기본으로 있는 ic_launcher_foreground 를 사진 대신 씀.
//      내 사진을 쓰려면 res/drawable 에 profile.png 를 넣고 R.drawable.profile 로 바꾸면 됨
// ─────────────────────────────────────────────
@Composable
private fun ImageIconSection() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionTitle("3. 이미지와 아이콘")

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // 원형 프로필 사진
            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = "프로필 사진",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(AppTheme.colors.primaryContainer),
            )
            Text("Image + ContentScale.Crop + clip(CircleShape)")
        }

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Icon(Icons.Default.Favorite, contentDescription = "좋아요", tint = AppTheme.colors.error, modifier = Modifier.size(10.dp)) // 3강 과제 3: Color.Red → AppTheme.colors.error
            Icon(Icons.Default.Star, contentDescription = "즐겨찾기", tint = AppTheme.colors.primary)
            Icon(Icons.Default.Settings, contentDescription = "설정", modifier = Modifier.size(32.dp))
        }
        Text("Icon: tint로 색, size로 크기를 바꿀 수 있음", style = AppTheme.typography.bodySmall)
    }
}

// ─────────────────────────────────────────────
// 4. 입력창 맛보기
//    value(지금 입력된 글자) + onValueChange(글자가 바뀌면 할 일)
//    입력창은 스스로 글자를 기억하지 않음 → 상태 변수에 담아 다시 넘겨줘야 함 (자세한 건 4강)
//    비밀번호: visualTransformation = PasswordVisualTransformation()
// ─────────────────────────────────────────────
@Composable
private fun TextFieldSection() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionTitle("4. 입력창")

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("이메일") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("비밀번호") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
        )
        Text(
            text = "입력한 이메일: $email",
            style = AppTheme.typography.bodySmall,
        )
    }
}

// ─────────────────────────────────────────────
// 5-1. Card
//    배경 + 둥근 모서리 + 그림자가 들어간 상자
//    2강에서 background(..., RoundedCornerShape) 로 만든 카드를 한 줄로 대신함
// ─────────────────────────────────────────────
@Composable
private fun CardSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionTitle("5-1. Card")

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("카드 제목", style = AppTheme.typography.title)
                Text("Card만 쓰면 배경, 모서리, 그림자가 기본으로 들어갑니다.", style = AppTheme.typography.bodySmall)
            }
        }
    }
}

// ─────────────────────────────────────────────
// 5-2. Scaffold
//    화면의 뼈대. topBar / bottomBar / floatingActionButton 자리를 정해두고,
//    본문에는 그 자리를 피하라는 innerPadding 을 넘겨줌 → 본문에 꼭 적용!
//    TopAppBar 는 실험 API라 @OptIn(ExperimentalMaterial3Api::class) 필요
// ─────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Todo") },
                // ※ 강의 예제에는 없는 줄: 이 데모는 앱 화면 "안에" 작은 화면으로 넣었기 때문에
                //   상단 상태바 높이만큼 여백이 또 생기지 않도록 0으로 둠.
                //   HomeScreen 을 앱 전체 화면으로 쓸 때는 이 줄을 빼면 됨
                windowInsets = WindowInsets(0),
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { }) {
                Icon(Icons.Default.Add, contentDescription = "추가")
            }
        },
        contentWindowInsets = WindowInsets(0), // 위와 같은 이유
    ) { innerPadding ->
        Card(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Text("첫 번째 할 일", modifier = Modifier.padding(16.dp))
        }
    }
}

@Composable
private fun ScaffoldSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionTitle("5-2. Scaffold")
        Text("아래 테두리 안이 HomeScreen() 하나의 화면입니다.", style = AppTheme.typography.bodySmall)

        // Scaffold 는 높이가 정해져야 그려지므로 고정 높이 상자 안에 넣음
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
                .border(1.dp, AppTheme.colors.outline, AppTheme.shapes.medium)
                .clip(AppTheme.shapes.medium),
        ) {
            HomeScreen()
        }
    }
}

@Preview(showBackground = true, name = "3강 강의", heightDp = 2000)
@Composable
fun Lecture03Preview() {
    ClaudelectureTheme {
        Lecture03Screen()
    }
}

@Preview(showBackground = true, name = "HomeScreen (Scaffold)", heightDp = 400)
@Composable
fun HomeScreenPreview() {
    ClaudelectureTheme {
        HomeScreen()
    }
}
