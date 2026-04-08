package br.fiap

import android.os.Bundle
import android.transition.Slide
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.SemanticsProperties.IsEditable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationCompat.Style
import br.fiap.ui.theme.PerfilAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PerfilAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PerfilAppScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

enum class TipoPerfil { ALUNO, PROFESSOR }
enum class TipoInteresse { FLUTTER, ANDROID, IOS }

@Composable
fun PerfilAppScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.images),
            contentDescription = "Foto de perfil muito boa",
            modifier = Modifier
                .size(125.dp)
                .clip(CircleShape)
                .align(Alignment.CenterHorizontally),
            contentScale = ContentScale.Crop


        )
        Text(
            text = "Seu Perfil",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(8.dp)
            ) {
                var nomePerfil by rememberSaveable { mutableStateOf("") }
                var isEditable by rememberSaveable { mutableStateOf(true) }
                var permitirNotificacoes by rememberSaveable { mutableStateOf(false) }
                var nivelExperiencia by rememberSaveable { mutableFloatStateOf(10f) }
                var selecionouFlutter by rememberSaveable { mutableStateOf(false) }
                var selecionouAndroid by rememberSaveable { mutableStateOf(false) }
                var selecionouIos by rememberSaveable { mutableStateOf(false) }

                var tipoPerfil by rememberSaveable { mutableStateOf(TipoPerfil.ALUNO) }
                var tipoInteresse by rememberSaveable { mutableStateOf(false) }

                var mostrarResumo by remember { mutableStateOf(false) }

                if (mostrarResumo) {


                    Column (
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        val interesse = buildList {
                            if (selecionouFlutter) add("Flutter")
                            if (selecionouAndroid) add("Android")
                            if (selecionouIos) add("iOS")
                        }
                        val perfil =
                            when (tipoPerfil) {
                                TipoPerfil.ALUNO -> "Aluno"
                                TipoPerfil.PROFESSOR -> "Professor"
                            }

                        val notificar = if(permitirNotificacoes) "Ativado" else "Desativado"

                        Text(
                            text = "Nome: ${nomePerfil.ifBlank { "Não informado!" }}",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Spacer(modifier = Modifier.height(25.dp))
                        Text(
                            text = "Perfil: $perfil",
                            style = MaterialTheme.typography.headlineSmall

                        )
                        Spacer(modifier = Modifier.height(25.dp))
                        Text(
                            text = "Interesse: ${interesse.joinToString(", ")}",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Spacer(modifier = Modifier.height(25.dp))
                        Text(
                            text = "Experiência: ${nivelExperiencia.toInt()}",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Spacer(modifier = Modifier.height(25.dp))
                        Text(
                            text = "Notificações $notificar",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Spacer(modifier = Modifier.height(25.dp))
                        Button(onClick = {
                            mostrarResumo = false
                        }, modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = "EDITAR"
                            )
                        }
                    }
                } else {
                    Text(
                        text = "Nome",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    OutlinedTextField(
                        enabled = isEditable,
                        value = nomePerfil,
                        onValueChange = { nomePerfil = it },
                        label = { Text("Digite seu nome") },
                        modifier = Modifier
                            .fillMaxWidth()

                    )

                    Spacer(modifier = Modifier.height(25.dp))

                    Text(
                        text = "Perfil"
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            RadioButton(
                                selected = tipoPerfil == TipoPerfil.ALUNO,
                                onClick = { tipoPerfil = TipoPerfil.ALUNO }
                            )
                            Text("ALUNO")
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            RadioButton(
                                selected = tipoPerfil == TipoPerfil.PROFESSOR,
                                onClick = { tipoPerfil = TipoPerfil.PROFESSOR }
                            )
                            Text("PROFESSOR")
                        }
                    }

                    Spacer(modifier = Modifier.height(50.dp))

                    Text(
                        text = "Interesses"
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,


                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Checkbox(
                                checked = selecionouFlutter,
                                onCheckedChange = { selecionouFlutter = it }
                            )
                            Text("Flutter")
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Checkbox(
                                checked = selecionouAndroid,
                                onCheckedChange = { selecionouAndroid = it }
                            )

                            Text("Android")
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Checkbox(
                                checked = selecionouIos,
                                onCheckedChange = { selecionouIos = it }
                            )

                            Text("IOS")
                        }
                    }
                    Spacer(modifier = Modifier.height(25.dp))

                    Text("Nível de experiência: ${nivelExperiencia.toInt()}")
                    Slider(
                        value = nivelExperiencia,
                        onValueChange = { nivelExperiencia = it },
                        valueRange = 0f..10f,

                        )


                    Spacer(modifier = Modifier.height(25.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 8.dp)
                    ) {
                        Text(
                            text = "Permite notificações?",
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )
                        Switch(
                            checked = permitirNotificacoes,
                            onCheckedChange = { permitirNotificacoes = it }
                        )
                    }

                    Spacer(modifier = Modifier.height(25.dp))
                    Button(onClick = {
                        mostrarResumo = true
                    }, modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "SALVAR"
                        )
                    }
                }




            }
        }

    }

}


@Preview(showBackground = true)
@Composable
fun PerfilAppScreenPreview() {
    PerfilAppScreen()
}


