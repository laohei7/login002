package com.example.login002

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.util.fastForEach
import com.example.login002.ui.theme.Login002Theme
import com.example.login002.util.px
import com.example.login002.util.textPx

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Login002Theme {

            }
        }
    }
}


@Preview(
    showBackground = false
)
@Composable
fun LoginScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .paint(
                painter = painterResource(R.mipmap.bg_login), // figma 导出的素材有阴影，导致图片没占满组件尺寸
                contentScale = ContentScale.Crop
            )
    ) {
        Image(
            painter = painterResource(R.mipmap.banner),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(horizontal = 15.px())
                .fillMaxWidth()
                .height(163.px())
        )

        LoginHeader(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 157.px())
        )

        LoginFields(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 270.px())
                .padding(horizontal = 49.px())
        )

        LoginButtons(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 477.px())
                .padding(horizontal = 49.px())
        )

        Text(
            text = "Login wit touch ID",
            fontSize = 14.textPx(),
            color = Color(0xFF6B5E5E),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 543.px())
        )

        Image(
            painter = painterResource(R.mipmap.img_frame),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 577.px())
                .width(69.px())
                .height(72.px())
        )

        Text(
            text = "or connect with",
            fontSize = 14.textPx(),
            color = Color(0xFF747070),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 670.px())
        )

        LoginMethods(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 701.px())
                .padding(horizontal = 67.px())
        )
    }
}

@Composable
fun LoginHeader(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.widthIn(max = 203.px())
        ) {
            Text(
                text = "Login",
                color = Color(0xFFFF591D),
                fontSize = 21.textPx()
            )
            Text(
                text = buildAnnotatedString {
                    append("By signing in you are agreeing our ")
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFF0386D0)
                        )
                    ) {
                        append("Term and privacy policy")
                    }
                },
                color = Color(0xFF6B5E5E),
                fontSize = 14.textPx(),
                lineHeight = 29.textPx()
            )
        }

        Image(
            painter = painterResource(R.mipmap.login_logo),
            contentDescription = null,
            modifier = Modifier.size(108.px())
        )
    }
}


@Composable
fun LoginFields(
    modifier: Modifier = Modifier
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(true) }
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(22.px())
    ) {
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            shape = CircleShape,
            trailingIcon = {
                Image(
                    painter = painterResource(R.mipmap.icon_mail),
                    contentDescription = null,
                    modifier = Modifier.size(24.px())
                )
            },
            placeholder = {
                Text(
                    text = "Email Address",
                    color = Color(0xFFC4C4C4),
                    fontSize = 15.textPx()
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .dropShadow(
                    shape = CircleShape,
                    shadow = Shadow(
                        radius = 21.px(),
                        color = Color.Black.copy(alpha = 0.21f),
                        offset = DpOffset(x = 0.px(), y = 4.px())
                    )
                )
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            shape = CircleShape,
            trailingIcon = {
                Image(
                    painter = painterResource(R.mipmap.icon_lock),
                    contentDescription = null,
                    modifier = Modifier.size(24.px())
                )
            },
            placeholder = {
                Text(
                    text = "Password",
                    color = Color(0xFFC4C4C4),
                    fontSize = 15.textPx()
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .dropShadow(
                    shape = CircleShape,
                    shadow = Shadow(
                        radius = 21.px(),
                        color = Color.Black.copy(alpha = 0.21f),
                        offset = DpOffset(x = 0.px(), y = 4.px())
                    )
                )
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.px())
            ) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = { checked = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color.White,
                        uncheckedColor = Color.White,
                        checkmarkColor = Color(0xFFB4A8A8)
                    ),
                    modifier = Modifier
                        .size(24.px())
                )
                Text(
                    text = "Remember password",
                    color = Color(0xFF6B5E5E),
                    fontSize = 14.textPx()
                )
            }
            Text(
                text = "Forget password",
                color = Color(0xFF4D7EF9),
                fontSize = 14.textPx()
            )
        }
    }
}

@Composable
fun LoginButtons(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(9.px())
    ) {
        Box(
            modifier = Modifier
                .height(45.px())
                .weight(1f)
                .dropShadow(
                    shape = CircleShape,
                    shadow = Shadow(
                        radius = 18.px(),
                        color = Color(0xFF6E4B0A).copy(0.11f),
                        offset = DpOffset((-9).px(), 9.px())
                    )
                )
                .dropShadow(
                    shape = CircleShape,
                    shadow = Shadow(
                        radius = 18.px(),
                        color = Color(0xFF6E4B0A).copy(0.02f),
                        offset = DpOffset(9.px(), (-9).px())
                    )
                )
                .clip(CircleShape)
                .background(
                    brush = Brush.linearGradient(
                        0f to Color(0xFFE89F16),
                        1f to Color(0xFFFFAF18),
                    )
                )
                .innerShadow(
                    shape = CircleShape,
                    shadow = Shadow(
                        radius = 2.px(),
                        offset = DpOffset(1.px(), 1.px()),
                        color = Color(0xFFFFFF24).copy(0.3f)
                    )
                )
                .innerShadow(
                    shape = CircleShape,
                    shadow = Shadow(
                        radius = 2.px(),
                        offset = DpOffset((-1).px(), (-1).px()),
                        color = Color(0xFF6E4B0A).copy(0.5f)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Login",
                color = Color.White,
                fontSize = 14.textPx()
            )
        }

        Box(
            modifier = Modifier
                .height(45.px())
                .weight(1f)
                .dropShadow(
                    shape = CircleShape,
                    shadow = Shadow(
                        radius = 4.px(),
                        color = Color.Black.copy(0.25f)
                    )
                )
                .clip(CircleShape)
                .background(Color.White)
                .border(
                    width = 1.px(),
                    color = Color(0xFFFF8551),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Register",
                color = Color(0xFFFF5E1D),
                fontSize = 14.textPx()
            )
        }
    }
}

@Composable
fun LoginMethods(
    modifier: Modifier = Modifier
) {
    val methods = remember {
        listOf(
            "Login with facebook" to R.mipmap.icon_facebook,
            "Login with Instagram" to R.mipmap.icon_instagram,
            "Login with Linkedin" to R.mipmap.icon_linkedin,
        )
    }
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(22.px())
    ) {
        methods.fastForEach { item ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(36.px())
                    .dropShadow(
                        shape = CircleShape,
                        shadow = Shadow(
                            radius = 12.px(),
                            color = Color.Black.copy(0.08f),
                            offset = DpOffset(0.px(), 4.px())
                        )
                    )
                    .clip(CircleShape)
                    .background(
                        color = Color.White
                    )
                    .padding(horizontal = 5.px())
                    .padding(vertical = 4.px()),
                contentAlignment = Alignment.CenterStart
            ) {
                Image(
                    painter = painterResource(item.second),
                    contentDescription = null,
                    modifier = Modifier.size(29.px())
                )
                Text(
                    text = item.first,
                    color = Color(0xFF747070),
                    fontSize = 14.textPx(),
                    modifier = Modifier.fillMaxWidth(1f),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}