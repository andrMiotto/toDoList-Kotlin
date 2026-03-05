package com.example.listadetarefas

import androidx.compose.material3.Checkbox
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.*
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.listadetarefas.ui.theme.ListaDeTarefasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ListaDeTarefasTheme {
                TelaPrincipal()
            }
        }
    }
}

data class Tarefa(
    val titulo: String,
    val descricao: String,
    val concluido: Boolean = false
)

@Composable
fun TelaPrincipal(modifier: Modifier = Modifier) {

    var textTitle by remember { mutableStateOf("") }
    var textDescription by remember { mutableStateOf("") }

    val listaTarefas = remember {
        mutableStateListOf<Tarefa>()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Lista de Tarefas")

        TextField(
            value = textTitle,
            onValueChange = { textTitle = it },
            label = { Text(text = "Titulo") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = textDescription,
            onValueChange = { textDescription = it },
            label = { Text(text = "Descricao") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (textTitle.isNotBlank() && textDescription.isNotBlank()) {

                    listaTarefas.add(
                        Tarefa(
                            titulo = textTitle,
                            descricao = textDescription
                        )
                    )

                    textTitle = ""
                    textDescription = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Adicionar tarefa")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            itemsIndexed(listaTarefas) { index, tarefa ->

                ListCard(
                    tarefa = tarefa,
                    onCheckedChange = { novoValor ->
                        listaTarefas[index] =
                            tarefa.copy(concluido = novoValor)
                    }
                )
            }
        }
    }
}

@Composable
fun ListCard(
    tarefa: Tarefa,
    onCheckedChange: (Boolean) -> Unit
) {
    Surface(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 6.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = tarefa.concluido,
                onCheckedChange = { isChecked ->
                    onCheckedChange(isChecked)
                }
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = tarefa.titulo,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textDecoration = if (tarefa.concluido)
                        TextDecoration.LineThrough
                    else
                        TextDecoration.None
                )

                Text(
                    text = tarefa.descricao,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.secondary,
                    textDecoration = if (tarefa.concluido)
                        TextDecoration.LineThrough
                    else
                        TextDecoration.None
                )
            }
        }
    }
}