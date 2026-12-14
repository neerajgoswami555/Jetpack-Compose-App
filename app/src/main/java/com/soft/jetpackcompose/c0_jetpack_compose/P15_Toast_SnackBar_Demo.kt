package com.soft.jetpackcompose.c0_jetpack_compose

import android.annotation.SuppressLint
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


@Preview
@Composable
private fun Toast_Demo() {
    val context : Context = LocalContext.current
    Toast.makeText(context, "Hello i am icon", Toast.LENGTH_SHORT).show()
}


@Composable
fun Toast_with_parameter_Demo(msg: String) {
    val context : Context = LocalContext.current
    Toast.makeText(context, "Here $msg", Toast.LENGTH_SHORT).show()

}



@Composable
private fun Column_Click_Toast_Demo() {
    val context : Context = LocalContext.current
    fun onColumnClick(){
        Toast.makeText(context, "Hello i am icon", Toast.LENGTH_SHORT).show()
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onColumnClick() },
    ) { }
}



@Composable
fun Icon_Click_Toast_Demo() {
    val context : Context = LocalContext.current
    fun onColumnClick(){
        Toast.makeText(context, "Hello i am icon", Toast.LENGTH_SHORT).show()
    }
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "file icon",
            modifier =
                Modifier
                    .size(100.dp)
                    .clickable { onColumnClick() },
            tint = Color.Blue
        )
    }
}





@Composable
@SuppressLint("CoroutineCreationDuringComposition")// scope is compulsory and not null
fun SnackBar_With_Parameter_Demo(scope: CoroutineScope, snackBarHostState: SnackbarHostState) {
        scope.launch {
            snackBarHostState.showSnackbar(
                message = "hii i am SnackBar",
                actionLabel = "Dismiss!",
                duration = SnackbarDuration.Indefinite,

                )
        }


}



@Composable
fun SnackBar_Demo() {

    // SnackbarHostState controls SnackBar
    val snackBarHostState = remember { SnackbarHostState() }
    // Coroutine Scope -> to show SnackBar
    val scope = rememberCoroutineScope()


    fun onColumnClickToShowSnackBar(scope: CoroutineScope){

        scope.launch {
            snackBarHostState.showSnackbar(
                message = "hii i am SnackBar",
                actionLabel = "Dismiss!",
                duration = SnackbarDuration.Indefinite,
                withDismissAction = true

                )
        }
    }


    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackBarHostState,
                modifier = Modifier
                    .navigationBarsPadding()
            )
        }
    ){ innerPadding ->
        Column(
            modifier = Modifier.fillMaxWidth().padding(innerPadding)
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "file icon",
                modifier =
                    Modifier
                        .size(100.dp)
                        .clickable { onColumnClickToShowSnackBar(scope) },
                tint = Color.Blue
            )
        }
    }
}



@Composable
fun SnackBar_with_Demo(msg: String, snackbarHostState: SnackbarHostState) {
    LaunchedEffect(msg) {   // re-runs only when msg changes
        snackbarHostState.showSnackbar("Here $msg")
    }
}





@Composable
private fun Column_Click_SnackBar_Demo(snackBarHostState: SnackbarHostState) {
    val scope = rememberCoroutineScope()

    fun onColumnClick() {
        scope.launch {
            snackBarHostState.showSnackbar("Hello i am column")
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onColumnClick() },
    ) {
        Text("Tap this column")
    }
}