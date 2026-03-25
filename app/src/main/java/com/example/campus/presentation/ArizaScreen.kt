package com.example.campus.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus.Data.ArizaModel
import com.example.campus.Data.UserModel

@Preview(showBackground = true)
@Composable
fun pre(){
    ArizaScreen(User = UserModel(
        "",
        "",
        "",
        "",
        "",
        "",
        "",
        0
    ),
        onBack = {}
    )
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArizaScreen(
    onBack: () -> Unit,
    User: UserModel,
) {
    var Kun by rememberSaveable{mutableStateOf("")}
    var oy by rememberSaveable{mutableStateOf("")}
    var yil by rememberSaveable{mutableStateOf("")}
    var oygacha by rememberSaveable{mutableStateOf("")}
    var kungacha by rememberSaveable{mutableStateOf("")}

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ariza yuborish") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        },
        bottomBar = {
            Surface(
                tonalElevation = 8.dp,
                shadowElevation = 16.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .padding(16.dp)
                        .navigationBarsPadding()
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    OutlinedButton(
                        onClick = onBack,
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Bekor qilish")
                    }
                    Button(
                        {
                            if (
                                yil.toInt()>2025
                                && Kun.toInt()<=31
                                &&Kun.toInt()>0
                                && oy.toInt()<=12
                                && oy.toInt()>0
                                &&oygacha.toInt()-oy.toInt()>=0
                                ){
                                val Ariza = ArizaModel(
                                    User = User,
                                    Kun = Kun,
                                    oy = oy,
                                    yil = yil,
                                    oygacha = oygacha,
                                    kungacha = kungacha
                                )


                            }else{
                                onBack()

                            }
                        }, Modifier
                            .weight(1f)
                            .height(56.dp), shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Yuborish")
                    }
                }
            }
        }
    ) { padding ->
        var showcontent by rememberSaveable{mutableStateOf(true)}


        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(24.dp)
        ) {

            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.CenterEnd
                        ){
                            Text(
                                "\"CYBER UNIVERSITY\"" +
                                        "\ndavlat universiteti\nYoshlar bilan ishlash," +
                                        "\nma'naviyat va ma'rifat\nbo'limi boshlig'iga" +
                                        "\n ${User.Fakultet} fakulteti\n ${User.Guruh} guruhi talabasi" +
                                        "\n ${User.FullName} dan",
                                modifier = Modifier,
                                textAlign = TextAlign.Start,
                                style = MaterialTheme.typography.bodySmall,
                                lineHeight = 18.sp
                            )

                        }

                        Spacer(modifier = Modifier.height(32.dp))
                        
                        Text(
                            "Ariza",
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        Text(
                            "Men ${User.FullName} universitet talabalari turar joyi " +
                                    "${User.Qavat} qavat, ${User.Xona} xonada turaman.",
                            style = MaterialTheme.typography.bodyMedium,
                            lineHeight = 24.sp
                        )
                        Row(Modifier,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Menga ")
                            BasicTextField(
                                value = yil,
                                onValueChange = {
                                    yil = it
                                },
                                modifier = Modifier.width(50.dp),
                                singleLine = true,
                                decorationBox =@Composable{
                                    var showcontent by rememberSaveable{mutableStateOf(true)}
                                    Box(
                                        Modifier
                                            .height(30.dp)
                                            .clip(MaterialTheme.shapes.small)
                                            .background(MaterialTheme.colorScheme.surfaceVariant)
                                            .padding(2.dp),
                                        contentAlignment = Alignment.Center

                                    ){
                                        it()
                                    }
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                            )
                            Text("/")
                            BasicTextField(
                                value = oy,
                                onValueChange = {
                                    oy = it
                                },
                                modifier = Modifier.width(30.dp),
                                singleLine = true,
                                decorationBox =@Composable{
                                    Box(
                                        Modifier
                                            .height(30.dp)
                                            .clip(MaterialTheme.shapes.small)
                                            .background(MaterialTheme.colorScheme.surfaceVariant)
                                            .padding(2.dp),
                                        contentAlignment = Alignment.Center

                                    ){
                                        it()
                                    }
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                            )
                            Text("/")
                            BasicTextField(
                                value = Kun,
                                onValueChange = {
                                    Kun = it
                                },
                                modifier = Modifier.width(30.dp),
                                singleLine = true,
                                decorationBox =@Composable{
                                    Box(
                                        Modifier
                                            .height(30.dp)
                                            .clip(MaterialTheme.shapes.small)
                                            .background(MaterialTheme.colorScheme.surfaceVariant)
                                            .padding(2.dp),
                                        contentAlignment = Alignment.Center

                                    ){
                                        it()
                                    }
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                            )

                            Text(" dan ")
                            BasicTextField(
                                value = oygacha,
                                onValueChange = {
                                    oygacha = it
                                },
                                modifier = Modifier.width(30.dp),
                                singleLine = true,
                                decorationBox =@Composable{
                                    Box(
                                        Modifier
                                            .height(30.dp)
                                            .clip(MaterialTheme.shapes.small)
                                            .background(MaterialTheme.colorScheme.surfaceVariant)
                                            .padding(2.dp),
                                        contentAlignment = Alignment.Center

                                    ){
                                       it()
                                    }
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                            )
                            Text("/")
                            BasicTextField(
                                value = kungacha,
                                onValueChange = {
                                    kungacha = it
                                },
                                modifier = Modifier.width(30.dp),
                                singleLine = true,
                                decorationBox =@Composable{
                                    Box(
                                        Modifier
                                            .height(30.dp)
                                            .clip(MaterialTheme.shapes.small)
                                            .background(MaterialTheme.colorScheme.surfaceVariant)
                                            .padding(2.dp),
                                        contentAlignment = Alignment.Center

                                    ){
                                        it()
                                    }
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                            )

                        }


                        Text(
                            "gacha oquv jarayonlariga ta'sir qilmagan holda," +
                            " TTJ dan tashqariga chiqishimga ruxsat so'rayman."
                        )
                        
                        Spacer(modifier = Modifier.height(32.dp))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Sana: _________", style = MaterialTheme.typography.bodySmall)
                            Text("Imzo: _________", style = MaterialTheme.typography.bodySmall)
                        }
                        
                        Spacer(modifier = Modifier.height(40.dp))
                        
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text("TANISHDIM", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            "Guruh tyutori: ____________________",
                            style = MaterialTheme.typography.bodySmall
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Guruh sardori: ____________________",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}
