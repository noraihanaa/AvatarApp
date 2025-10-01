package com.example.myavatar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myavatar.ui.theme.MyAvatarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAvatarTheme {
                Box(modifier = Modifier.fillMaxSize().background(Color.White), contentAlignment = Alignment.Center)
                {
                    AvatarCustomizer()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAvatarCustomizer() {
    AvatarCustomizer()
}

@Composable
fun AvatarCustomizer() {
    var showEyes by remember { mutableStateOf(true) }
    var showEyebrows by remember { mutableStateOf(true) }
    var showLips by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showHair by remember { mutableStateOf(true) }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(modifier = Modifier.size(200.dp)) {
            if (showHair) Image(painterResource(R.drawable.face_0004), contentDescription = null, modifier = Modifier.offset(x = 30.dp, y = 0.dp))
            if (showEyebrows) Image(painterResource(R.drawable.face_0001), contentDescription = null, modifier = Modifier.offset(x = 51.dp, y = 38.dp).size(100.dp))
            if (showEyes) Image(painterResource(R.drawable.face_0003), contentDescription = null, modifier = Modifier.offset(x = 59.dp, y = 60.dp).size(85.dp))
            if (showLips) Image(painterResource(R.drawable.face_0000), contentDescription = null, modifier = Modifier.offset(x = 81.dp, y = 120.dp).size(40.dp))
            if (showNose) Image(painterResource(R.drawable.face_0002), contentDescription = null, modifier = Modifier.offset(x = 88.dp, y = 105.dp).size(25.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column {
            CheckboxRow("Rambut", showHair) { showHair = it }
            CheckboxRow("Alis", showEyebrows) { showEyebrows = it }
            CheckboxRow("Mata", showEyes) { showEyes = it }
            CheckboxRow("Bibir", showLips) { showLips = it }
            CheckboxRow("Hidung", showNose) { showNose = it }
        }
    }
}

@Composable
fun CheckboxRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
        Text(label)
    }
}