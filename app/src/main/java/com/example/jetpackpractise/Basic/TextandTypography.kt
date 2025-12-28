package com.example.jetpackcomposs.CoreComponents

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.ui.unit.sp

@Composable
fun SimpleText(){
  Box (
      modifier = Modifier.fillMaxSize(),
      contentAlignment = Alignment.Center
          ){
      Text(
          text = "Welcome Jetpack Composs",
          style = TextStyle(
              shadow = Shadow(
                  color = Color.Green,
                  blurRadius = 10f
              ),
              color = Color.Blue,
              fontSize = 30.sp,
              fontStyle = FontStyle.Italic,
              fontWeight = FontWeight.Bold,

          )

      )
  }
}


@Composable
fun ColorFullText(){
    val rainbowColors = listOf<Color>(
        Color.Blue,
        Color.Red,
        Color.Green,
        Color.Gray,
        Color.Yellow,
        Color.Black,
        Color.Cyan,
    )

//    Text(
//        text = buildAnnotatedString {
//        append("Do Not Allowed People to dim your shine \n  ")
//
//        withStyle(
//         SpanStyle(
//             brush =  Brush.linearGradient(
//                 colors = rainbowColors
//             )
//         )
//        ){
//
//        }
//    })
}



@Preview(showSystemUi = true)

@Composable
fun SimpleTextPreview(){
    //SimpleText()
}