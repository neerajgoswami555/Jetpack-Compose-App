package com.soft.jetpackcompose.jetpack_compose.feedback.toastsnackbar

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import com.soft.jetpackcompose.R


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
            painter = painterResource(R.drawable.ic_heart),
            contentDescription = "heart icon",
            modifier =
                Modifier
                    .size(100.dp)
                    .clickable { onColumnClick() },
            tint = Color(0xFFE53935)
        )
    }
}
