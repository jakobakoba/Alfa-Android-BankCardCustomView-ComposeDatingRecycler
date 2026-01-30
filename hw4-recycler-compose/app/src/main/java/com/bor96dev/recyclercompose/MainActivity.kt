package com.bor96dev.recyclercompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bor96dev.recyclercompose.ui.theme.RecyclerComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecyclerComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val users = rememberSaveable {
        mutableStateListOf(
            User("Анна", 28, "Люблю путешествия и фотографию", R.drawable.girl1),
            User("Максим", 32, "Занимаюсь спортом и программированием", R.drawable.guy1),
            User("София", 25, "Ищу серьезные отношения", R.drawable.girl2),
            User("Артем", 30, "Люблю активный отдых и кино", R.drawable.guy2),
            User("Виктория", 27, "Обожаю животных и кулинарию", R.drawable.girl3),
            User("Дмитрий", 35, "Предприниматель, ищу спутницу жизни", R.drawable.guy3),
            User("Екатерина", 29, "Фотограф, мечтаю о семье", R.drawable.girl4),
            User("Иван", 31, "Работаю в IT, увлекаюсь музыкой", R.drawable.guy4)
        )
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        users.forEach { user ->
            SwipeCard(onSwipeTop = {
                if (users.isNotEmpty()) {
                    users.removeAt(users.size - 1)
                }
            }) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(450.dp)
                        .padding(16.dp)
                        .clip(RoundedCornerShape(16.dp))
                ) {
                    Image(
                        painter = painterResource(id = user.image),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(24.dp)
                    ) {
                        Text(
                            text = user.name,
                            color = Color.White,
                            fontSize = 27.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = user.age.toString(), color = Color.White, fontSize = 24.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = user.description, color = Color.White, fontSize = 18.sp)
                    }
                }
            }
        }
    }
}