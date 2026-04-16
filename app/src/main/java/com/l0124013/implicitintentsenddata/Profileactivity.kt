package com.l0124013.implicitintentsenddata

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.l0124013.implicitintentsenddata.ui.theme.ImplicitIntentSendDataTheme

class ProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ImplicitIntentSendDataTheme {
                ProfileScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen() {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Profil Saya",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        (context as? ProfileActivity)?.finish()
                    }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF82C8E5),
                    titleContentColor = Color.Black
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            Image(
                painter = painterResource(id = R.drawable.fadhil),
                contentDescription = "Foto Profil",
                modifier = Modifier
                    .size(130.dp)
                    .clip(CircleShape)
                    .border(3.dp, Color(0xFF82C8E5), CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(4.dp))

            // NIM
            Text(
                text = "L0124013",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFFFFFF)
            )

            // Nama Lengkap
            Text(
                text = "Fadhil Rusadi",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF82C8E5)
            )

            // Jurusan & Angkatan
            Text(
                text = "Informatics, 2024",
                fontSize = 15.sp,
                color = Color(0xFFFFFFFF),
                fontWeight = FontWeight.Medium
            )

            Divider(
                modifier = Modifier.padding(vertical = 4.dp),
                color = Color(0xFFE0E0E0)
            )

            // Deskripsi Diri
            Text(
                text = "About Me",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF82C8E5)
            )

            Text(
                text = "Building resilient software and secure architectures. " +
                        "I am an Informatics student at Universitas Sebelas Maret. " +
                        "with a deep passion for the intersection of software engineering and cybersecurity. ",
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                color = Color(0xFFFFFFFF),
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // IMPLICIT INTENT 2: Share Profil
            Button(
                onClick = {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, "Profil Fadhil Rusadi")
                        putExtra(
                            Intent.EXTRA_TEXT,
                            "Hello! Let me introduce myself!\n\n" +
                                    "Nama       : Fadhil Rusadi\n" +
                                    "NIM        : L0124013\n" +
                                    "Major      : Informatika 2024\n" +
                                    "GitHub     : https://github.com/fadhrusd7\n" +
                                    "Instagram  : https://www.instagram.com/fadhrusd\n" +
                                    "LinkedIn   : https://www.linkedin.com/in/fadhilrusadi/"
                        )
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "Bagikan Profil via..."))
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF82C8E5)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Share Profil", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }

            // IMPLICIT INTENT 3: Buka Instagram
            OutlinedButton(
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW).apply {
                        data = "https://www.instagram.com/fadhrusd".toUri()
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFE25858)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Instagram", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }

            // IMPLICIT INTENT 4: Buka LinkedIn
            OutlinedButton(
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW).apply {
                        data = "https://www.linkedin.com/in/fadhilrusadi/".toUri()
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF24B0D3)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("LinkedIn", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}